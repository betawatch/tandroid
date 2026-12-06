// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ugb extends be9 {
    public final /* synthetic */ vgb c;

    public ugb(vgb vgbVar) {
        this.c = vgbVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 2;
    }

    @Override // ie9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        vgb vgbVar = this.c;
        int i2 = vgbVar.h1;
        if (ef9Var.f == 2) {
            nhb nhbVar = (nhb) ef9Var.a;
            nhbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) vgbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                nhbVar.setUser(uic.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                nhbVar.setUser(qh7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                nhbVar.a(0, qh7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                nhbVar.a(0, qh7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            nhbVar.f.setVisibility(8);
            nhbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = vgbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? uic.h(vgbVar.h1).e() : ai3.m(inputPeer2)) != (z2 ? uic.h(vgbVar.h1).e() : ai3.m(inputPeer))) {
                    z = false;
                    nhbVar.c(z, false);
                    nhbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            nhbVar.c(z, false);
            nhbVar.setDivider(i != b() - 1);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        vgb vgbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(vgbVar.getContext());
            view.setLayoutParams(new qe9(-1, i == 0 ? (ul.q.y + ul.m) - ul.M(306.0f) : ul.M(54.0f)));
        } else {
            view = new nhb(vgbVar.getContext(), vgbVar.H0);
        }
        return new md9(view);
    }
}
