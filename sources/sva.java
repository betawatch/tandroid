// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class sva implements y97 {
    public final pva a;
    public final di0 b;
    public final ule c;
    public final nn0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public sva(pva pvaVar, di0 di0Var, ule uleVar) {
        this.a = pvaVar;
        this.b = di0Var;
        this.c = uleVar;
        this.d = awg.m(uleVar);
    }

    @Override // y97
    public final boolean a() {
        return this instanceof tva;
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z = pvaVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // y97
    public boolean c(r7 r7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // y97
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

    @Override // y97
    public final boolean f() {
        return false;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = this.d;
        return nn0Var.a(nn0Var.e);
    }

    @Override // y97
    public final an0 getButtonsGlassColorProvider() {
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
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final an0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // y97
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y97
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y97
    public View getMenuLiftedView() {
        return null;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final ule getMenuResourcesProvider() {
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
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // y97
    public View getMenuView() {
        return this.e;
    }

    @Override // y97
    public final pva getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return true;
    }

    @Override // y97
    public final boolean i() {
        return false;
    }

    @Override // y97
    public /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override // y97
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : nm.q.y / 2);
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return !(this instanceof tva);
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        in0 c = this.b.e.c(pvaVar, null, false);
        c.q(this.d);
        nu8.s(c, nm.M(21.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = this.b.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }
}
