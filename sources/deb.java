// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class deb extends sb9 {
    public final /* synthetic */ eeb c;

    public deb(eeb eebVar) {
        this.c = eebVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 2;
    }

    @Override // bc9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        eeb eebVar = this.c;
        int i2 = eebVar.h1;
        if (yc9Var.f == 2) {
            xeb xebVar = (xeb) yc9Var.a;
            xebVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) eebVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                xebVar.setUser(bgc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                xebVar.setUser(fg7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                xebVar.a(0, fg7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                xebVar.a(0, fg7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            xebVar.f.setVisibility(8);
            xebVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = eebVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? bgc.h(eebVar.h1).e() : bh3.m(inputPeer2)) != (z2 ? bgc.h(eebVar.h1).e() : bh3.m(inputPeer))) {
                    z = false;
                    xebVar.c(z, false);
                    xebVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            xebVar.c(z, false);
            xebVar.setDivider(i != b() - 1);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        eeb eebVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(eebVar.getContext());
            view.setLayoutParams(new kc9(-1, i == 0 ? (gl.q.y + gl.m) - gl.M(306.0f) : gl.M(54.0f)));
        } else {
            view = new xeb(eebVar.getContext(), eebVar.H0);
        }
        return new db9(view);
    }
}
