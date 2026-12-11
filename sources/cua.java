// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cua implements v77 {
    public final zta a;
    public final oh0 b;
    public final ewb c;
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

    public cua(zta ztaVar, oh0 oh0Var, ewb ewbVar) {
        this.a = ztaVar;
        this.b = oh0Var;
        this.c = ewbVar;
        this.d = o2e.l(ewbVar);
    }

    @Override // v77
    public final boolean a() {
        return false;
    }

    @Override // v77
    public final void b(zta ztaVar, t7 t7Var) {
        boolean z = ztaVar != null;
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

    @Override // v77
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // v77
    public final boolean e() {
        return false;
    }

    @Override // v77
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // v77
    public final boolean g() {
        return true;
    }

    @Override // v77
    public final int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = this.d;
        return xm0Var.a(xm0Var.e);
    }

    @Override // v77
    public final jm0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // v77
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // v77
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // v77
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // v77
    public final jm0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // v77
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // v77
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // v77
    public final ewb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // v77
    public final int getMenuRise() {
        return 0;
    }

    @Override // v77
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // v77
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override // v77
    public final View getMenuView() {
        return this.e;
    }

    @Override // v77
    public final zta getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // v77
    public final boolean h() {
        return false;
    }

    @Override // v77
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : am.q.y / 2);
    }

    @Override // v77
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // v77
    public final rm0 k(zta ztaVar) {
        rm0 c = this.b.e.c(ztaVar, null, false);
        c.q(this.d);
        zr8.r(c, am.M(21.0f), 6.0f);
        return c;
    }

    @Override // v77
    public final boolean l() {
        return false;
    }

    @Override // v77
    public final void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.b.f;
        if (t45Var != null) {
            t45Var.j(f);
        }
    }
}
