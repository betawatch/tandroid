// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class er1 extends g92 {
    public final /* synthetic */ ov1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(ov1 ov1Var, Context context, ov1 ov1Var2, boolean z, atb atbVar) {
        super(context, ov1Var2, z, atbVar);
        this.B0 = ov1Var;
    }

    @Override // g92
    public final boolean a() {
        boolean z;
        ov1 ov1Var = this.B0;
        if (ov1Var.ob || ov1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) ov1Var).inBubbleMode;
        if (z || ov1Var.k0 == null || ov1Var.H3) {
            return false;
        }
        return !ov1Var.j8() || ov1Var.x4;
    }

    @Override // g92
    public final boolean d() {
        ov1 ov1Var = this.B0;
        TLRPC.User user = ov1Var.f;
        if (user != null && user.linked_community_id != 0) {
            ov1Var.showDialog(new aq2(ov1Var, ov1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = ov1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        ov1Var.showDialog(new aq2(ov1Var, ov1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // g92
    public final void f() {
        ov1 ov1Var = this.B0;
        ov1Var.Ba(ov1Var.i8() ? "" : null);
    }

    @Override // g92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
