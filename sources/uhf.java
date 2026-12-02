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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class uhf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public qob c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ qqf f;

    public uhf(qqf qqfVar) {
        this.f = qqfVar;
        vd9 vd9Var = new vd9(Looper.getMainLooper(), new off(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(vd9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(mlf mlfVar) {
        Throwable th;
        uhf uhfVar;
        l25 N;
        qqf qqfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(mlfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(mlfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new dxe(this, (byte) 1));
                        return true;
                    }
                    this.d.add(mlfVar);
                    x1f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        N = l25.N();
                        qqfVar = this.f;
                        try {
                            context = (Context) qqfVar.b;
                            uhfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            uhfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        uhfVar = this;
                    }
                    try {
                        try {
                            if (N.S(context, context.getClass().getName(), intent, uhfVar, 1)) {
                                ((ScheduledExecutorService) qqfVar.c).schedule(new dxe(uhfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                uhfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            uhfVar.c("Unable to bind to service", e);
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
                    uhfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                uhfVar = this;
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
        l25.N().Q((Context) this.f.b, this);
        f40 f40Var = new f40(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((mlf) it.next()).c(f40Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((mlf) sparseArray.valueAt(i)).c(f40Var);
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
            l25.N().Q((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new vu4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new dxe(this, (byte) 2));
    }
}
