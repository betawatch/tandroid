// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ra2 extends ry5 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ sa2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra2(sa2 sa2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = sa2Var;
        this.x = chat2;
    }

    @Override // ry5
    public final boolean a(boolean z, py5 py5Var) {
        va2 va2Var = this.y.d;
        if (va2Var.Q) {
            return false;
        }
        va2Var.Q = true;
        e(new ma2(this, py5Var, (byte) 3), new lg(this, this.x, z, (Runnable) py5Var, (byte) 11));
        return true;
    }

    @Override // ry5
    public final boolean b(boolean z, qy5 qy5Var) {
        va2 va2Var = this.y.d;
        if (va2Var.P) {
            return false;
        }
        va2Var.P = true;
        e(new ma2(this, qy5Var, (byte) 3), new lg(this, this.x, z, (Runnable) qy5Var, (byte) 10));
        return true;
    }

    public final void e(ma2 ma2Var, Runnable runnable) {
        va2 va2Var = this.y.d;
        if (gd2.T(va2Var.f)) {
            runnable.run();
        } else {
            va2Var.getMessagesController().R(va2Var.getParentActivity(), this.x.id, va2Var, new x72((Object) this, (Object) runnable, (byte) 4), ma2Var);
        }
    }
}
