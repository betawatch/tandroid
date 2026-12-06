// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ia2 extends jb {
    public final /* synthetic */ ku x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia2(ku kuVar, ku kuVar2) {
        super(kuVar2);
        this.x = kuVar;
    }

    @Override // jb
    public final boolean b() {
        boolean z;
        boolean z2;
        ma2 ma2Var = (ma2) this.x.c;
        fp5 parentLayout = ma2Var.getParentLayout();
        z = ((e) ma2Var).inPreviewMode;
        if (z || ul.Q1()) {
            return false;
        }
        z2 = ((e) ma2Var).inBubbleMode;
        return (z2 || ul.E || parentLayout == null) ? false : true;
    }

    @Override // jb
    public final void e(float f, float f2, boolean z) {
        ma2 ma2Var = (ma2) this.x.c;
        if (ma2Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) ma2Var.getParentLayout()).n;
        }
    }

    @Override // jb
    public final void g(boolean z) {
        ma2 ma2Var = (ma2) this.x.c;
        ma2Var.w.setVisibility(0);
        ma2Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new tic((byte) 10, this, z)).start();
    }
}
