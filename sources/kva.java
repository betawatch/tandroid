// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kva implements q87 {
    public final hva a;
    public final oh0 b;
    public final rxb c;
    public final xm0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public kva(hva hvaVar, oh0 oh0Var, rxb rxbVar) {
        this.a = hvaVar;
        this.b = oh0Var;
        this.c = rxbVar;
        this.d = g4e.l(rxbVar);
    }

    @Override // q87
    public final boolean a() {
        return false;
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        boolean z = hvaVar != null;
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

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // q87
    public final boolean e() {
        return false;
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
        xm0 xm0Var = this.d;
        return xm0Var.a(xm0Var.e);
    }

    @Override // q87
    public final jm0 getButtonsGlassColorProvider() {
        return this.d;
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
        return this.d;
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
        return 0;
    }

    @Override // q87
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // q87
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override // q87
    public final View getMenuView() {
        return this.e;
    }

    @Override // q87
    public final hva getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // q87
    public final boolean h() {
        return false;
    }

    @Override // q87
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

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        rm0 c = this.b.e.c(hvaVar, null, false);
        c.q(this.d);
        zs8.s(c, bm.M(21.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    @Override // q87
    public final void setMenuGlassFrostedProgress(float f) {
        h55 h55Var = this.b.f;
        if (h55Var != null) {
            h55Var.j(f);
        }
    }
}
