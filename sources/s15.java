// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s15 implements s57 {
    public final pg0 a;
    public final zl0 b;
    public final atb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public uqa h;
    public boolean n;
    public boolean r;

    public s15(pg0 pg0Var, zl0 zl0Var, atb atbVar, int i) {
        this.a = pg0Var;
        this.b = zl0Var;
        this.c = atbVar;
        this.d = i;
    }

    @Override // s57
    public final boolean a() {
        return this.n;
    }

    @Override // s57
    public final void b(uqa uqaVar, r7 r7Var) {
        boolean z = uqaVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // s57
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // s57
    public final boolean d() {
        return true;
    }

    @Override // s57
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, uqa uqaVar, hx5 hx5Var) {
        FrameLayout frameLayout2;
        if (uqaVar == null || uqaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(hx5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = uqaVar;
        hx5Var.p = new nx0(uqaVar, (byte) 1);
        uqaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) hx5Var.F);
        return true;
    }

    @Override // s57
    public final boolean g() {
        return true;
    }

    @Override // s57
    public final int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.b;
        return zl0Var.a(zl0Var.e);
    }

    @Override // s57
    public final ml0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // s57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s57
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s57
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s57
    public final ml0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // s57
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // s57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s57
    public final atb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // s57
    public final int getMenuRise() {
        return gl.M(8.0f);
    }

    @Override // s57
    public final View getMenuView() {
        return this.f;
    }

    @Override // s57
    public final uqa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // s57
    public final boolean h() {
        return true;
    }

    @Override // s57
    public final boolean i() {
        return false;
    }

    @Override // s57
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // s57
    public final ul0 k(uqa uqaVar) {
        ul0 c = this.a.d.c(uqaVar, null, false);
        c.q(this.b);
        zo8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override // s57
    public final boolean l() {
        return false;
    }

    @Override // s57
    public final void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.a.e;
        if (e25Var != null) {
            e25Var.k(f);
        }
    }
}
