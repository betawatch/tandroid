// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k82 extends kb {
    public final /* synthetic */ ey9 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(ey9 ey9Var, ey9 ey9Var2) {
        super(ey9Var2);
        this.x = ey9Var;
    }

    @Override // kb
    public final boolean b() {
        boolean z;
        boolean z2;
        m82 m82Var = (m82) this.x.c;
        hm5 parentLayout = m82Var.getParentLayout();
        z = ((e) m82Var).inPreviewMode;
        if (z || pm.S1()) {
            return false;
        }
        z2 = ((e) m82Var).inBubbleMode;
        return (z2 || pm.E || parentLayout == null) ? false : true;
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        m82 m82Var = (m82) this.x.c;
        if (m82Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) m82Var.getParentLayout()).n;
        }
    }

    @Override // kb
    public final void g(boolean z) {
        m82 m82Var = (m82) this.x.c;
        m82Var.w.setVisibility(0);
        m82Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new xhf(this, z, (byte) 10)).start();
    }
}
