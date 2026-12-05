// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lgb extends sd9 {
    public final /* synthetic */ mgb c;

    public lgb(mgb mgbVar) {
        this.c = mgbVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 2;
    }

    @Override // yd9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        mgb mgbVar = this.c;
        int i2 = mgbVar.h1;
        if (ue9Var.f == 2) {
            ehb ehbVar = (ehb) ue9Var.a;
            ehbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) mgbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                ehbVar.setUser(nic.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ehbVar.setUser(kh7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                ehbVar.a(0, kh7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                ehbVar.a(0, kh7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            ehbVar.f.setVisibility(8);
            ehbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = mgbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? nic.h(mgbVar.h1).e() : uh3.m(inputPeer2)) != (z2 ? nic.h(mgbVar.h1).e() : uh3.m(inputPeer))) {
                    z = false;
                    ehbVar.c(z, false);
                    ehbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            ehbVar.c(z, false);
            ehbVar.setDivider(i != b() - 1);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        mgb mgbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(mgbVar.getContext());
            view.setLayoutParams(new ge9(-1, i == 0 ? (pl.q.y + pl.m) - pl.M(306.0f) : pl.M(54.0f)));
        } else {
            view = new ehb(mgbVar.getContext(), mgbVar.H0);
        }
        return new dd9(view);
    }
}
