// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uv1 extends g95 {
    public final /* synthetic */ yx1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(yx1 yx1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.l1 = yx1Var;
    }

    @Override // g95
    public final void A0() {
        yx1 yx1Var = this.l1;
        yx1Var.getMessagesController().Q(yx1Var.getParentActivity(), yx1Var.e, yx1Var, new af1(this, (byte) 11));
    }

    @Override // g95
    public final void z0() {
        yx1 yx1Var = this.l1;
        yx1Var.o6();
        UndoView undoView = yx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        yx1Var.getMessagesController().A4(yx1Var.p6, "CONVERT_GIGAGROUP");
    }
}
