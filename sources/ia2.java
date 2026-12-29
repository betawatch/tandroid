// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ia2 extends ib {
    public final /* synthetic */ p8a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia2(p8a p8aVar, p8a p8aVar2) {
        super(p8aVar2);
        this.x = p8aVar;
    }

    @Override // ib
    public final boolean b() {
        boolean z;
        boolean z2;
        ma2 ma2Var = (ma2) this.x.c;
        lr5 parentLayout = ma2Var.getParentLayout();
        z = ((e) ma2Var).inPreviewMode;
        if (z || nm.S1()) {
            return false;
        }
        z2 = ((e) ma2Var).inBubbleMode;
        return (z2 || nm.E || parentLayout == null) ? false : true;
    }

    @Override // ib
    public final void e(float f, float f2, boolean z) {
        ma2 ma2Var = (ma2) this.x.c;
        if (ma2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ma2Var.getParentLayout()).n;
        }
    }

    @Override // ib
    public final void g(boolean z) {
        ma2 ma2Var = (ma2) this.x.c;
        ma2Var.w.setVisibility(0);
        ma2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new s9f(this, z, (byte) 10)).start();
    }
}
