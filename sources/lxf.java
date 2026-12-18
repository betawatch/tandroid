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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lxf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public jzf c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ i6g f;

    public lxf(i6g i6gVar) {
        this.f = i6gVar;
        yo9 yo9Var = new yo9(Looper.getMainLooper(), new gvf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(yo9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(e1g e1gVar) {
        Throwable th;
        lxf lxfVar;
        ha5 u;
        i6g i6gVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(e1gVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(e1gVar);
                        ((ScheduledExecutorService) this.f.c).execute(new ucf(this, (byte) 1));
                        return true;
                    }
                    this.d.add(e1gVar);
                    mif.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        u = ha5.u();
                        i6gVar = this.f;
                        try {
                            context = (Context) i6gVar.b;
                            lxfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            lxfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        lxfVar = this;
                    }
                    try {
                        try {
                            if (u.E(context, context.getClass().getName(), intent, lxfVar, 1)) {
                                ((ScheduledExecutorService) i6gVar.c).schedule(new ucf(lxfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                lxfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            lxfVar.c("Unable to bind to service", e);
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
                    lxfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                lxfVar = this;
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
        ha5.u().C((Context) this.f.b, this);
        p50 p50Var = new p50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((e1g) it.next()).c(p50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((e1g) sparseArray.valueAt(i)).c(p50Var);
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
            ha5.u().C((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new vbe(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new ucf(this, (byte) 2));
    }
}
