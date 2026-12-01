// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class er1 extends g92 {
    public final /* synthetic */ ov1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er1(ov1 ov1Var, Context context, ov1 ov1Var2, boolean z, ysb ysbVar) {
        super(context, ov1Var2, z, ysbVar);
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
        return !ov1Var.i8() || ov1Var.x4;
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
        ov1Var.Aa(ov1Var.h8() ? "" : null);
    }

    @Override // g92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
