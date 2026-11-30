// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b05 implements s37 {
    public final eg0 a;
    public final ol0 b;
    public final kqb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public foa h;
    public boolean n;
    public boolean r;

    public b05(eg0 eg0Var, ol0 ol0Var, kqb kqbVar, int i) {
        this.a = eg0Var;
        this.b = ol0Var;
        this.c = kqbVar;
        this.d = i;
    }

    @Override // s37
    public final boolean a() {
        return this.n;
    }

    @Override // s37
    public final void b(foa foaVar, r7 r7Var) {
        boolean z = foaVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // s37
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // s37
    public final boolean d() {
        return true;
    }

    public final boolean e(FrameLayout frameLayout, View view, boolean z, foa foaVar, gv5 gv5Var) {
        FrameLayout frameLayout2;
        if (foaVar == null || foaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(gv5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = foaVar;
        gv5Var.p = new cx0(foaVar, (byte) 1);
        foaVar.e(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) gv5Var.F);
        return true;
    }

    @Override // s37
    public final boolean f() {
        return true;
    }

    @Override // s37
    public final boolean g() {
        return true;
    }

    @Override // s37
    public final int getButtonsGlassBackgroundColor() {
        ol0 ol0Var = this.b;
        return ol0Var.a(ol0Var.e);
    }

    @Override // s37
    public final bl0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // s37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s37
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s37
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s37
    public final bl0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // s37
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // s37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s37
    public final kqb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // s37
    public final int getMenuRise() {
        return gl.M(8.0f);
    }

    @Override // s37
    public final View getMenuView() {
        return this.f;
    }

    @Override // s37
    public final foa getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // s37
    public final boolean h() {
        return false;
    }

    @Override // s37
    public final jl0 i(foa foaVar) {
        jl0 c = this.a.d.c(foaVar, null, false);
        c.q(this.b);
        km8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override // s37
    public final void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = this.a.e;
        if (m05Var != null) {
            m05Var.k(f);
        }
    }
}
