// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ma5 implements cf7 {
    public final wi0 a;
    public final wn0 b;
    public final bqd c;
    public final int d;
    public FrameLayout e;
    public View f;
    public x3b h;
    public boolean n;

    public ma5(wi0 wi0Var, wn0 wn0Var, bqd bqdVar, int i) {
        this.a = wi0Var;
        this.b = wn0Var;
        this.c = bqdVar;
        this.d = i;
    }

    @Override // cf7
    public final boolean a() {
        return false;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        boolean z = x3bVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // cf7
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, x3b x3bVar, w66 w66Var) {
        FrameLayout frameLayout2;
        if (x3bVar == null || x3bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(w66Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = x3bVar;
        w66Var.p = new sz0(x3bVar, (byte) 2);
        x3bVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) w66Var.H);
        return true;
    }

    @Override // cf7
    public final boolean f() {
        return true;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // cf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // cf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // cf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // cf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // cf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // cf7
    public final bqd getMenuResourcesProvider() {
        return this.c;
    }

    @Override // cf7
    public final int getMenuRise() {
        return an.M(8.0f);
    }

    @Override // cf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // cf7
    public final View getMenuView() {
        return this.f;
    }

    @Override // cf7
    public final x3b getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // cf7
    public final boolean h() {
        return true;
    }

    @Override // cf7
    public final boolean i() {
        return true;
    }

    @Override // cf7
    public final /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    @Override // cf7
    public final boolean k() {
        return false;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        eo0 c = this.a.e.c(x3bVar, null, false);
        c.q(this.b);
        g09.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = this.a.f;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
    }
}
