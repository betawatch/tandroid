// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class phb extends gf9 {
    public final /* synthetic */ qhb c;

    public phb(qhb qhbVar) {
        this.c = qhbVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 2;
    }

    @Override // mf9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        qhb qhbVar = this.c;
        int i2 = qhbVar.h1;
        if (ig9Var.f == 2) {
            jib jibVar = (jib) ig9Var.a;
            jibVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) qhbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                jibVar.setUser(njc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                jibVar.setUser(xi7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                jibVar.a(0, xi7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                jibVar.a(0, xi7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            jibVar.f.setVisibility(8);
            jibVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = qhbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? njc.h(qhbVar.h1).e() : gi3.m(inputPeer2)) != (z2 ? njc.h(qhbVar.h1).e() : gi3.m(inputPeer))) {
                    z = false;
                    jibVar.c(z, false);
                    jibVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            jibVar.c(z, false);
            jibVar.setDivider(i != b() - 1);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        qhb qhbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(qhbVar.getContext());
            view.setLayoutParams(new uf9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new jib(qhbVar.getContext(), qhbVar.H0);
        }
        return new re9(view);
    }
}
