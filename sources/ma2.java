// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ma2 extends kb {
    public final /* synthetic */ pu x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(pu puVar, pu puVar2) {
        super(puVar2);
        this.x = puVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        qa2 qa2Var = (qa2) this.x.c;
        jq5 parentLayout = qa2Var.getParentLayout();
        z = ((e) qa2Var).inPreviewMode;
        if (z || bm.R1()) {
            return false;
        }
        z2 = ((e) qa2Var).inBubbleMode;
        return (z2 || bm.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        qa2 qa2Var = (qa2) this.x.c;
        if (qa2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) qa2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        qa2 qa2Var = (qa2) this.x.c;
        qa2Var.w.setVisibility(0);
        qa2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new mjc((byte) 10, this, z)).start();
    }
}
