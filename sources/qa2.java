// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qa2 extends ox5 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ ra2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa2(ra2 ra2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ra2Var;
        this.x = chat2;
    }

    @Override // ox5
    public final boolean a(boolean z, mx5 mx5Var) {
        ua2 ua2Var = this.y.d;
        if (ua2Var.Q) {
            return false;
        }
        ua2Var.Q = true;
        e(new la2(this, mx5Var, (byte) 3), new kg(this, this.x, z, (Runnable) mx5Var, (byte) 11));
        return true;
    }

    @Override // ox5
    public final boolean b(boolean z, nx5 nx5Var) {
        ua2 ua2Var = this.y.d;
        if (ua2Var.P) {
            return false;
        }
        ua2Var.P = true;
        e(new la2(this, nx5Var, (byte) 3), new kg(this, this.x, z, (Runnable) nx5Var, (byte) 10));
        return true;
    }

    public final void e(la2 la2Var, Runnable runnable) {
        ua2 ua2Var = this.y.d;
        if (fd2.T(ua2Var.f)) {
            runnable.run();
        } else {
            ua2Var.getMessagesController().R(ua2Var.getParentActivity(), this.x.id, ua2Var, new w72((Object) this, (Object) runnable, (byte) 4), la2Var);
        }
    }
}
