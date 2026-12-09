// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cs1 extends ca2 {
    public final /* synthetic */ kw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs1(kw1 kw1Var, Context context, kw1 kw1Var2, boolean z, iwb iwbVar) {
        super(context, kw1Var2, z, iwbVar);
        this.B0 = kw1Var;
    }

    @Override // ca2
    public final boolean a() {
        boolean z;
        kw1 kw1Var = this.B0;
        if (kw1Var.ob || kw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) kw1Var).inBubbleMode;
        if (z || kw1Var.k0 == null || kw1Var.H3) {
            return false;
        }
        return !kw1Var.j8() || kw1Var.x4;
    }

    @Override // ca2
    public final boolean d() {
        kw1 kw1Var = this.B0;
        TLRPC.User user = kw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            kw1Var.showDialog(new xq2(kw1Var, kw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        kw1Var.showDialog(new xq2(kw1Var, kw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // ca2
    public final void f() {
        kw1 kw1Var = this.B0;
        kw1Var.Ba(kw1Var.i8() ? "" : null);
    }

    @Override // ca2
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
