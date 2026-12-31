// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b92 extends kb {
    public final /* synthetic */ o2a x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b92(o2a o2aVar, o2a o2aVar2) {
        super(o2aVar2);
        this.x = o2aVar;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        f92 f92Var = (f92) this.x.c;
        fo5 parentLayout = f92Var.getParentLayout();
        z = ((e) f92Var).inPreviewMode;
        if (z || pm.S1()) {
            return false;
        }
        z2 = ((e) f92Var).inBubbleMode;
        return (z2 || pm.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        f92 f92Var = (f92) this.x.c;
        if (f92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) f92Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        f92 f92Var = (f92) this.x.c;
        f92Var.w.setVisibility(0);
        f92Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new yhf(this, z, (byte) 10)).start();
    }
}
