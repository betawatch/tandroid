// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lc2 extends c36 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ mc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc2(mc2 mc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = mc2Var;
        this.x = chat2;
    }

    @Override // c36
    public final boolean a(boolean z, a36 a36Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.Q) {
            return false;
        }
        pc2Var.Q = true;
        e(new kc2(this, a36Var, (byte) 1), new fh(this, this.x, z, (Runnable) a36Var, (byte) 11));
        return true;
    }

    @Override // c36
    public final boolean b(boolean z, b36 b36Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.P) {
            return false;
        }
        pc2Var.P = true;
        e(new kc2(this, b36Var, (byte) 1), new fh(this, this.x, z, (Runnable) b36Var, (byte) 10));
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
