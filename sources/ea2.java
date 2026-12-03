// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ea2 extends hb {
    public final /* synthetic */ fu x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea2(fu fuVar, fu fuVar2) {
        super(fuVar2);
        this.x = fuVar;
    }

    @Override // hb
    public final boolean b() {
        boolean z;
        boolean z2;
        ia2 ia2Var = (ia2) this.x.c;
        so5 parentLayout = ia2Var.getParentLayout();
        z = ((e) ia2Var).inPreviewMode;
        if (z || pl.Q1()) {
            return false;
        }
        z2 = ((e) ia2Var).inBubbleMode;
        return (z2 || pl.E || parentLayout == null) ? false : true;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        ia2 ia2Var = (ia2) this.x.c;
        if (ia2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ia2Var.getParentLayout()).n;
        }
    }

    @Override // hb
    public final void g(boolean z) {
        ia2 ia2Var = (ia2) this.x.c;
        ia2Var.w.setVisibility(0);
        ia2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new xgc((byte) 10, this, z)).start();
    }
}
