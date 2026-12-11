// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ka2 extends jb {
    public final /* synthetic */ f6a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(f6a f6aVar, f6a f6aVar2) {
        super(f6aVar2);
        this.x = f6aVar;
    }

    @Override // jb
    public final boolean b() {
        boolean z;
        boolean z2;
        oa2 oa2Var = (oa2) this.x.c;
        iq5 parentLayout = oa2Var.getParentLayout();
        z = ((e) oa2Var).inPreviewMode;
        if (z || am.R1()) {
            return false;
        }
        z2 = ((e) oa2Var).inBubbleMode;
        return (z2 || am.E || parentLayout == null) ? false : true;
    }

    @Override // jb
    public final void e(float f, float f2, boolean z) {
        oa2 oa2Var = (oa2) this.x.c;
        if (oa2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) oa2Var.getParentLayout()).n;
        }
    }

    @Override // jb
    public final void g(boolean z) {
        oa2 oa2Var = (oa2) this.x.c;
        oa2Var.w.setVisibility(0);
        oa2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new cjc((byte) 10, this, z)).start();
    }
}
