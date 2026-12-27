// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class sr3 extends on9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final bqd h;

    public sr3(int i, bqd bqdVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = bqdVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return c57.e0(this.d).m1.size();
    }

    @Override // un9
    public void t(qo9 qo9Var, int i) {
        TLRPC.Chat chat;
        fs5 fs5Var = (fs5) qo9Var.a;
        int i2 = this.d;
        l8c l8cVar = (l8c) c57.e0(i2).m1.get(i);
        new TLRPC.TL_dialog();
        TLRPC.Peer peer = l8cVar.peer;
        long j = peer.user_id;
        TLRPC.User user = null;
        if (j != 0) {
            user = wp7.w1(i2).b2(Long.valueOf(l8cVar.peer.user_id));
            chat = null;
        } else {
            long j2 = peer.channel_id;
            if (j2 != 0) {
                j = -j2;
                chat = wp7.w1(i2).O0(Long.valueOf(l8cVar.peer.channel_id));
            } else {
                long j3 = peer.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    chat = wp7.w1(i2).O0(Long.valueOf(l8cVar.peer.chat_id));
                } else {
                    j = 0;
                    chat = null;
                }
            }
        }
        fs5Var.setTag(Long.valueOf(j));
        fs5Var.a(j, true, user != null ? nee.k(user, true) : chat != null ? chat.monoforum ? ix4.i(i2, chat, false) : chat.title : "");
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        fs5 fs5Var = new fs5(this.h, this.c, this.e);
        if (this.f && !fs5Var.y) {
            fs5Var.y = true;
            q28.f(fs5Var.h).h(fs5Var, q28.o3, new dq3(fs5Var, (byte) 18));
        }
        fs5Var.setLayoutParams(new co9(an.M(80.0f), an.M(86.0f)));
        return new zm9(fs5Var);
    }
}
