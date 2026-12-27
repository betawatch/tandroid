// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nv1 extends a95 {
    public final /* synthetic */ rx1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(rx1 rx1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = rx1Var;
    }

    @Override // a95
    public final void A0() {
        rx1 rx1Var = this.l1;
        rx1Var.getMessagesController().Q(rx1Var.getParentActivity(), rx1Var.e, rx1Var, new ue1(this, (byte) 11));
    }

    @Override // a95
    public final void z0() {
        rx1 rx1Var = this.l1;
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        rx1Var.getMessagesController().C4(rx1Var.q6, "CONVERT_GIGAGROUP");
    }
}
