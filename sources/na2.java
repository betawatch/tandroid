// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class na2 extends kb {
    public final /* synthetic */ m7a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(m7a m7aVar, m7a m7aVar2) {
        super(m7aVar2);
        this.x = m7aVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        ra2 ra2Var = (ra2) this.x.c;
        fr5 parentLayout = ra2Var.getParentLayout();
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
        ra2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new clc((byte) 10, this, z)).start();
    }
}
