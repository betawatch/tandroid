// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tgg implements Handler.Callback {
    public final cla a;
    public final v99 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public tgg(Looper looper, cla claVar) {
        this.a = claVar;
        this.n = new v99(looper, this);
    }

    public final void a(h35 h35Var) {
        c7i.h(h35Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(h35Var)) {
                String valueOf = String.valueOf(h35Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(h35Var);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        g35 g35Var = (g35) message.obj;
        synchronized (this.r) {
            if (this.e && this.a.q() && this.b.contains(g35Var)) {
                g35Var.onConnected(null);
            }
        }
        return true;
    }
}
