// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lt1 extends p05 {
    public final /* synthetic */ ov1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt1(ov1 ov1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = ov1Var;
    }

    @Override // p05
    public final void y0() {
        ov1 ov1Var = this.i1;
        ov1Var.i6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        ov1Var.getMessagesController().v4(ov1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // p05
    public final void z0() {
        ov1 ov1Var = this.i1;
        ov1Var.getMessagesController().Q(ov1Var.getParentActivity(), ov1Var.e, ov1Var, new fe1(this, (byte) 10));
    }
}
