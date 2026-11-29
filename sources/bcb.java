// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bcb extends t99 {
    public final /* synthetic */ ccb c;

    public bcb(ccb ccbVar) {
        this.c = ccbVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 2;
    }

    @Override // aa9
    public final int b() {
        return this.c.m1.size() + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        ccb ccbVar = this.c;
        int i2 = ccbVar.l1;
        if (xa9Var.f == 2) {
            vcb vcbVar = (vcb) xa9Var.a;
            vcbVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) ccbVar.m1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                vcbVar.setUser(aec.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                vcbVar.setUser(ye7.t1(i2).Y1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                vcbVar.a(0, ye7.t1(i2).N0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                vcbVar.a(0, ye7.t1(i2).N0(Long.valueOf(inputPeer.channel_id)));
            }
            vcbVar.f.setVisibility(8);
            vcbVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = ccbVar.n1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? aec.h(ccbVar.l1).e() : fh3.m(inputPeer2)) != (z2 ? aec.h(ccbVar.l1).e() : fh3.m(inputPeer))) {
                    z = false;
                    vcbVar.c(z, false);
                    vcbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            vcbVar.c(z, false);
            vcbVar.setDivider(i != b() - 1);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        ccb ccbVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(ccbVar.getContext());
            view.setLayoutParams(new ja9(-1, i == 0 ? (hm.q.y + hm.m) - hm.L(306.0f) : hm.L(54.0f)));
        } else {
            view = new vcb(ccbVar.getContext(), ccbVar.J0);
        }
        return new e99(view);
    }
}
