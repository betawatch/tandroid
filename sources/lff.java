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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lff implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public nmb c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ hof f;

    public lff(hof hofVar) {
        this.f = hofVar;
        tb9 tb9Var = new tb9(Looper.getMainLooper(), new fdf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(tb9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(djf djfVar) {
        Throwable th;
        lff lffVar;
        p15 F;
        hof hofVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(djfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(djfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new tue(this, (byte) 1));
                        return true;
                    }
                    this.d.add(djfVar);
                    hze.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        F = p15.F();
                        hofVar = this.f;
                        try {
                            context = (Context) hofVar.b;
                            lffVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            lffVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        lffVar = this;
                    }
                    try {
                        try {
                            if (F.L(context, context.getClass().getName(), intent, lffVar, 1)) {
                                ((ScheduledExecutorService) hofVar.c).schedule(new tue(lffVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                lffVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            lffVar.c("Unable to bind to service", e);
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
                    lffVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                lffVar = this;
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
        p15.F().K((Context) this.f.b, this);
        v40 v40Var = new v40(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((djf) it.next()).c(v40Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((djf) sparseArray.valueAt(i)).c(v40Var);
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
            p15.F().K((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new zt4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new tue(this, (byte) 2));
    }
}
