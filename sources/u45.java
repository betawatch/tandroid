// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u45 implements t87 {
    public final oh0 a;
    public final jm0 b;
    public final yxb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public kva h;
    public boolean n;

    public u45(oh0 oh0Var, jm0 jm0Var, yxb yxbVar, int i) {
        this.a = oh0Var;
        this.b = jm0Var;
        this.c = yxbVar;
        this.d = i;
    }

    @Override // t87
    public final boolean a() {
        return false;
    }

    @Override // t87
    public final void b(kva kvaVar, t7 t7Var) {
        boolean z = kvaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // t87
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, kva kvaVar, s06 s06Var) {
        FrameLayout frameLayout2;
        if (kvaVar == null || kvaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(s06Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = kvaVar;
        s06Var.p = new ky0(kvaVar, (byte) 2);
        kvaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) s06Var.H);
        return true;
    }

    @Override // t87
    public final boolean e() {
        return true;
    }

    @Override // t87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // t87
    public final boolean g() {
        return true;
    }

    @Override // t87
    public final int getButtonsGlassBackgroundColor() {
        return this.b.K1();
    }

    @Override // t87
    public final jm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // t87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // t87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // t87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // t87
    public final jm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // t87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // t87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // t87
    public final yxb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // t87
    public final int getMenuRise() {
        return bm.M(8.0f);
    }

    @Override // t87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // t87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // t87
    public final View getMenuView() {
        return this.f;
    }

    @Override // t87
    public final kva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // t87
    public final boolean h() {
        return true;
    }

    @Override // t87
    public final boolean i() {
        return false;
    }

    @Override // t87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // t87
    public final rm0 k(kva kvaVar) {
        rm0 c = this.a.e.c(kvaVar, null, false);
        c.q(this.b);
        ct8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // t87
    public final boolean l() {
        return false;
    }

    @Override // t87
    public final void setMenuGlassFrostedProgress(float f) {
        j55 j55Var = this.a.f;
        if (j55Var != null) {
            j55Var.j(f);
        }
    }
}
