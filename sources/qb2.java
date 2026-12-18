// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qb2 extends kb {
    public final /* synthetic */ gfa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(gfa gfaVar, gfa gfaVar2) {
        super(gfaVar2);
        this.x = gfaVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        ub2 ub2Var = (ub2) this.x.c;
        aw5 parentLayout = ub2Var.getParentLayout();
        z = ((e) ub2Var).inPreviewMode;
        if (z || cm.R1()) {
            return false;
        }
        z2 = ((e) ub2Var).inBubbleMode;
        return (z2 || cm.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        ub2 ub2Var = (ub2) this.x.c;
        if (ub2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ub2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        ub2 ub2Var = (ub2) this.x.c;
        ub2Var.w.setVisibility(0);
        ub2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new ytc((byte) 10, this, z)).start();
    }
}
