// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ic2 extends d26 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ jc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic2(jc2 jc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = jc2Var;
        this.x = chat2;
    }

    @Override // d26
    public final boolean a(boolean z, b26 b26Var) {
        mc2 mc2Var = this.y.d;
        if (mc2Var.Q) {
            return false;
        }
        mc2Var.Q = true;
        e(new dc2(this, b26Var, (byte) 3), new fh(this, this.x, z, (Runnable) b26Var, (byte) 11));
        return true;
    }

    @Override // d26
    public final boolean b(boolean z, c26 c26Var) {
        mc2 mc2Var = this.y.d;
        if (mc2Var.P) {
            return false;
        }
        mc2Var.P = true;
        e(new dc2(this, c26Var, (byte) 3), new fh(this, this.x, z, (Runnable) c26Var, (byte) 10));
        return true;
    }

    public final void e(dc2 dc2Var, Runnable runnable) {
        mc2 mc2Var = this.y.d;
        if (we2.T(mc2Var.f)) {
            runnable.run();
        } else {
            mc2Var.getMessagesController().R(mc2Var.getParentActivity(), this.x.id, mc2Var, new n92((Object) this, (Object) runnable, (byte) 4), dc2Var);
        }
    }
}
