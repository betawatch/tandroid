// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lb2 extends qz5 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ mb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb2(mb2 mb2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = mb2Var;
        this.x = chat2;
    }

    @Override // qz5
    public final boolean a(boolean z, oz5 oz5Var) {
        pb2 pb2Var = this.y.d;
        if (pb2Var.Q) {
            return false;
        }
        pb2Var.Q = true;
        e(new kb2(this, oz5Var, (byte) 2), new kg(this, this.x, z, (Runnable) oz5Var, (byte) 11));
        return true;
    }

    @Override // qz5
    public final boolean b(boolean z, pz5 pz5Var) {
        pb2 pb2Var = this.y.d;
        if (pb2Var.P) {
            return false;
        }
        pb2Var.P = true;
        e(new kb2(this, pz5Var, (byte) 2), new kg(this, this.x, z, (Runnable) pz5Var, (byte) 10));
        return true;
    }

    public final void e(kb2 kb2Var, Runnable runnable) {
        pb2 pb2Var = this.y.d;
        if (ae2.T(pb2Var.f)) {
            runnable.run();
        } else {
            pb2Var.getMessagesController().R(pb2Var.getParentActivity(), this.x.id, pb2Var, new r82((Object) this, (Object) runnable, (byte) 4), kb2Var);
        }
    }
}
