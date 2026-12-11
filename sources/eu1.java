// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class eu1 extends e35 {
    public final /* synthetic */ hw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(hw1 hw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = hw1Var;
    }

    @Override // e35
    public final void y0() {
        hw1 hw1Var = this.i1;
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        hw1Var.getMessagesController().w4(hw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // e35
    public final void z0() {
        hw1 hw1Var = this.i1;
        hw1Var.getMessagesController().Q(hw1Var.getParentActivity(), hw1Var.e, hw1Var, new bf1(this, (byte) 10));
    }
}
