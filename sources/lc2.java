// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lc2 extends z26 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ mc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(mc2 mc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = mc2Var;
        this.x = chat2;
    }

    @Override // z26
    public final boolean a(boolean z, x26 x26Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.Q) {
            return false;
        }
        pc2Var.Q = true;
        e(new kc2(this, x26Var, (byte) 1), new fh(this, this.x, z, (Runnable) x26Var, (byte) 11));
        return true;
    }

    @Override // z26
    public final boolean b(boolean z, y26 y26Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.P) {
            return false;
        }
        pc2Var.P = true;
        e(new kc2(this, y26Var, (byte) 1), new fh(this, this.x, z, (Runnable) y26Var, (byte) 10));
        return true;
    }

    public final void e(kc2 kc2Var, Runnable runnable) {
        pc2 pc2Var = this.y.d;
        if (bf2.T(pc2Var.f)) {
            runnable.run();
        } else {
            pc2Var.getMessagesController().R(pc2Var.getParentActivity(), this.x.id, pc2Var, new l92((Object) this, (Object) runnable, (byte) 4), kc2Var);
        }
    }
}
