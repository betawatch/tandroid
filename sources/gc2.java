// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gc2 extends b26 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ hc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc2(hc2 hc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = hc2Var;
        this.x = chat2;
    }

    @Override // b26
    public final boolean a(boolean z, z16 z16Var) {
        kc2 kc2Var = this.y.d;
        if (kc2Var.Q) {
            return false;
        }
        kc2Var.Q = true;
        e(new bc2(this, z16Var, (byte) 3), new eh(this, this.x, z, (Runnable) z16Var, (byte) 11));
        return true;
    }

    @Override // b26
    public final boolean b(boolean z, a26 a26Var) {
        kc2 kc2Var = this.y.d;
        if (kc2Var.P) {
            return false;
        }
        kc2Var.P = true;
        e(new bc2(this, a26Var, (byte) 3), new eh(this, this.x, z, (Runnable) a26Var, (byte) 10));
        return true;
    }

    public final void e(bc2 bc2Var, Runnable runnable) {
        kc2 kc2Var = this.y.d;
        if (ve2.T(kc2Var.f)) {
            runnable.run();
        } else {
            kc2Var.getMessagesController().R(kc2Var.getParentActivity(), this.x.id, kc2Var, new l92((Object) this, (Object) runnable, (byte) 4), bc2Var);
        }
    }
}
