// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dc2 extends z06 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ ec2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc2(ec2 ec2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ec2Var;
        this.x = chat2;
    }

    @Override // z06
    public final boolean a(boolean z, x06 x06Var) {
        hc2 hc2Var = this.y.d;
        if (hc2Var.Q) {
            return false;
        }
        hc2Var.Q = true;
        e(new cc2(this, x06Var, (byte) 2), new zg(this, this.x, z, (Runnable) x06Var, (byte) 11));
        return true;
    }

    @Override // z06
    public final boolean b(boolean z, y06 y06Var) {
        hc2 hc2Var = this.y.d;
        if (hc2Var.P) {
            return false;
        }
        hc2Var.P = true;
        e(new cc2(this, y06Var, (byte) 2), new zg(this, this.x, z, (Runnable) y06Var, (byte) 10));
        return true;
    }

    public final void e(cc2 cc2Var, Runnable runnable) {
        hc2 hc2Var = this.y.d;
        if (se2.T(hc2Var.f)) {
            runnable.run();
        } else {
            hc2Var.getMessagesController().R(hc2Var.getParentActivity(), this.x.id, hc2Var, new j92((Object) this, (Object) runnable, (byte) 4), cc2Var);
        }
    }
}
