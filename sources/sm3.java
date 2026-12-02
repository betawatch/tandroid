// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class sm3 extends tb9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final atb h;

    public sm3(int i, atb atbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = atbVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return nv6.d0(this.d).j1.size();
    }

    @Override // cc9
    public void t(zc9 zc9Var, int i) {
        TLRPC.Chat chat;
        ej5 ej5Var = (ej5) zc9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) nv6.d0(i2).j1.get(i);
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
        ej5Var.setTag(Long.valueOf(j));
        ej5Var.a(j, true, user != null ? rgc.k(user, true) : chat != null ? chat.monoforum ? qq4.j(i2, chat, false) : chat.title : "");
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ej5 ej5Var = new ej5(this.h, this.c, this.e);
        if (this.f && !ej5Var.y) {
            ej5Var.y = true;
            or7.f(ej5Var.h).h(ej5Var, or7.j3, new dl3(ej5Var, (byte) 17));
        }
        ej5Var.setLayoutParams(new lc9(gl.M(80.0f), gl.M(86.0f)));
        return new eb9(ej5Var);
    }
}
