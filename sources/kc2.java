// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kc2 extends n36 {
    public final /* synthetic */ TLRPC.Chat x;
    public final /* synthetic */ lc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc2(lc2 lc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = lc2Var;
        this.x = chat2;
    }

    @Override // n36
    public final boolean a(boolean z, l36 l36Var) {
        oc2 oc2Var = this.y.d;
        if (oc2Var.Q) {
            return false;
        }
        oc2Var.Q = true;
        e(new jc2(this, l36Var, (byte) 1), new fh(this, this.x, z, (Runnable) l36Var, (byte) 11));
        return true;
    }

    @Override // n36
    public final boolean b(boolean z, m36 m36Var) {
        oc2 oc2Var = this.y.d;
        if (oc2Var.P) {
            return false;
        }
        oc2Var.P = true;
        e(new jc2(this, m36Var, (byte) 1), new fh(this, this.x, z, (Runnable) m36Var, (byte) 10));
        return true;
    }

    public final void e(jc2 jc2Var, Runnable runnable) {
        oc2 oc2Var = this.y.d;
        if (bf2.T(oc2Var.f)) {
            runnable.run();
        } else {
            oc2Var.getMessagesController().R(oc2Var.getParentActivity(), this.x.id, oc2Var, new g92((Object) this, (Object) runnable, (byte) 4), jc2Var);
        }
    }
}
