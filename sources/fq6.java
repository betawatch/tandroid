// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class fq6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ gq6 b;

    public fq6(gq6 gq6Var, op6 op6Var) {
        this.b = gq6Var;
        Handler q = mhc.q(this);
        this.a = q;
        op6Var.m(this, q);
    }

    public final void a(long j) {
        Surface surface;
        gq6 gq6Var = this.b;
        xhb xhbVar = gq6Var.c1;
        if (this != gq6Var.Q1 || gq6Var.c0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            gq6Var.M0 = true;
            return;
        }
        try {
            gq6Var.I0(j);
            nlc nlcVar = gq6Var.L1;
            if (!nlcVar.equals(nlc.d) && !nlcVar.equals(gq6Var.M1)) {
                gq6Var.M1 = nlcVar;
                xhbVar.r(nlcVar);
            }
            gq6Var.O0.e++;
            bkc bkcVar = gq6Var.f1;
            boolean z = bkcVar.e != 3;
            bkcVar.e = 3;
            bkcVar.k.getClass();
            bkcVar.g = mhc.T(SystemClock.elapsedRealtime());
            if (z && (surface = gq6Var.v1) != null) {
                xhbVar.q(surface);
                gq6Var.y1 = true;
            }
            gq6Var.n0(j);
        } catch (k74 e) {
            gq6Var.N0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = mhc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
