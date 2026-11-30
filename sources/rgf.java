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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rgf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public ylc c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ npf f;

    public rgf(npf npfVar) {
        this.f = npfVar;
        qc9 qc9Var = new qc9(Looper.getMainLooper(), new lef(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(qc9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(jkf jkfVar) {
        Throwable th;
        rgf rgfVar;
        o15 F;
        npf npfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(jkfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(jkfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new awe(this, (byte) 1));
                        return true;
                    }
                    this.d.add(jkfVar);
                    r0f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        F = o15.F();
                        npfVar = this.f;
                        try {
                            context = (Context) npfVar.b;
                            rgfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            rgfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        rgfVar = this;
                    }
                    try {
                        try {
                            if (F.L(context, context.getClass().getName(), intent, rgfVar, 1)) {
                                ((ScheduledExecutorService) npfVar.c).schedule(new awe(rgfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                rgfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            rgfVar.c("Unable to bind to service", e);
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
                    rgfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                rgfVar = this;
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
        o15.F().K((Context) this.f.b, this);
        v30 v30Var = new v30(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((jkf) it.next()).c(v30Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((jkf) sparseArray.valueAt(i)).c(v30Var);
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
            o15.F().K((Context) this.f.b, this);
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
        ((ScheduledExecutorService) this.f.c).execute(new awe(this, (byte) 2));
    }
}
