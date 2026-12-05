// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class da2 extends hb {
    public final /* synthetic */ fu x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da2(fu fuVar, fu fuVar2) {
        super(fuVar2);
        this.x = fuVar;
    }

    @Override // hb
    public final boolean b() {
        boolean z;
        boolean z2;
        ha2 ha2Var = (ha2) this.x.c;
        zo5 parentLayout = ha2Var.getParentLayout();
        z = ((e) ha2Var).inPreviewMode;
        if (z || pl.Q1()) {
            return false;
        }
        z2 = ((e) ha2Var).inBubbleMode;
        return (z2 || pl.E || parentLayout == null) ? false : true;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        ha2 ha2Var = (ha2) this.x.c;
        if (ha2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ha2Var.getParentLayout()).n;
        }
    }

    @Override // hb
    public final void g(boolean z) {
        ha2 ha2Var = (ha2) this.x.c;
        ha2Var.w.setVisibility(0);
        ha2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new mic((byte) 10, this, z)).start();
    }
}
