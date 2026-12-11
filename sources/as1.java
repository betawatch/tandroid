// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class as1 extends aa2 {
    public final /* synthetic */ hw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as1(hw1 hw1Var, Context context, hw1 hw1Var2, boolean z, ewb ewbVar) {
        super(context, hw1Var2, z, ewbVar);
        this.B0 = hw1Var;
    }

    @Override // aa2
    public final boolean a() {
        boolean z;
        hw1 hw1Var = this.B0;
        if (hw1Var.sb || hw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) hw1Var).inBubbleMode;
        if (z || hw1Var.k0 == null || hw1Var.H3) {
            return false;
        }
        return (!hw1Var.k8() || hw1Var.x4) && !rjc.B(hw1Var.f);
    }

    @Override // aa2
    public final boolean d() {
        hw1 hw1Var = this.B0;
        TLRPC.User user = hw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            hw1Var.showDialog(new wq2(hw1Var, hw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        hw1Var.showDialog(new wq2(hw1Var, hw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // aa2
    public final void f() {
        hw1 hw1Var = this.B0;
        hw1Var.Ca(hw1Var.j8() ? "" : null);
    }

    @Override // aa2
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
