// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jc2 extends kb {
    public final /* synthetic */ pga x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc2(pga pgaVar, pga pgaVar2) {
        super(pgaVar2);
        this.x = pgaVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        nc2 nc2Var = (nc2) this.x.c;
        yw5 parentLayout = nc2Var.getParentLayout();
        z = ((e) nc2Var).inPreviewMode;
        if (z || an.S1()) {
            return false;
        }
        z2 = ((e) nc2Var).inBubbleMode;
        return (z2 || an.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        nc2 nc2Var = (nc2) this.x.c;
        if (nc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) nc2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        nc2 nc2Var = (nc2) this.x.c;
        nc2Var.w.setVisibility(0);
        nc2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new lfe((byte) 10, this, z)).start();
    }
}
