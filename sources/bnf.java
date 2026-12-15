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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bnf implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public qgc c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ yvf f;

    public bnf(yvf yvfVar) {
        this.f = yvfVar;
        ai9 ai9Var = new ai9(Looper.getMainLooper(), new vkf(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(ai9Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(uqf uqfVar) {
        Throwable th;
        bnf bnfVar;
        pv2 R;
        yvf yvfVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(uqfVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(uqfVar);
                        ((ScheduledExecutorService) this.f.c).execute(new j2f(this, (byte) 1));
                        return true;
                    }
                    this.d.add(uqfVar);
                    j7f.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        R = pv2.R();
                        yvfVar = this.f;
                        try {
                            context = (Context) yvfVar.b;
                            bnfVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            bnfVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        bnfVar = this;
                    }
                    try {
                        try {
                            if (R.Y(context, context.getClass().getName(), intent, bnfVar, 1)) {
                                ((ScheduledExecutorService) yvfVar.c).schedule(new j2f(bnfVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                bnfVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            bnfVar.c("Unable to bind to service", e);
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
                    bnfVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                bnfVar = this;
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
            ((uqf) it.next()).c(e50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((uqf) sparseArray.valueAt(i)).c(e50Var);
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
        ((ScheduledExecutorService) this.f.c).execute(new vw4(this, iBinder, (byte) 21));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new j2f(this, (byte) 2));
    }
}
