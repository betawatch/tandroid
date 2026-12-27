// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iy8 extends e11 {
    public kce R1;
    public final sjb S1;
    public boolean T1;
    public int U1;

    public iy8(Activity activity, bqd bqdVar, joc jocVar) {
        super(activity, null, true, false, 2, bqdVar);
        p0(fqd.u0(fqd.U6, bqdVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.S1 = fkb.o0(jocVar.votes_graph, oo6.M0(2131746683, null), 2, false);
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, an.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        s6 y = this.n1.y();
        y.a(-1, R.drawable.ic_close_white);
        y.setTranslationX(-an.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        egd egdVar = new egd();
        egdVar.peer = wp7.w1(i).n1(j);
        egdVar.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(egdVar, new oc((byte) 0), new hy8(x0Var, (byte) 1));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new hy8(this, (byte) 0), this.K0);
        this.R1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131746684, null);
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            p0(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
