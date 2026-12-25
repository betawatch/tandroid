// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dsb extends tn9 {
    public final /* synthetic */ esb c;

    public dsb(esb esbVar) {
        this.c = esbVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 2;
    }

    @Override // zn9
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        esb esbVar = this.c;
        int i2 = esbVar.k1;
        if (vo9Var.f == 2) {
            xsb xsbVar = (xsb) vo9Var.a;
            xsbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) esbVar.l1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                xsbVar.setUser(yuc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                xsbVar.setUser(cq7.w1(i2).b2(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                xsbVar.a(0, cq7.w1(i2).O0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                xsbVar.a(0, cq7.w1(i2).O0(Long.valueOf(inputPeer.channel_id)));
            }
            xsbVar.f.setVisibility(8);
            xsbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = esbVar.m1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? yuc.h(esbVar.k1).e() : im3.m(inputPeer2)) != (z2 ? yuc.h(esbVar.k1).e() : im3.m(inputPeer))) {
                    z = false;
                    xsbVar.c(z, false);
                    xsbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            xsbVar.c(z, false);
            xsbVar.setDivider(i != b() - 1);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        esb esbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(esbVar.getContext());
            view.setLayoutParams(new ho9(-1, i == 0 ? (cn.q.y + cn.m) - cn.M(306.0f) : cn.M(54.0f)));
        } else {
            view = new xsb(esbVar.getContext(), esbVar.K0);
        }
        return new en9(view);
    }
}
