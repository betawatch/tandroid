// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ubb extends k99 {
    public final /* synthetic */ vbb c;

    public ubb(vbb vbbVar) {
        this.c = vbbVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 2;
    }

    @Override // r99
    public final int b() {
        return this.c.m1.size() + 2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        boolean z;
        vbb vbbVar = this.c;
        int i2 = vbbVar.l1;
        if (na9Var.f == 2) {
            ncb ncbVar = (ncb) na9Var.a;
            ncbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) vbbVar.m1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                ncbVar.setUser(pdc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ncbVar.setUser(ce7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                ncbVar.a(0, ce7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                ncbVar.a(0, ce7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            ncbVar.f.setVisibility(8);
            ncbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = vbbVar.n1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? pdc.h(vbbVar.l1).e() : fg3.m(inputPeer2)) != (z2 ? pdc.h(vbbVar.l1).e() : fg3.m(inputPeer))) {
                    z = false;
                    ncbVar.c(z, false);
                    ncbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            ncbVar.c(z, false);
            ncbVar.setDivider(i != b() - 1);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        vbb vbbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(vbbVar.getContext());
            view.setLayoutParams(new z99(-1, i == 0 ? (gl.q.y + gl.m) - gl.M(306.0f) : gl.M(54.0f)));
        } else {
            view = new ncb(vbbVar.getContext(), vbbVar.J0);
        }
        return new v89(view);
    }
}
