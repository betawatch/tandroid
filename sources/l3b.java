// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l3b implements me7 {
    public final i3b a;
    public final zh0 b;
    public final f6c c;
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

    public l3b(i3b i3bVar, zh0 zh0Var, f6c f6cVar) {
        this.a = i3bVar;
        this.b = zh0Var;
        this.c = f6cVar;
        this.d = pfe.l(f6cVar);
    }

    @Override // me7
    public final boolean a() {
        return false;
    }

    @Override // me7
    public final void b(i3b i3bVar, t7 t7Var) {
        boolean z = i3bVar != null;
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

    @Override // me7
    public final boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // me7
    public final boolean e() {
        return false;
    }

    @Override // me7
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // me7
    public final boolean g() {
        return true;
    }

    @Override // me7
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = this.d;
        return nn0Var.a(nn0Var.e);
    }

    @Override // me7
    public final zm0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // me7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // me7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // me7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // me7
    public final zm0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // me7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // me7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // me7
    public final f6c getMenuResourcesProvider() {
        return this.c;
    }

    @Override // me7
    public final int getMenuRise() {
        return 0;
    }

    @Override // me7
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // me7
    public final int getMenuShiftY() {
        return this.w;
    }

    @Override // me7
    public final View getMenuView() {
        return this.e;
    }

    @Override // me7
    public final i3b getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // me7
    public final boolean h() {
        return false;
    }

    @Override // me7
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
        return (this.e.getHeight() / 2) + iArr[1] > (rect.height() > 0 ? rect.centerY() : cm.q.y / 2);
    }

    @Override // me7
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // me7
    public final hn0 k(i3b i3bVar) {
        hn0 c = this.b.e.c(i3bVar, null, false);
        c.q(this.d);
        wz8.s(c, cm.M(21.0f), 6.0f);
        return c;
    }

    @Override // me7
    public final boolean l() {
        return false;
    }

    @Override // me7
    public final void setMenuGlassFrostedProgress(float f) {
        z95 z95Var = this.b.f;
        if (z95Var != null) {
            z95Var.j(f);
        }
    }
}
