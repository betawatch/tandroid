// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class odf implements Handler.Callback {
    public final qr8 a;
    public final mp9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public odf(Looper looper, qr8 qr8Var) {
        this.a = qr8Var;
        this.n = new mp9(looper, this);
    }

    public final void a(yb5 yb5Var) {
        t2h.h(yb5Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(yb5Var)) {
                String valueOf = String.valueOf(yb5Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(yb5Var);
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
        xb5 xb5Var = (xb5) message.obj;
        synchronized (this.r) {
            if (this.e && this.a.X0() && this.b.contains(xb5Var)) {
                xb5Var.onConnected(null);
            }
        }
        return true;
    }
}
