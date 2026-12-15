// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class th8 implements pg8 {
    public final /* synthetic */ t82 a;

    public th8(t82 t82Var) {
        this.a = t82Var;
    }

    public final void a() {
        gw1 gw1Var;
        TLRPC.Chat chat;
        wh8 wh8Var = (wh8) this.a.e;
        if (!wh8Var.J || (gw1Var = wh8Var.V) == null || (chat = gw1Var.e) == null || bf2.N(chat) || !chat.slowmode_enabled || wh8Var.X == 2) {
            return;
        }
        dk.r0(wh8Var, fi6.M0(2131744944, null), fi6.M0(2131744937, null), null);
        if (wh8Var.X == 1) {
            wh8Var.X = (byte) 2;
        }
    }

    @Override // pg8
    public final void d(qg8 qg8Var) {
        boolean z;
        int intValue = ((Integer) qg8Var.getTag()).intValue();
        wh8 wh8Var = (wh8) this.a.e;
        gu6 gu6Var = wh8Var.K;
        int i = -1;
        if (gu6Var != null) {
            qu6 qu6Var = (qu6) gu6Var.e.get(intValue);
            boolean containsKey = wh8Var.b.containsKey(Integer.valueOf(qu6Var.C));
            z = !containsKey;
            if (!containsKey && wh8Var.I > 0 && wh8Var.b.size() >= wh8Var.I) {
                a();
                return;
            }
            if (wh8Var.e && !containsKey) {
                i = wh8Var.c.size();
            }
            qg8Var.d(i, z, true);
            wh8Var.c0(intValue, qu6Var);
        } else {
            bm.w1(wh8Var.getParentActivity().getCurrentFocus());
            uu6 uu6Var = (uu6) wh8Var.f.get(intValue);
            boolean containsKey2 = wh8Var.b.containsKey(uu6Var.B);
            z = !containsKey2;
            if (!containsKey2 && wh8Var.I > 0 && wh8Var.b.size() >= wh8Var.I) {
                a();
                return;
            }
            if (wh8Var.e && !containsKey2) {
                i = wh8Var.c.size();
            }
            qg8Var.d(i, z, true);
            wh8Var.c0(intValue, uu6Var);
        }
        wh8Var.o0(z ? 1 : 2);
        wh8Var.t0.h();
    }
}
