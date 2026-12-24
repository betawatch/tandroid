// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ma2 extends kb {
    public final /* synthetic */ k9a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(k9a k9aVar, k9a k9aVar2) {
        super(k9aVar2);
        this.x = k9aVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        qa2 qa2Var = (qa2) this.x.c;
        tr5 parentLayout = qa2Var.getParentLayout();
        z = ((e) qa2Var).inPreviewMode;
        if (z || bm.S1()) {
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
        qa2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new ync((byte) 10, this, z)).start();
    }
}
