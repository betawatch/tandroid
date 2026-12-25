// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class h4b implements kf7 {
    public final e4b a;
    public final zi0 b;
    public final z6c c;
    public final mo0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public h4b(e4b e4bVar, zi0 zi0Var, z6c z6cVar) {
        this.a = e4bVar;
        this.b = zi0Var;
        this.c = z6cVar;
        this.d = che.m(z6cVar);
    }

    @Override // kf7
    public final boolean a() {
        return this instanceof i4b;
    }

    @Override // kf7
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z = e4bVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // kf7
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // kf7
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

    @Override // kf7
    public final boolean f() {
        return false;
    }

    @Override // kf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // kf7
    public final int getButtonsGlassBackgroundColor() {
        mo0 mo0Var = this.d;
        return mo0Var.a(mo0Var.e);
    }

    @Override // kf7
    public final zn0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // kf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // kf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // kf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // kf7
    public final zn0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // kf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // kf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // kf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // kf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // kf7
    public final z6c getMenuResourcesProvider() {
        return this.c;
    }

    @Override // kf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // kf7
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // kf7
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // kf7
    public View getMenuView() {
        return this.e;
    }

    @Override // kf7
    public final e4b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // kf7
    public final boolean h() {
        return true;
    }

    @Override // kf7
    public final boolean i() {
        return false;
    }

    @Override // kf7
    public /* synthetic */ float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override // kf7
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : cn.q.y / 2);
    }

    @Override // kf7
    public final boolean l(t7 t7Var) {
        return !(this instanceof i4b);
    }

    @Override // kf7
    public final ho0 m(e4b e4bVar) {
        ho0 c = this.b.e.c(e4bVar, null, false);
        c.q(this.d);
        k09.s(c, cn.M(21.0f), 6.0f);
        return c;
    }

    @Override // kf7
    public final boolean n() {
        return false;
    }

    @Override // kf7
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.b.f;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }
}
