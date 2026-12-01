// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class t15 implements t57 {
    public final pg0 a;
    public final zl0 b;
    public final ysb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public tqa h;
    public boolean n;
    public boolean r;

    public t15(pg0 pg0Var, zl0 zl0Var, ysb ysbVar, int i) {
        this.a = pg0Var;
        this.b = zl0Var;
        this.c = ysbVar;
        this.d = i;
    }

    @Override // t57
    public final boolean a() {
        return this.n;
    }

    @Override // t57
    public final void b(tqa tqaVar, r7 r7Var) {
        boolean z = tqaVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // t57
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // t57
    public final boolean d() {
        return true;
    }

    @Override // t57
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, tqa tqaVar, ix5 ix5Var) {
        FrameLayout frameLayout2;
        if (tqaVar == null || tqaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(ix5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = tqaVar;
        ix5Var.p = new nx0(tqaVar, (byte) 1);
        tqaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) ix5Var.F);
        return true;
    }

    @Override // t57
    public final boolean g() {
        return true;
    }

    @Override // t57
    public final int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.b;
        return zl0Var.a(zl0Var.e);
    }

    @Override // t57
    public final ml0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // t57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // t57
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // t57
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // t57
    public final ml0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // t57
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // t57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // t57
    public final ysb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // t57
    public final int getMenuRise() {
        return gl.M(8.0f);
    }

    @Override // t57
    public final View getMenuView() {
        return this.f;
    }

    @Override // t57
    public final tqa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // t57
    public final boolean h() {
        return true;
    }

    @Override // t57
    public final boolean i() {
        return false;
    }

    @Override // t57
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // t57
    public final ul0 k(tqa tqaVar) {
        ul0 c = this.a.d.c(tqaVar, null, false);
        c.q(this.b);
        yo8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override // t57
    public final boolean l() {
        return false;
    }

    @Override // t57
    public final void setMenuGlassFrostedProgress(float f) {
        f25 f25Var = this.a.e;
        if (f25Var != null) {
            f25Var.k(f);
        }
    }
}
