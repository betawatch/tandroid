// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class bpa implements y57 {
    public final yoa a;
    public final xh0 b;
    public final wue c;
    public final hn0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public bpa(yoa yoaVar, xh0 xh0Var, wue wueVar) {
        this.a = yoaVar;
        this.b = xh0Var;
        this.c = wueVar;
        this.d = u3h.m(wueVar);
    }

    @Override // y57
    public final boolean a() {
        return this instanceof cpa;
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z = yoaVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // y57
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // y57
    public final boolean d() {
        return false;
    }

    public void e(View view, boolean z) {
        if (z) {
            this.h = view.getVisibility();
            view.setVisibility(4);
        } else if (view.getVisibility() == 4) {
            view.setVisibility(this.h);
        }
    }

    @Override // y57
    public final boolean f() {
        return false;
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // y57
    public final int getButtonsGlassBackgroundColor() {
        hn0 hn0Var = this.d;
        return hn0Var.a(hn0Var.e);
    }

    @Override // y57
    public final um0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // y57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y57
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y57
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public final um0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // y57
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y57
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y57
    public final wue getMenuResourcesProvider() {
        return this.c;
    }

    @Override // y57
    public final int getMenuRise() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // y57
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // y57
    public View getMenuView() {
        return this.e;
    }

    @Override // y57
    public final yoa getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // y57
    public final boolean h() {
        return true;
    }

    @Override // y57
    public final boolean i() {
        return false;
    }

    @Override // y57
    public /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public boolean k() {
        View view = this.e;
        if (view == null || this.n) {
            return false;
        }
        int[] iArr = this.x;
        view.getLocationOnScreen(iArr);
        View view2 = this.e;
        Rect rect = this.y;
        view2.getWindowVisibleDisplayFrame(rect);
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : pm.q.y / 2);
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return !(this instanceof cpa);
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        cn0 c = this.b.e.c(yoaVar, null, false);
        c.q(this.d);
        qp8.s(c, pm.M(21.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return false;
    }

    @Override // y57
    public final void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.b.f;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }
}
