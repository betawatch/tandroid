// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f07 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ g07 b;

    public f07(g07 g07Var, oz6 oz6Var) {
        this.b = g07Var;
        Handler r = ufe.r(this);
        this.a = r;
        oz6Var.s(this, r);
    }

    public final void a(long j) {
        Surface surface;
        g07 g07Var = this.b;
        m7b m7bVar = g07Var.f1;
        if (this != g07Var.T1 || g07Var.f0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            g07Var.P0 = true;
            return;
        }
        try {
            g07Var.I0(j);
            cle cleVar = g07Var.O1;
            if (!cleVar.equals(cle.d) && !cleVar.equals(g07Var.P1)) {
                g07Var.P1 = cleVar;
                m7bVar.E(cleVar);
            }
            g07Var.R0.e++;
            vie vieVar = g07Var.i1;
            boolean z = vieVar.e != 3;
            vieVar.e = 3;
            vieVar.k.getClass();
            vieVar.g = ufe.X(SystemClock.elapsedRealtime());
            if (z && (surface = g07Var.y1) != null) {
                m7bVar.C(surface);
                g07Var.B1 = true;
            }
            g07Var.n0(j);
        } catch (bd4 e) {
            g07Var.Q0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = ufe.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
