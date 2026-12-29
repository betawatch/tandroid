// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class cv6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ dv6 b;

    public cv6(dv6 dv6Var, lu6 lu6Var) {
        this.b = dv6Var;
        Handler r = lbf.r(this);
        this.a = r;
        lu6Var.p(this, r);
    }

    public final void a(long j) {
        Surface surface;
        dv6 dv6Var = this.b;
        uk9 uk9Var = dv6Var.f1;
        if (this != dv6Var.T1 || dv6Var.f0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            dv6Var.P0 = true;
            return;
        }
        try {
            dv6Var.I0(j);
            ahf ahfVar = dv6Var.O1;
            if (!ahfVar.equals(ahf.d) && !ahfVar.equals(dv6Var.P1)) {
                dv6Var.P1 = ahfVar;
                uk9Var.N0(ahfVar);
            }
            dv6Var.R0.e++;
            ref refVar = dv6Var.i1;
            boolean z = refVar.e != 3;
            refVar.e = 3;
            refVar.k.getClass();
            refVar.g = lbf.X(SystemClock.elapsedRealtime());
            if (z && (surface = dv6Var.y1) != null) {
                uk9Var.M0(surface);
                dv6Var.B1 = true;
            }
            dv6Var.n0(j);
        } catch (o94 e) {
            dv6Var.Q0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = lbf.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
