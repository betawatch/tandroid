// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pc2 extends kb {
    public final /* synthetic */ xfa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc2(xfa xfaVar, xfa xfaVar2) {
        super(xfaVar2);
        this.x = xfaVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        tc2 tc2Var = (tc2) this.x.c;
        dx5 parentLayout = tc2Var.getParentLayout();
        z = ((e) tc2Var).inPreviewMode;
        if (z || cn.S1()) {
            return false;
        }
        z2 = ((e) tc2Var).inBubbleMode;
        return (z2 || cn.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        tc2 tc2Var = (tc2) this.x.c;
        if (tc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) tc2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        tc2 tc2Var = (tc2) this.x.c;
        tc2Var.w.setVisibility(0);
        tc2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new xuc((byte) 10, this, z)).start();
    }
}
