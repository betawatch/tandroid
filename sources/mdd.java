// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mdd implements Handler.Callback {
    public final wm8 a;
    public final ud9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public mdd(Looper looper, wm8 wm8Var) {
        this.a = wm8Var;
        this.n = new ud9(looper, this);
    }

    public final void a(b35 b35Var) {
        w1f.h(b35Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(b35Var)) {
                String valueOf = String.valueOf(b35Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(b35Var);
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
        a35 a35Var = (a35) message.obj;
        synchronized (this.r) {
            if (this.e && this.a.t() && this.b.contains(a35Var)) {
                a35Var.onConnected(null);
            }
        }
        return true;
    }
}
