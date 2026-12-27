// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iz8 extends e11 {
    public wde R1;
    public final rkb S1;
    public boolean T1;
    public int U1;

    public iz8(Activity activity, krd krdVar, rpc rpcVar) {
        super(activity, null, true, false, 2, krdVar);
        p0(ord.u0(ord.U6, krdVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.S1 = elb.o0(rpcVar.votes_graph, qo6.M0(2131746683, null), 2, false);
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, an.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        s6 y = this.n1.y();
        y.a(-1, R.drawable.ic_close_white);
        y.setTranslationX(-an.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        ohd ohdVar = new ohd();
        ohdVar.peer = kq7.w1(i).n1(j);
        ohdVar.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(ohdVar, new oc((byte) 0), new hz8(x0Var, (byte) 1));
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new hz8(this, (byte) 0), this.K0);
        this.R1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(2131746684, null);
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int u0 = ord.u0(ord.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            p0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
