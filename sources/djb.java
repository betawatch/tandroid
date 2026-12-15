// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class djb extends cg9 {
    public final /* synthetic */ ejb c;

    public djb(ejb ejbVar) {
        this.c = ejbVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 2;
    }

    @Override // ig9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        ejb ejbVar = this.c;
        int i2 = ejbVar.h1;
        if (eh9Var.f == 2) {
            xjb xjbVar = (xjb) eh9Var.a;
            xjbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) ejbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                xjbVar.setUser(dlc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                xjbVar.setUser(lj7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                xjbVar.a(0, lj7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                xjbVar.a(0, lj7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            xjbVar.f.setVisibility(8);
            xjbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = ejbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? dlc.h(ejbVar.h1).e() : si3.m(inputPeer2)) != (z2 ? dlc.h(ejbVar.h1).e() : si3.m(inputPeer))) {
                    z = false;
                    xjbVar.c(z, false);
                    xjbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            xjbVar.c(z, false);
            xjbVar.setDivider(i != b() - 1);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        ejb ejbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(ejbVar.getContext());
            view.setLayoutParams(new qg9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new xjb(ejbVar.getContext(), ejbVar.H0);
        }
        return new nf9(view);
    }
}
