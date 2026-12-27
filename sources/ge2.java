// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ge2 extends f96 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ he2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge2(he2 he2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = he2Var;
        this.x = chat2;
    }

    @Override // f96
    public final boolean a(boolean z, d96 d96Var) {
        ke2 ke2Var = this.y.d;
        if (ke2Var.T) {
            return false;
        }
        ke2Var.T = true;
        e(new be2(this, d96Var, (byte) 3), new fi(this, this.x, z, (Runnable) d96Var, (byte) 11));
        return true;
    }

    @Override // f96
    public final boolean b(boolean z, e96 e96Var) {
        ke2 ke2Var = this.y.d;
        if (ke2Var.S) {
            return false;
        }
        ke2Var.S = true;
        e(new be2(this, e96Var, (byte) 3), new fi(this, this.x, z, (Runnable) e96Var, (byte) 10));
        return true;
    }

    public final void e(be2 be2Var, Runnable runnable) {
        ke2 ke2Var = this.y.d;
        if (xg2.T(ke2Var.f)) {
            runnable.run();
        } else {
            ke2Var.getMessagesController().R(ke2Var.getParentActivity(), this.x.id, ke2Var, new db2((Object) this, (Object) runnable, (byte) 4), be2Var);
        }
    }
}
