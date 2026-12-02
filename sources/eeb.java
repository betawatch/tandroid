// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class eeb extends tb9 {
    public final /* synthetic */ feb c;

    public eeb(feb febVar) {
        this.c = febVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 2;
    }

    @Override // cc9
    public final int b() {
        return this.c.i1.size() + 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i == 1 ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        feb febVar = this.c;
        int i2 = febVar.h1;
        if (zc9Var.f == 2) {
            yeb yebVar = (yeb) zc9Var.a;
            yebVar.d(true, true);
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) febVar.i1.get(i - 2);
            boolean z2 = inputPeer instanceof TLRPC.TL_inputPeerSelf;
            if (z2) {
                yebVar.setUser(dgc.h(i2).f());
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                yebVar.setUser(fg7.s1(i2).X1(Long.valueOf(inputPeer.user_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                yebVar.a(0, fg7.s1(i2).M0(Long.valueOf(inputPeer.chat_id)));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                yebVar.a(0, fg7.s1(i2).M0(Long.valueOf(inputPeer.channel_id)));
            }
            yebVar.f.setVisibility(8);
            yebVar.h.setVisibility(0);
            TLRPC.InputPeer inputPeer2 = febVar.j1;
            if (inputPeer2 != null || i != 2) {
                if ((inputPeer2 instanceof TLRPC.TL_inputPeerSelf ? dgc.h(febVar.h1).e() : bh3.m(inputPeer2)) != (z2 ? dgc.h(febVar.h1).e() : bh3.m(inputPeer))) {
                    z = false;
                    yebVar.c(z, false);
                    yebVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            yebVar.c(z, false);
            yebVar.setDivider(i != b() - 1);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        feb febVar = this.c;
        if (i == 0 || i == 1) {
            view = new View(febVar.getContext());
            view.setLayoutParams(new lc9(-1, i == 0 ? (gl.q.y + gl.m) - gl.M(306.0f) : gl.M(54.0f)));
        } else {
            view = new yeb(febVar.getContext(), febVar.H0);
        }
        return new eb9(view);
    }
}
