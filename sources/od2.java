// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class od2 extends h86 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ pd2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od2(pd2 pd2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = pd2Var;
        this.x = chat2;
    }

    @Override // h86
    public final boolean a(boolean z, f86 f86Var) {
        sd2 sd2Var = this.y.d;
        if (sd2Var.T) {
            return false;
        }
        sd2Var.T = true;
        e(new nd2(this, f86Var, (byte) 2), new gh(this, this.x, z, (Runnable) f86Var, (byte) 11));
        return true;
    }

    @Override // h86
    public final boolean b(boolean z, g86 g86Var) {
        sd2 sd2Var = this.y.d;
        if (sd2Var.S) {
            return false;
        }
        sd2Var.S = true;
        e(new nd2(this, g86Var, (byte) 2), new gh(this, this.x, z, (Runnable) g86Var, (byte) 10));
        return true;
    }

    public final void e(nd2 nd2Var, Runnable runnable) {
        sd2 sd2Var = this.y.d;
        if (dg2.T(sd2Var.f)) {
            runnable.run();
        } else {
            sd2Var.getMessagesController().R(sd2Var.getParentActivity(), this.x.id, sd2Var, new oa2((Object) this, (Object) runnable, (byte) 4), nd2Var);
        }
    }
}
