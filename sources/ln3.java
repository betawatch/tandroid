// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ln3 extends sd9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final hvb h;

    public ln3(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = hvbVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return sw6.d0(this.d).j1.size();
    }

    @Override // yd9
    public void t(ue9 ue9Var, int i) {
        TLRPC.Chat chat;
        ik5 ik5Var = (ik5) ue9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) sw6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = kh7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = kh7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = kh7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        ik5Var.setTag(Long.valueOf(j));
        ik5Var.a(j, true, user != null ? bjc.k(user, true) : chat != null ? chat.monoforum ? tr4.j(i2, chat, false) : chat.title : "");
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ik5 ik5Var = new ik5(this.h, this.c, this.e);
        if (this.f && !ik5Var.y) {
            ik5Var.y = true;
            rt7.f(ik5Var.h).h(ik5Var, rt7.l3, new wl3(ik5Var, (byte) 17));
        }
        ik5Var.setLayoutParams(new ge9(pl.M(80.0f), pl.M(86.0f)));
        return new dd9(ik5Var);
    }
}
