// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rad implements Handler.Callback {
    public final us8 a;
    public final jb9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public rad(Looper looper, us8 us8Var) {
        this.a = us8Var;
        this.n = new jb9(looper, this);
    }

    public final void a(i15 i15Var) {
        vye.h(i15Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(i15Var)) {
                String valueOf = String.valueOf(i15Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(i15Var);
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
        h15 h15Var = (h15) message.obj;
        synchronized (this.r) {
            if (this.e && this.a.s() && this.b.contains(h15Var)) {
                h15Var.onConnected(null);
            }
        }
        return true;
    }
}
