// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s45 implements q87 {
    public final oh0 a;
    public final jm0 b;
    public final rxb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public hva h;
    public boolean n;

    public s45(oh0 oh0Var, jm0 jm0Var, rxb rxbVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = rxbVar;
        this.d = i;
    }

    @Override // q87
    public final boolean a() {
        return false;
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        boolean z = hvaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, hva hvaVar, q06 q06Var) {
        FrameLayout frameLayout2;
        if (hvaVar == null || hvaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(q06Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = hvaVar;
        q06Var.p = new ky0(hvaVar, (byte) 2);
        hvaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) q06Var.H);
        return true;
    }

    @Override // q87
    public final boolean e() {
        return true;
    }

    @Override // q87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // q87
    public final boolean g() {
        return true;
    }

    @Override // q87
    public final int getButtonsGlassBackgroundColor() {
        return this.b.K1();
    }

    @Override // q87
    public final jm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // q87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // q87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // q87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // q87
    public final jm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // q87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // q87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // q87
    public final rxb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // q87
    public final int getMenuRise() {
        return bm.M(8.0f);
    }

    @Override // q87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // q87
    public final View getMenuView() {
        return this.f;
    }

    @Override // q87
    public final hva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // q87
    public final boolean h() {
        return true;
    }

    @Override // q87
    public final boolean i() {
        return false;
    }

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        rm0 c = this.a.e.c(hvaVar, null, false);
        c.q(this.b);
        zs8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    @Override // q87
    public final void setMenuGlassFrostedProgress(float f) {
        h55 h55Var = this.a.f;
        if (h55Var != null) {
            h55Var.j(f);
        }
    }
}
