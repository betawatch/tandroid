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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class uif implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public qib c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ qrf f;

    public uif(qrf qrfVar) {
        this.f = qrfVar;
        le9 le9Var = new le9(Looper.getMainLooper(), new ogf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(le9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(mmf mmfVar) {
        Throwable th;
        uif uifVar;
        uu2 H;
        qrf qrfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(mmfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(mmfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new bye(this, (byte) 1));
                        return true;
                    }
                    this.d.add(mmfVar);
                    v2f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        H = uu2.H();
                        qrfVar = this.f;
                        try {
                            context = (Context) qrfVar.b;
                            uifVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            uifVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        uifVar = this;
                    }
                    try {
                        try {
                            if (H.N(context, context.getClass().getName(), intent, uifVar, 1)) {
                                ((ScheduledExecutorService) qrfVar.c).schedule(new bye(uifVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                uifVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            uifVar.c("Unable to bind to service", e);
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
                    uifVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                uifVar = this;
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
        uu2.H().L((Context) this.f.b, this);
        s40 s40Var = new s40(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((mmf) it.next()).c(s40Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((mmf) sparseArray.valueAt(i)).c(s40Var);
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
            uu2.H().L((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new pv4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new bye(this, (byte) 2));
    }
}
