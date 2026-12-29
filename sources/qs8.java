// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qs8 extends d01 {
    public f8f R1;
    public final fbb S1;
    public boolean T1;
    public int U1;

    public qs8(Activity activity, ule uleVar, zjd zjdVar) {
        super(activity, null, true, false, 2, uleVar);
        p0(yle.u0(yle.U6, uleVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.S1 = sbb.o0(zjdVar.votes_graph, fj6.M0(2131746650, null), 2, false);
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, nm.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        r6 y = this.n1.y();
        y.a(-1, R.drawable.ic_close_white);
        y.setTranslationX(-nm.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        jce jceVar = new jce();
        jceVar.peer = mk7.w1(i).n1(j);
        jceVar.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(jceVar, new lc((byte) 0), new ps8(x0Var, (byte) 1));
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ps8(this, (byte) 0), this.K0);
        this.R1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131746651, null);
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            int u0 = yle.u0(yle.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            p0(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
