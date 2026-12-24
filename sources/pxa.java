// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pxa implements y97 {
    public final mxa a;
    public final oh0 b;
    public final k0c c;
    public final vm0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public pxa(mxa mxaVar, oh0 oh0Var, k0c k0cVar) {
        this.a = mxaVar;
        this.b = oh0Var;
        this.c = k0cVar;
        this.d = v7e.m(k0cVar);
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(mxa mxaVar, t7 t7Var) {
        boolean z = mxaVar != null;
        if (this.f != z) {
            this.f = z;
            View view = this.e;
            if (z) {
                this.h = view.getVisibility();
                this.e.setVisibility(4);
            } else if (view.getVisibility() == 4) {
                this.e.setVisibility(this.h);
            }
        }
    }

    @Override // y97
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // y97
    public final boolean e() {
        return false;
    }

    @Override // y97
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // y97
    public final boolean g() {
        return true;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        vm0 vm0Var = this.d;
        return vm0Var.a(vm0Var.e);
    }

    @Override // y97
    public final im0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // y97
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y97
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y97
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final im0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // y97
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final k0c getMenuResourcesProvider() {
        return this.c;
    }

    @Override // y97
    public final int getMenuRise() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // y97
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override // y97
    public final View getMenuView() {
        return this.e;
    }

    @Override // y97
    public final mxa getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return false;
    }

    @Override // y97
    public final boolean i() {
        View view = this.e;
        if (view == null || this.n) {
            return false;
        }
        int[] iArr = this.x;
        view.getLocationOnScreen(iArr);
        View view2 = this.e;
        Rect rect = this.y;
        view2.getWindowVisibleDisplayFrame(rect);
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : bm.q.y / 2);
    }

    @Override // y97
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // y97
    public final qm0 k(mxa mxaVar) {
        qm0 c = this.b.e.c(mxaVar, null, false);
        c.q(this.d);
        vu8.s(c, bm.M(21.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean l() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        v55 v55Var = this.b.f;
        if (v55Var != null) {
            v55Var.l(f);
        }
    }
}
