// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class glb extends ai9 {
    public final /* synthetic */ hlb c;

    public glb(hlb hlbVar) {
        this.c = hlbVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 2;
    }

    @Override // gi9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        hlb hlbVar = this.c;
        int i2 = hlbVar.h1;
        if (cj9Var.f == 2) {
            amb ambVar = (amb) cj9Var.a;
            ambVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) hlbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                ambVar.setUser(znc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ambVar.setUser(pk7.u1(i2).Z1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                ambVar.a(0, pk7.u1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                ambVar.a(0, pk7.u1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            ambVar.f.setVisibility(8);
            ambVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = hlbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? znc.h(hlbVar.h1).e() : qi3.m(inputPeer2)) != (z2 ? znc.h(hlbVar.h1).e() : qi3.m(inputPeer))) {
                    z = false;
                    ambVar.c(z, false);
                    ambVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            ambVar.c(z, false);
            ambVar.setDivider(i != b() - 1);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        hlb hlbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(hlbVar.getContext());
            view.setLayoutParams(new oi9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new amb(hlbVar.getContext(), hlbVar.H0);
        }
        return new lh9(view);
    }
}
