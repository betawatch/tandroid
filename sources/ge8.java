// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ge8 implements bd8 {
    public final /* synthetic */ p30 a;

    public ge8(p30 p30Var) {
        this.a = p30Var;
    }

    public final void a() {
        bw1 bw1Var;
        TLRPC.Chat chat;
        je8 je8Var = (je8) this.a.e;
        if (!je8Var.J || (bw1Var = je8Var.V) == null || (chat = bw1Var.e) == null || ne2.N(chat) || !chat.slowmode_enabled || je8Var.X == 2) {
            return;
        }
        qj.r0(je8Var, of6.M0(2131745025, null), of6.M0(2131745018, null), null);
        if (je8Var.X == 1) {
            je8Var.X = (byte) 2;
        }
    }

    @Override // bd8
    public final void d(cd8 cd8Var) {
        boolean z;
        int intValue = ((Integer) cd8Var.getTag()).intValue();
        je8 je8Var = (je8) this.a.e;
        as6 as6Var = je8Var.K;
        int i = -1;
        if (as6Var != null) {
            ks6 ks6Var = (ks6) as6Var.e.get(intValue);
            boolean containsKey = je8Var.b.containsKey(Integer.valueOf(ks6Var.C));
            z = !containsKey;
            if (!containsKey && je8Var.I > 0 && je8Var.b.size() >= je8Var.I) {
                a();
                return;
            }
            if (je8Var.e && !containsKey) {
                i = je8Var.c.size();
            }
            cd8Var.c(i, z, true);
            je8Var.b0(intValue, ks6Var);
        } else {
            ol.u1(je8Var.getParentActivity().getCurrentFocus());
            os6 os6Var = (os6) je8Var.f.get(intValue);
            boolean containsKey2 = je8Var.b.containsKey(os6Var.B);
            z = !containsKey2;
            if (!containsKey2 && je8Var.I > 0 && je8Var.b.size() >= je8Var.I) {
                a();
                return;
            }
            if (je8Var.e && !containsKey2) {
                i = je8Var.c.size();
            }
            cd8Var.c(i, z, true);
            je8Var.b0(intValue, os6Var);
        }
        je8Var.n0(z ? 1 : 2);
        je8Var.t0.b();
    }
}
