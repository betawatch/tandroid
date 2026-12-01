// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q92 extends gb {
    public final /* synthetic */ rt x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(rt rtVar, rt rtVar2) {
        super(rtVar2);
        this.x = rtVar;
    }

    @Override // gb
    public final boolean b() {
        boolean z;
        boolean z2;
        u92 u92Var = (u92) this.x.c;
        wn5 parentLayout = u92Var.getParentLayout();
        z = ((e) u92Var).inPreviewMode;
        if (z || gl.P1()) {
            return false;
        }
        z2 = ((e) u92Var).inBubbleMode;
        return (z2 || gl.E || parentLayout == null) ? false : true;
    }

    @Override // gb
    public final void e(float f, float f2, boolean z) {
        u92 u92Var = (u92) this.x.c;
        if (u92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) u92Var.getParentLayout()).n;
        }
    }

    @Override // gb
    public final void g(boolean z) {
        u92 u92Var = (u92) this.x.c;
        u92Var.w.setVisibility(0);
        u92Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new cgc((byte) 10, this, z)).start();
    }
}
