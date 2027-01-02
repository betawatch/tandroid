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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mki implements ServiceConnection {
    public byte a = 0;
    public final Messenger b;
    public slg c;
    public final ArrayDeque d;
    public final SparseArray e;
    public final /* synthetic */ gti f;

    public mki(gti gtiVar) {
        this.f = gtiVar;
        v99 v99Var = new v99(Looper.getMainLooper(), new hii(this, (byte) 0));
        Looper.getMainLooper();
        this.b = new Messenger(v99Var);
        this.d = new ArrayDeque();
        this.e = new SparseArray();
    }

    public final synchronized boolean a(coi coiVar) {
        Throwable th;
        mki mkiVar;
        t25 x;
        gti gtiVar;
        Context context;
        try {
            try {
                byte b = this.a;
                byte b2 = 0;
                try {
                    if (b != 0) {
                        if (b == 1) {
                            this.d.add(coiVar);
                            return true;
                        }
                        if (b != 2) {
                            return false;
                        }
                        this.d.add(coiVar);
                        ((ScheduledExecutorService) this.f.c).execute(new vzh(this, (byte) 1));
                        return true;
                    }
                    this.d.add(coiVar);
                    c7i.k(this.a == 0);
                    if (Log.isLoggable("MessengerIpcClient", 2)) {
                        Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                    }
                    this.a = (byte) 1;
                    Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent.setPackage("com.google.android.gms");
                    try {
                        x = t25.x();
                        gtiVar = this.f;
                        try {
                            context = (Context) gtiVar.b;
                            mkiVar = this;
                        } catch (Throwable th2) {
                            th = th2;
                            mkiVar = this;
                        }
                    } catch (SecurityException e) {
                        e = e;
                        mkiVar = this;
                    }
                    try {
                        try {
                            if (x.O(context, context.getClass().getName(), intent, mkiVar, 1)) {
                                ((ScheduledExecutorService) gtiVar.c).schedule(new vzh(mkiVar, b2), 30L, TimeUnit.SECONDS);
                            } else {
                                mkiVar.b("Unable to bind to service");
                            }
                        } catch (SecurityException e2) {
                            e = e2;
                            mkiVar.c("Unable to bind to service", e);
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
                    mkiVar = this;
                }
            } catch (Throwable th5) {
                th = th5;
                mkiVar = this;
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
        t25.x().L((Context) this.f.b, this);
        s50 s50Var = new s50(str, securityException);
        ArrayDeque arrayDeque = this.d;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((coi) it.next()).c(s50Var);
        }
        arrayDeque.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.e;
            if (i >= sparseArray.size()) {
                sparseArray.clear();
                return;
            } else {
                ((coi) sparseArray.valueAt(i)).c(s50Var);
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
            t25.x().L((Context) this.f.b, this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new azg(this, iBinder, (byte) 19));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f.c).execute(new vzh(this, (byte) 2));
    }
}
