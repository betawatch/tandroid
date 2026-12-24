// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rc2 extends kb {
    public final /* synthetic */ wga x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc2(wga wgaVar, wga wgaVar2) {
        super(wgaVar2);
        this.x = wgaVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        vc2 vc2Var = (vc2) this.x.c;
        hx5 parentLayout = vc2Var.getParentLayout();
        z = ((e) vc2Var).inPreviewMode;
        if (z || cn.S1()) {
            return false;
        }
        z2 = ((e) vc2Var).inBubbleMode;
        return (z2 || cn.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        vc2 vc2Var = (vc2) this.x.c;
        if (vc2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) vc2Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        vc2 vc2Var = (vc2) this.x.c;
        vc2Var.w.setVisibility(0);
        vc2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new gwc((byte) 10, this, z)).start();
    }
}
