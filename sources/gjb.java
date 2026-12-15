// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class gjb extends dg9 {
    public final /* synthetic */ hjb c;

    public gjb(hjb hjbVar) {
        this.c = hjbVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 2;
    }

    @Override // jg9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        hjb hjbVar = this.c;
        int i2 = hjbVar.h1;
        if (fh9Var.f == 2) {
            akb akbVar = (akb) fh9Var.a;
            akbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) hjbVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                akbVar.setUser(glc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                akbVar.setUser(mj7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                akbVar.a(0, mj7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                akbVar.a(0, mj7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            akbVar.f.setVisibility(8);
            akbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = hjbVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? glc.h(hjbVar.h1).e() : si3.m(inputPeer2)) != (z2 ? glc.h(hjbVar.h1).e() : si3.m(inputPeer))) {
                    z = false;
                    akbVar.c(z, false);
                    akbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            akbVar.c(z, false);
            akbVar.setDivider(i != b() - 1);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        hjb hjbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(hjbVar.getContext());
            view.setLayoutParams(new rg9(-1, i == 0 ? (bm.q.y + bm.m) - bm.M(306.0f) : bm.M(54.0f)));
        } else {
            view = new akb(hjbVar.getContext(), hjbVar.H0);
        }
        return new of9(view);
    }
}
