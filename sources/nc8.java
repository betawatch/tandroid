// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nc8 implements hb8 {
    public final /* synthetic */ s20 a;

    public nc8(s20 s20Var) {
        this.a = s20Var;
    }

    public final void a() {
        cv1 cv1Var;
        TLRPC.Chat chat;
        qc8 qc8Var = (qc8) this.a.e;
        if (!qc8Var.J || (cv1Var = qc8Var.V) == null || (chat = cv1Var.e) == null || gd2.N(chat) || !chat.slowmode_enabled || qc8Var.X == 2) {
            return;
        }
        jj.r0(qc8Var, xd6.M0(2131745030, null), xd6.M0(2131745023, null), null);
        if (qc8Var.X == 1) {
            qc8Var.X = (byte) 2;
        }
    }

    @Override // hb8
    public final void c(ib8 ib8Var) {
        boolean z;
        int intValue = ((Integer) ib8Var.getTag()).intValue();
        qc8 qc8Var = (qc8) this.a.e;
        kq6 kq6Var = qc8Var.K;
        int i = -1;
        if (kq6Var != null) {
            uq6 uq6Var = (uq6) kq6Var.e.get(intValue);
            boolean containsKey = qc8Var.b.containsKey(Integer.valueOf(uq6Var.C));
            z = !containsKey;
            if (!containsKey && qc8Var.I > 0 && qc8Var.b.size() >= qc8Var.I) {
                a();
                return;
            }
            if (qc8Var.e && !containsKey) {
                i = qc8Var.c.size();
            }
            ib8Var.b(i, z, true);
            qc8Var.a0(intValue, uq6Var);
        } else {
            hl.u1(qc8Var.getParentActivity().getCurrentFocus());
            yq6 yq6Var = (yq6) qc8Var.f.get(intValue);
            boolean containsKey2 = qc8Var.b.containsKey(yq6Var.B);
            z = !containsKey2;
            if (!containsKey2 && qc8Var.I > 0 && qc8Var.b.size() >= qc8Var.I) {
                a();
                return;
            }
            if (qc8Var.e && !containsKey2) {
                i = qc8Var.c.size();
            }
            ib8Var.b(i, z, true);
            qc8Var.a0(intValue, yq6Var);
        }
        qc8Var.m0(z ? 1 : 2);
        qc8Var.t0.k();
    }
}
