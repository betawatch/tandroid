// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ic2 extends kb {
    public final /* synthetic */ qfa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic2(qfa qfaVar, qfa qfaVar2) {
        super(qfaVar2);
        this.x = qfaVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        mc2 mc2Var = (mc2) this.x.c;
        ww5 parentLayout = mc2Var.getParentLayout();
        z = ((e) mc2Var).inPreviewMode;
        if (z || an.S1()) {
            return false;
        }
        z2 = ((e) mc2Var).inBubbleMode;
        return (z2 || an.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        mc2 mc2Var = (mc2) this.x.c;
        if (mc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) mc2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        mc2 mc2Var = (mc2) this.x.c;
        mc2Var.w.setVisibility(0);
        mc2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new zde((byte) 10, this, z)).start();
    }
}
