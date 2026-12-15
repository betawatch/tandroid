// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class na2 extends kb {
    public final /* synthetic */ j7a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(j7a j7aVar, j7a j7aVar2) {
        super(j7aVar2);
        this.x = j7aVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        ra2 ra2Var = (ra2) this.x.c;
        dr5 parentLayout = ra2Var.getParentLayout();
        z = ((e) ra2Var).inPreviewMode;
        if (z || bm.R1()) {
            return false;
        }
        z2 = ((e) ra2Var).inBubbleMode;
        return (z2 || bm.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        ra2 ra2Var = (ra2) this.x.c;
        if (ra2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ra2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        ra2 ra2Var = (ra2) this.x.c;
        ra2Var.w.setVisibility(0);
        ra2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vkc((byte) 10, this, z)).start();
    }
}
