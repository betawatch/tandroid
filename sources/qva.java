// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qva implements w87 {
    public final nva a;
    public final oh0 b;
    public final cyb c;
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

    public qva(nva nvaVar, oh0 oh0Var, cyb cybVar) {
        this.a = nvaVar;
        this.b = oh0Var;
        this.c = cybVar;
        this.d = u4e.l(cybVar);
    }

    @Override // w87
    public final boolean a() {
        return false;
    }

    @Override // w87
    public final void b(nva nvaVar, t7 t7Var) {
        boolean z = nvaVar != null;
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

    @Override // w87
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // w87
    public final boolean e() {
        return false;
    }

    @Override // w87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // w87
    public final boolean g() {
        return true;
    }

    @Override // w87
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = this.d;
        return xm0Var.a(xm0Var.e);
    }

    @Override // w87
    public final jm0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // w87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // w87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // w87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // w87
    public final jm0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // w87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // w87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // w87
    public final cyb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // w87
    public final int getMenuRise() {
        return 0;
    }

    @Override // w87
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // w87
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override // w87
    public final View getMenuView() {
        return this.e;
    }

    @Override // w87
    public final nva getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // w87
    public final boolean h() {
        return false;
    }

    @Override // w87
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

    @Override // w87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // w87
    public final rm0 k(nva nvaVar) {
        rm0 c = this.b.e.c(nvaVar, null, false);
        c.q(this.d);
        ft8.s(c, bm.M(21.0f), 6.0f);
        return c;
    }

    @Override // w87
    public final boolean l() {
        return false;
    }

    @Override // w87
    public final void setMenuGlassFrostedProgress(float f) {
        m55 m55Var = this.b.f;
        if (m55Var != null) {
            m55Var.j(f);
        }
    }
}
