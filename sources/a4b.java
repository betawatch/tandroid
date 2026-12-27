// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class a4b implements cf7 {
    public final x3b a;
    public final wi0 b;
    public final bqd c;
    public final jo0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public a4b(x3b x3bVar, wi0 wi0Var, bqd bqdVar) {
        this.a = x3bVar;
        this.b = wi0Var;
        this.c = bqdVar;
        this.d = d0g.m(bqdVar);
    }

    @Override // cf7
    public final boolean a() {
        return this instanceof b4b;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        boolean z = x3bVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // cf7
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // cf7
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

    @Override // cf7
    public final boolean f() {
        return false;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = this.d;
        return jo0Var.a(jo0Var.e);
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.d;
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
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // cf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public View getMenuLiftedView() {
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
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // cf7
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // cf7
    public View getMenuView() {
        return this.e;
    }

    @Override // cf7
    public final x3b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // cf7
    public final boolean h() {
        return true;
    }

    @Override // cf7
    public final boolean i() {
        return false;
    }

    @Override // cf7
    public /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    @Override // cf7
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : an.q.y / 2);
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return !(this instanceof b4b);
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        eo0 c = this.b.e.c(x3bVar, null, false);
        c.q(this.d);
        g09.s(c, an.M(21.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = this.b.f;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
    }
}
