// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hu1 extends e35 {
    public final /* synthetic */ kw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(kw1 kw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = kw1Var;
    }

    @Override // e35
    public final void y0() {
        kw1 kw1Var = this.i1;
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        kw1Var.getMessagesController().w4(kw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // e35
    public final void z0() {
        kw1 kw1Var = this.i1;
        kw1Var.getMessagesController().Q(kw1Var.getParentActivity(), kw1Var.e, kw1Var, new cf1(this, (byte) 10));
    }
}
