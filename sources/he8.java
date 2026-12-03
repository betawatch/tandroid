// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class he8 implements cd8 {
    public final /* synthetic */ q30 a;

    public he8(q30 q30Var) {
        this.a = q30Var;
    }

    public final void a() {
        cw1 cw1Var;
        TLRPC.Chat chat;
        ke8 ke8Var = (ke8) this.a.e;
        if (!ke8Var.J || (cw1Var = ke8Var.V) == null || (chat = cw1Var.e) == null || oe2.N(chat) || !chat.slowmode_enabled || ke8Var.X == 2) {
            return;
        }
        rj.r0(ke8Var, qf6.M0(2131745022, null), qf6.M0(2131745015, null), null);
        if (ke8Var.X == 1) {
            ke8Var.X = (byte) 2;
        }
    }

    @Override // cd8
    public final void d(dd8 dd8Var) {
        boolean z;
        int intValue = ((Integer) dd8Var.getTag()).intValue();
        ke8 ke8Var = (ke8) this.a.e;
        cs6 cs6Var = ke8Var.K;
        int i = -1;
        if (cs6Var != null) {
            ms6 ms6Var = (ms6) cs6Var.e.get(intValue);
            boolean containsKey = ke8Var.b.containsKey(Integer.valueOf(ms6Var.C));
            z = !containsKey;
            if (!containsKey && ke8Var.I > 0 && ke8Var.b.size() >= ke8Var.I) {
                a();
                return;
            }
            if (ke8Var.e && !containsKey) {
                i = ke8Var.c.size();
            }
            dd8Var.c(i, z, true);
            ke8Var.b0(intValue, ms6Var);
        } else {
            pl.v1(ke8Var.getParentActivity().getCurrentFocus());
            qs6 qs6Var = (qs6) ke8Var.f.get(intValue);
            boolean containsKey2 = ke8Var.b.containsKey(qs6Var.B);
            z = !containsKey2;
            if (!containsKey2 && ke8Var.I > 0 && ke8Var.b.size() >= ke8Var.I) {
                a();
                return;
            }
            if (ke8Var.e && !containsKey2) {
                i = ke8Var.c.size();
            }
            dd8Var.c(i, z, true);
            ke8Var.b0(intValue, qs6Var);
        }
        ke8Var.n0(z ? 1 : 2);
        ke8Var.t0.b();
    }
}
