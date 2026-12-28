// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ha2 extends ib {
    public final /* synthetic */ u6a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha2(u6a u6aVar, u6a u6aVar2) {
        super(u6aVar2);
        this.x = u6aVar;
    }

    @Override // ib
    public final boolean b() {
        boolean z;
        boolean z2;
        la2 la2Var = (la2) this.x.c;
        jr5 parentLayout = la2Var.getParentLayout();
        z = ((e) la2Var).inPreviewMode;
        if (z || nm.S1()) {
            return false;
        }
        z2 = ((e) la2Var).inBubbleMode;
        return (z2 || nm.E || parentLayout == null) ? false : true;
    }

    @Override // ib
    public final void e(float f, float f2, boolean z) {
        la2 la2Var = (la2) this.x.c;
        if (la2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) la2Var.getParentLayout()).n;
        }
    }

    @Override // ib
    public final void g(boolean z) {
        la2 la2Var = (la2) this.x.c;
        la2Var.w.setVisibility(0);
        la2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new a6f(this, z, (byte) 10)).start();
    }
}
