// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eu1 extends s35 {
    public final /* synthetic */ gw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(gw1 gw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = gw1Var;
    }

    @Override // s35
    public final void y0() {
        gw1 gw1Var = this.i1;
        gw1Var.h6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        gw1Var.getMessagesController().w4(gw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // s35
    public final void z0() {
        gw1 gw1Var = this.i1;
        gw1Var.getMessagesController().Q(gw1Var.getParentActivity(), gw1Var.e, gw1Var, new ff1(this, (byte) 9));
    }
}
