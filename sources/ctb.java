// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ctb extends to9 {
    public final /* synthetic */ dtb c;

    public ctb(dtb dtbVar) {
        this.c = dtbVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 2;
    }

    @Override // zo9
    public final int b() {
        return this.c.l1.size() + 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        dtb dtbVar = this.c;
        int i2 = dtbVar.k1;
        if (vp9Var.f == 2) {
            vtb vtbVar = (vtb) vp9Var.a;
            vtbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) dtbVar.l1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                vtbVar.setUser(hwc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                vtbVar.setUser(pq7.v1(i2).a2(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                vtbVar.a(0, pq7.v1(i2).N0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                vtbVar.a(0, pq7.v1(i2).N0(Long.valueOf(inputPeer.channel_id)));
            }
            vtbVar.f.setVisibility(8);
            vtbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = dtbVar.m1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? hwc.h(dtbVar.k1).e() : km3.m(inputPeer2)) != (z2 ? hwc.h(dtbVar.k1).e() : km3.m(inputPeer))) {
                    z = false;
                    vtbVar.c(z, false);
                    vtbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            vtbVar.c(z, false);
            vtbVar.setDivider(i != b() - 1);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        dtb dtbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(dtbVar.getContext());
            view.setLayoutParams(new hp9(-1, i == 0 ? (cn.q.y + cn.m) - cn.M(306.0f) : cn.M(54.0f)));
        } else {
            view = new vtb(dtbVar.getContext(), dtbVar.K0);
        }
        return new eo9(view);
    }
}
