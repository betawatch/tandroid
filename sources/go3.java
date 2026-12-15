// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class go3 extends zf9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final rxb h;

    public go3(int i, rxb rxbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = rxbVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return my6.d0(this.d).j1.size();
    }

    @Override // fg9
    public void t(bh9 bh9Var, int i) {
        TLRPC.Chat chat;
        mm5 mm5Var = (mm5) bh9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) my6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = ij7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = ij7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = ij7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        mm5Var.setTag(Long.valueOf(j));
        mm5Var.a(j, true, user != null ? klc.k(user, true) : chat != null ? chat.monoforum ? ms4.i(i2, chat, false) : chat.title : "");
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        mm5 mm5Var = new mm5(this.h, this.c, this.e);
        if (this.f && !mm5Var.y) {
            mm5Var.y = true;
            ov7.f(mm5Var.h).h(mm5Var, ov7.l3, new sm3(mm5Var, (byte) 18));
        }
        mm5Var.setLayoutParams(new ng9(bm.M(80.0f), bm.M(86.0f)));
        return new kf9(mm5Var);
    }
}
