// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class na5 implements qf7 {
    public final wi0 a;
    public final wn0 b;
    public final krd c;
    public final int d;
    public FrameLayout e;
    public View f;
    public w4b h;
    public boolean n;

    public na5(wi0 wi0Var, wn0 wn0Var, krd krdVar, int i) {
        this.a = wi0Var;
        this.b = wn0Var;
        this.c = krdVar;
        this.d = i;
    }

    @Override // qf7
    public final boolean a() {
        return false;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z = w4bVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, w4b w4bVar, y66 y66Var) {
        FrameLayout frameLayout2;
        if (w4bVar == null || w4bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(y66Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = w4bVar;
        y66Var.p = new sz0(w4bVar, (byte) 2);
        w4bVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) y66Var.H);
        return true;
    }

    @Override // qf7
    public final boolean f() {
        return true;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // qf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // qf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return this.c;
    }

    @Override // qf7
    public final int getMenuRise() {
        return an.M(8.0f);
    }

    @Override // qf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public final View getMenuView() {
        return this.f;
    }

    @Override // qf7
    public final w4b getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // qf7
    public final boolean i() {
        return true;
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
    public final boolean k() {
        return false;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        eo0 c = this.a.e.c(w4bVar, null, false);
        c.q(this.b);
        g19.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.a.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }
}
