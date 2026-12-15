// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class go3 extends dg9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ayb h;

    public go3(int i, ayb aybVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = aybVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return qy6.d0(this.d).j1.size();
    }

    @Override // jg9
    public void t(fh9 fh9Var, int i) {
        TLRPC.Chat chat;
        pm5 pm5Var = (pm5) fh9Var.a;
        int i2 = this.d;
        TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) qy6.d0(i2).j1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = tL_topPeer.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = mj7.s1(i2).X1(Long.valueOf(tL_topPeer.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = mj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = mj7.s1(i2).M0(Long.valueOf(tL_topPeer.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        pm5Var.setTag(Long.valueOf(j));
        pm5Var.a(j, true, user != null ? tlc.k(user, true) : chat != null ? chat.monoforum ? ps4.i(i2, chat, false) : chat.title : "");
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        pm5 pm5Var = new pm5(this.h, this.c, this.e);
        if (this.f && !pm5Var.y) {
            pm5Var.y = true;
            sv7.f(pm5Var.h).h(pm5Var, sv7.l3, new bi3(pm5Var, (byte) 19));
        }
        pm5Var.setLayoutParams(new rg9(bm.M(80.0f), bm.M(86.0f)));
        return new of9(pm5Var);
    }
}
