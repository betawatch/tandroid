// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class da2 extends hb {
    public final /* synthetic */ eu x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da2(eu euVar, eu euVar2) {
        super(euVar2);
        this.x = euVar;
    }

    @Override // hb
    public final boolean b() {
        boolean z;
        boolean z2;
        ha2 ha2Var = (ha2) this.x.c;
        ro5 parentLayout = ha2Var.getParentLayout();
        z = ((e) ha2Var).inPreviewMode;
        if (z || ol.P1()) {
            return false;
        }
        z2 = ((e) ha2Var).inBubbleMode;
        return (z2 || ol.E || parentLayout == null) ? false : true;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        ha2 ha2Var = (ha2) this.x.c;
        if (ha2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ha2Var.getParentLayout()).n;
        }
    }

    @Override // hb
    public final void g(boolean z) {
        ha2 ha2Var = (ha2) this.x.c;
        ha2Var.w.setVisibility(0);
        ha2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new xgc((byte) 10, this, z)).start();
    }
}
