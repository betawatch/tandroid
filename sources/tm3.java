// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class tm3 extends sb9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ysb h;

    public tm3(int i, ysb ysbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = ysbVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return ov6.d0(this.d).j1.size();
    }

    @Override // bc9
    public void t(yc9 yc9Var, int i) {
        TLRPC.Chat chat;
        fj5 fj5Var = (fj5) yc9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) ov6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = fg7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = fg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = fg7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        fj5Var.setTag(Long.valueOf(j));
        fj5Var.a(j, true, user != null ? ogc.k(user, true) : chat != null ? chat.monoforum ? rq4.j(i2, chat, false) : chat.title : "");
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        fj5 fj5Var = new fj5(this.h, this.c, this.e);
        if (this.f && !fj5Var.y) {
            fj5Var.y = true;
            nr7.f(fj5Var.h).h(fj5Var, nr7.j3, new dl3(fj5Var, (byte) 17));
        }
        fj5Var.setLayoutParams(new kc9(gl.M(80.0f), gl.M(86.0f)));
        return new db9(fj5Var);
    }
}
