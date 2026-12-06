// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class rn3 extends be9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final nvb h;

    public rn3(int i, nvb nvbVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = nvbVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return yw6.d0(this.d).j1.size();
    }

    @Override // ie9
    public void t(ef9 ef9Var, int i) {
        TLRPC.Chat chat;
        ok5 ok5Var = (ok5) ef9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) yw6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = qh7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = qh7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = qh7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        ok5Var.setTag(Long.valueOf(j));
        ok5Var.a(j, true, user != null ? ijc.k(user, true) : chat != null ? chat.monoforum ? vr4.j(i2, chat, false) : chat.title : "");
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        ok5 ok5Var = new ok5(this.h, this.c, this.e);
        if (this.f && !ok5Var.y) {
            ok5Var.y = true;
            yt7.f(ok5Var.h).h(ok5Var, yt7.l3, new cm3(ok5Var, (byte) 17));
        }
        ok5Var.setLayoutParams(new qe9(ul.M(80.0f), ul.M(86.0f)));
        return new md9(ok5Var);
    }
}
