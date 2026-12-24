// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pe2 extends p96 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ qe2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe2(qe2 qe2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = qe2Var;
        this.x = chat2;
    }

    @Override // p96
    public final boolean a(boolean z, n96 n96Var) {
        te2 te2Var = this.y.d;
        if (te2Var.T) {
            return false;
        }
        te2Var.T = true;
        e(new ke2(this, n96Var, (byte) 3), new gi(this, this.x, z, (Runnable) n96Var, (byte) 11));
        return true;
    }

    @Override // p96
    public final boolean b(boolean z, o96 o96Var) {
        te2 te2Var = this.y.d;
        if (te2Var.S) {
            return false;
        }
        te2Var.S = true;
        e(new ke2(this, o96Var, (byte) 3), new gi(this, this.x, z, (Runnable) o96Var, (byte) 10));
        return true;
    }

    public final void e(ke2 ke2Var, Runnable runnable) {
        te2 te2Var = this.y.d;
        if (hh2.T(te2Var.f)) {
            runnable.run();
        } else {
            te2Var.getMessagesController().R(te2Var.getParentActivity(), this.x.id, te2Var, new lb2((Object) this, (Object) runnable, (byte) 4), ke2Var);
        }
    }
}
