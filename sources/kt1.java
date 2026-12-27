// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kt1 extends wb2 {
    public final /* synthetic */ rx1 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(rx1 rx1Var, Context context, rx1 rx1Var2, boolean z, krd krdVar) {
        super(context, rx1Var2, z, krdVar);
        this.E0 = rx1Var;
    }

    @Override // wb2
    public final boolean a() {
        boolean z;
        rx1 rx1Var = this.E0;
        if (rx1Var.yb || rx1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) rx1Var).inBubbleMode;
        if (z || rx1Var.o0 == null || rx1Var.L3) {
            return false;
        }
        return (!rx1Var.u8() || rx1Var.B4) && !zfe.B(rx1Var.f);
    }

    @Override // wb2
    public final boolean d() {
        rx1 rx1Var = this.E0;
        TLRPC.User user = rx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            rx1Var.showDialog(new it2(rx1Var, rx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = rx1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        rx1Var.showDialog(new it2(rx1Var, rx1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // wb2
    public final void f() {
        rx1 rx1Var = this.E0;
        rx1Var.Ma(rx1Var.t8() ? "" : null);
    }

    @Override // wb2
    public final boolean o() {
        return this.E0.k4 == 3;
    }
}
