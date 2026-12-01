// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rd8 implements mc8 {
    public final /* synthetic */ c30 a;

    public rd8(c30 c30Var) {
        this.a = c30Var;
    }

    public final void a() {
        ov1 ov1Var;
        TLRPC.Chat chat;
        ud8 ud8Var = (ud8) this.a.e;
        if (!ud8Var.J || (ov1Var = ud8Var.V) == null || (chat = ov1Var.e) == null || ae2.N(chat) || !chat.slowmode_enabled || ud8Var.X == 2) {
            return;
        }
        ij.r0(ud8Var, ue6.M0(2131745028, null), ue6.M0(2131745021, null), null);
        if (ud8Var.X == 1) {
            ud8Var.X = (byte) 2;
        }
    }

    @Override // mc8
    public final void d(nc8 nc8Var) {
        boolean z;
        int intValue = ((Integer) nc8Var.getTag()).intValue();
        ud8 ud8Var = (ud8) this.a.e;
        hr6 hr6Var = ud8Var.K;
        int i = -1;
        if (hr6Var != null) {
            rr6 rr6Var = (rr6) hr6Var.e.get(intValue);
            boolean containsKey = ud8Var.b.containsKey(Integer.valueOf(rr6Var.C));
            z = !containsKey;
            if (!containsKey && ud8Var.I > 0 && ud8Var.b.size() >= ud8Var.I) {
                a();
                return;
            }
            if (ud8Var.e && !containsKey) {
                i = ud8Var.c.size();
            }
            nc8Var.c(i, z, true);
            ud8Var.b0(intValue, rr6Var);
        } else {
            gl.u1(ud8Var.getParentActivity().getCurrentFocus());
            vr6 vr6Var = (vr6) ud8Var.f.get(intValue);
            boolean containsKey2 = ud8Var.b.containsKey(vr6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ud8Var.I > 0 && ud8Var.b.size() >= ud8Var.I) {
                a();
                return;
            }
            if (ud8Var.e && !containsKey2) {
                i = ud8Var.c.size();
            }
            nc8Var.c(i, z, true);
            ud8Var.b0(intValue, vr6Var);
        }
        ud8Var.n0(z ? 1 : 2);
        ud8Var.t0.b();
    }
}
