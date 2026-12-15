// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fnf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public ugc c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ cwf f;

    public fnf(cwf cwfVar) {
        this.f = cwfVar;
        di9 di9Var = new di9(Looper.getMainLooper(), new zkf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(di9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(yqf yqfVar) {
        Throwable th;
        fnf fnfVar;
        pv2 R;
        cwf cwfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(yqfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(yqfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new n2f(this, (byte) 1));
                        return true;
                    }
                    this.d.add(yqfVar);
                    n7f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        R = pv2.R();
                        cwfVar = this.f;
                        try {
                            context = (Context) cwfVar.b;
                            fnfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            fnfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        fnfVar = this;
                    }
                    try {
                        try {
                            if (R.Y(context, context.getClass().getName(), intent, fnfVar, 1)) {
                                ((ScheduledExecutorService) cwfVar.c).schedule(new n2f(fnfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                fnfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            fnfVar.c("Unable to bind to service", e);
                            return true;
                        }
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fnfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                fnfVar = this;
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void b(String str) {
        c(str, null);
    }

    public final synchronized void c(String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        byte b = this.a;
        if (b == 0) {
            throw new IllegalStateException();
        }
        if (b != 1 && b != 2) {
            if (b != 3) {
                return;
            }
            this.a = (byte) 4;
            return;
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.a = (byte) 4;
        pv2.R().X((Context) this.f.b, this);
        e50 e50Var = new e50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((yqf) it.next()).c(e50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((yqf) sparseArray.valueAt(i)).c(e50Var);
                i++;
            }
        }
    }

    public final synchronized void d() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.a = (byte) 3;
            pv2.R().X((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new yw4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new n2f(this, (byte) 2));
    }
}
