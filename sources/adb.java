// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class adb extends qa9 {
    public final /* synthetic */ bdb c;

    public adb(bdb bdbVar) {
        this.c = bdbVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 2;
    }

    @Override // xa9
    public final int b() {
        return this.c.m1.size() + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        bdb bdbVar = this.c;
        int i2 = bdbVar.l1;
        if (ub9Var.f == 2) {
            tdb tdbVar = (tdb) ub9Var.a;
            tdbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) bdbVar.m1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                tdbVar.setUser(wec.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                tdbVar.setUser(ef7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                tdbVar.a(0, ef7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                tdbVar.a(0, ef7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            tdbVar.f.setVisibility(8);
            tdbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = bdbVar.n1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? wec.h(bdbVar.l1).e() : ig3.m(inputPeer2)) != (z2 ? wec.h(bdbVar.l1).e() : ig3.m(inputPeer))) {
                    z = false;
                    tdbVar.c(z, false);
                    tdbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            tdbVar.c(z, false);
            tdbVar.setDivider(i != b() - 1);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        bdb bdbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(bdbVar.getContext());
            view.setLayoutParams(new gb9(-1, i == 0 ? (hl.q.y + hl.m) - hl.M(306.0f) : hl.M(54.0f)));
        } else {
            view = new tdb(bdbVar.getContext(), bdbVar.J0);
        }
        return new ba9(view);
    }
}
