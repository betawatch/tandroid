// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nb2 extends jy5 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ ob2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb2(ob2 ob2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ob2Var;
        this.x = chat2;
    }

    @Override // jy5
    public final boolean a(boolean z, hy5 hy5Var) {
        rb2 rb2Var = this.y.d;
        if (rb2Var.Q) {
            return false;
        }
        rb2Var.Q = true;
        e(new hb2(this, hy5Var, (byte) 4), new lh(this, this.x, z, (Runnable) hy5Var, (byte) 11));
        return true;
    }

    @Override // jy5
    public final boolean b(boolean z, iy5 iy5Var) {
        rb2 rb2Var = this.y.d;
        if (rb2Var.P) {
            return false;
        }
        rb2Var.P = true;
        e(new hb2(this, iy5Var, (byte) 4), new lh(this, this.x, z, (Runnable) iy5Var, (byte) 10));
        return true;
    }

    public final void e(hb2 hb2Var, Runnable runnable) {
        rb2 rb2Var = this.y.d;
        if (de2.T(rb2Var.f)) {
            runnable.run();
        } else {
            rb2Var.getMessagesController().R(rb2Var.getParentActivity(), this.x.id, rb2Var, new t82((Object) this, (Object) runnable, (byte) 4), hb2Var);
        }
    }
}
