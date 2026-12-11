// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class khb extends xe9 {
    public final /* synthetic */ lhb c;

    public khb(lhb lhbVar) {
        this.c = lhbVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 2;
    }

    @Override // df9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        lhb lhbVar = this.c;
        int i2 = lhbVar.h1;
        if (zf9Var.f == 2) {
            dib dibVar = (dib) zf9Var.a;
            dibVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) lhbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                dibVar.setUser(djc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                dibVar.setUser(li7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                dibVar.a(0, li7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                dibVar.a(0, li7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            dibVar.f.setVisibility(8);
            dibVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = lhbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? djc.h(lhbVar.h1).e() : fi3.m(inputPeer2)) != (z2 ? djc.h(lhbVar.h1).e() : fi3.m(inputPeer))) {
                    z = false;
                    dibVar.c(z, false);
                    dibVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            dibVar.c(z, false);
            dibVar.setDivider(i != b() - 1);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        lhb lhbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(lhbVar.getContext());
            view.setLayoutParams(new lf9(-1, i == 0 ? (am.q.y + am.m) - am.M(306.0f) : am.M(54.0f)));
        } else {
            view = new dib(lhbVar.getContext(), lhbVar.H0);
        }
        return new ie9(view);
    }
}
