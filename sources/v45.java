// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v45 implements u87 {
    public final oh0 a;
    public final jm0 b;
    public final ayb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public lva h;
    public boolean n;

    public v45(oh0 oh0Var, jm0 jm0Var, ayb aybVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = aybVar;
        this.d = i;
    }

    @Override // u87
    public final boolean a() {
        return false;
    }

    @Override // u87
    public final void b(lva lvaVar, t7 t7Var) {
        boolean z = lvaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // u87
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, lva lvaVar, t06 t06Var) {
        FrameLayout frameLayout2;
        if (lvaVar == null || lvaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(t06Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = lvaVar;
        t06Var.p = new ky0(lvaVar, (byte) 2);
        lvaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) t06Var.H);
        return true;
    }

    @Override // u87
    public final boolean e() {
        return true;
    }

    @Override // u87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // u87
    public final boolean g() {
        return true;
    }

    @Override // u87
    public final int getButtonsGlassBackgroundColor() {
        return this.b.K1();
    }

    @Override // u87
    public final jm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // u87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // u87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // u87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // u87
    public final jm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // u87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // u87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // u87
    public final ayb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // u87
    public final int getMenuRise() {
        return bm.M(8.0f);
    }

    @Override // u87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // u87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // u87
    public final View getMenuView() {
        return this.f;
    }

    @Override // u87
    public final lva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // u87
    public final boolean h() {
        return true;
    }

    @Override // u87
    public final boolean i() {
        return false;
    }

    @Override // u87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // u87
    public final rm0 k(lva lvaVar) {
        rm0 c = this.a.e.c(lvaVar, null, false);
        c.q(this.b);
        dt8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // u87
    public final boolean l() {
        return false;
    }

    @Override // u87
    public final void setMenuGlassFrostedProgress(float f) {
        k55 k55Var = this.a.f;
        if (k55Var != null) {
            k55Var.j(f);
        }
    }
}
