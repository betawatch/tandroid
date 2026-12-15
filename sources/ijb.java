// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ijb extends fg9 {
    public final /* synthetic */ jjb c;

    public ijb(jjb jjbVar) {
        this.c = jjbVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 2;
    }

    @Override // lg9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        jjb jjbVar = this.c;
        int i2 = jjbVar.h1;
        if (hh9Var.f == 2) {
            ckb ckbVar = (ckb) hh9Var.a;
            ckbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) jjbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                ckbVar.setUser(ilc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ckbVar.setUser(oj7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                ckbVar.a(0, oj7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                ckbVar.a(0, oj7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            ckbVar.f.setVisibility(8);
            ckbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = jjbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? ilc.h(jjbVar.h1).e() : si3.m(inputPeer2)) != (z2 ? ilc.h(jjbVar.h1).e() : si3.m(inputPeer))) {
                    z = false;
                    ckbVar.c(z, false);
                    ckbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            ckbVar.c(z, false);
            ckbVar.setDivider(i != b() - 1);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        jjb jjbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(jjbVar.getContext());
            view.setLayoutParams(new tg9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new ckb(jjbVar.getContext(), jjbVar.H0);
        }
        return new qf9(view);
    }
}
