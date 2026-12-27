// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mv1 extends z85 {
    public final /* synthetic */ qx1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv1(qx1 qx1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = qx1Var;
    }

    @Override // z85
    public final void A0() {
        qx1 qx1Var = this.l1;
        qx1Var.getMessagesController().Q(qx1Var.getParentActivity(), qx1Var.e, qx1Var, new te1(this, (byte) 11));
    }

    @Override // z85
    public final void z0() {
        qx1 qx1Var = this.l1;
        qx1Var.o6();
        UndoView undoView = qx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        qx1Var.getMessagesController().C4(qx1Var.q6, "CONVERT_GIGAGROUP");
    }
}
