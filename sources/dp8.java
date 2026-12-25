// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dp8 implements xn8 {
    public final /* synthetic */ ra2 a;

    public dp8(ra2 ra2Var) {
        this.a = ra2Var;
    }

    public final void a() {
        wx1 wx1Var;
        TLRPC.Chat chat;
        gp8 gp8Var = (gp8) this.a.e;
        if (!gp8Var.M || (wx1Var = gp8Var.Y) == null || (chat = wx1Var.e) == null || fh2.N(chat) || !chat.slowmode_enabled || gp8Var.a0 == 2) {
            return;
        }
        el.r0(gp8Var, uo6.M0(2131744837, null), uo6.M0(2131744830, null), null);
        if (gp8Var.a0 == 1) {
            gp8Var.a0 = (byte) 2;
        }
    }

    @Override // xn8
    public final void c(yn8 yn8Var) {
        boolean z;
        int intValue = ((Integer) yn8Var.getTag()).intValue();
        gp8 gp8Var = (gp8) this.a.e;
        b17 b17Var = gp8Var.N;
        int i = -1;
        if (b17Var != null) {
            l17 l17Var = (l17) b17Var.e.get(intValue);
            boolean containsKey = gp8Var.b.containsKey(Integer.valueOf(l17Var.C));
            z = !containsKey;
            if (!containsKey && gp8Var.L > 0 && gp8Var.b.size() >= gp8Var.L) {
                a();
                return;
            }
            if (gp8Var.e && !containsKey) {
                i = gp8Var.c.size();
            }
            yn8Var.e(i, z, true);
            gp8Var.i0(intValue, l17Var);
        } else {
            cn.x1(gp8Var.getParentActivity().getCurrentFocus());
            p17 p17Var = (p17) gp8Var.f.get(intValue);
            boolean containsKey2 = gp8Var.b.containsKey(p17Var.B);
            z = !containsKey2;
            if (!containsKey2 && gp8Var.L > 0 && gp8Var.b.size() >= gp8Var.L) {
                a();
                return;
            }
            if (gp8Var.e && !containsKey2) {
                i = gp8Var.c.size();
            }
            yn8Var.e(i, z, true);
            gp8Var.i0(intValue, p17Var);
        }
        gp8Var.v0(z ? 1 : 2);
        gp8Var.w0.n();
    }
}
