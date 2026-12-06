// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class du1 extends z15 {
    public final /* synthetic */ gw1 i1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du1(gw1 gw1Var, Activity activity, e eVar) {
        super(activity, eVar);
        this.i1 = gw1Var;
    }

    @Override // z15
    public final void y0() {
        gw1 gw1Var = this.i1;
        gw1Var.i6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(75, 0L, null);
        gw1Var.getMessagesController().w4(gw1Var.l6, "CONVERT_GIGAGROUP");
    }

    @Override // z15
    public final void z0() {
        gw1 gw1Var = this.i1;
        gw1Var.getMessagesController().Q(gw1Var.getParentActivity(), gw1Var.e, gw1Var, new gf1(this, (byte) 9));
    }
}
