// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jt1 extends vb2 {
    public final /* synthetic */ qx1 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt1(qx1 qx1Var, Context context, qx1 qx1Var2, boolean z, bqd bqdVar) {
        super(context, qx1Var2, z, bqdVar);
        this.E0 = qx1Var;
    }

    @Override // vb2
    public final boolean a() {
        boolean z;
        qx1 qx1Var = this.E0;
        if (qx1Var.yb || qx1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) qx1Var).inBubbleMode;
        if (z || qx1Var.o0 == null || qx1Var.L3) {
            return false;
        }
        return (!qx1Var.u8() || qx1Var.B4) && !nee.B(qx1Var.f);
    }

    @Override // vb2
    public final boolean d() {
        qx1 qx1Var = this.E0;
        TLRPC.User user = qx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            qx1Var.showDialog(new ht2(qx1Var, qx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = qx1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        qx1Var.showDialog(new ht2(qx1Var, qx1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // vb2
    public final void f() {
        qx1 qx1Var = this.E0;
        qx1Var.Ma(qx1Var.t8() ? "" : null);
    }

    @Override // vb2
    public final boolean o() {
        return this.E0.k4 == 3;
    }
}
