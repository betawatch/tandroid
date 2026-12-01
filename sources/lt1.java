// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lt1 extends q05 {
    public final /* synthetic */ ov1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(ov1 ov1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = ov1Var;
    }

    @Override // q05
    public final void y0() {
        ov1 ov1Var = this.i1;
        ov1Var.h6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        ov1Var.getMessagesController().v4(ov1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // q05
    public final void z0() {
        ov1 ov1Var = this.i1;
        ov1Var.getMessagesController().Q(ov1Var.getParentActivity(), ov1Var.e, ov1Var, new fe1(this, (byte) 10));
    }
}
