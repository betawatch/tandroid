// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s92 extends hb {
    public final /* synthetic */ su x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(su suVar, su suVar2) {
        super(suVar2);
        this.x = suVar;
    }

    @Override // hb
    public final boolean b() {
        boolean z;
        boolean z2;
        w92 w92Var = (w92) this.x.c;
        qm5 parentLayout = w92Var.getParentLayout();
        z = ((e) w92Var).inPreviewMode;
        if (z || hm.O1()) {
            return false;
        }
        z2 = ((e) w92Var).inBubbleMode;
        return (z2 || hm.E || parentLayout == null) ? false : true;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        w92 w92Var = (w92) this.x.c;
        if (w92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) w92Var.getParentLayout()).n;
        }
    }

    @Override // hb
    public final void g(int i, boolean z) {
        w92 w92Var = (w92) this.x.c;
        w92Var.w.setVisibility(0);
        w92Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new zdc((byte) 10, this, z)).start();
    }
}
