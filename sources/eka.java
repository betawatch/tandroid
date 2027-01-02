// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class eka implements o37 {
    public final bka a;
    public final wh0 b;
    public final ave c;
    public final en0 d;
    public View e;
    public boolean f;
    public boolean n;
    public RectF r;
    public int s;
    public int w;
    public int h = 0;
    public final int[] x = new int[2];
    public final Rect y = new Rect();

    public eka(bka bkaVar, wh0 wh0Var, ave aveVar) {
        this.a = bkaVar;
        this.b = wh0Var;
        this.c = aveVar;
        this.d = n3h.m(aveVar);
    }

    @Override // o37
    public final boolean a() {
        return this instanceof fka;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        boolean z = bkaVar != null;
        if (this.f == z) {
            return;
        }
        this.f = z;
        e(this.e, z);
    }

    @Override // o37
    public boolean c(t7 t7Var, RectF rectF) {
        RectF rectF2 = this.r;
        if (rectF2 != null) {
            rectF.set(rectF2);
            return true;
        }
        rectF.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        return true;
    }

    @Override // o37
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

    @Override // o37
    public final boolean f() {
        return false;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        en0 en0Var = this.d;
        return en0Var.a(en0Var.e);
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return this.d;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // o37
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return this.d;
    }

    @Override // o37
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // o37
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return this.c;
    }

    @Override // o37
    public final int getMenuRise() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftX() {
        return this.s;
    }

    @Override // o37
    public int getMenuShiftY() {
        return this.w;
    }

    @Override // o37
    public View getMenuView() {
        return this.e;
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.f) {
            return this.a;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return false;
    }

    @Override // o37
    public /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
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

    @Override // o37
    public final boolean l(t7 t7Var) {
        return !(this instanceof fka);
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        zm0 c = this.b.e.c(bkaVar, null, false);
        c.q(this.d);
        qm8.s(c, pm.M(21.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return false;
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = this.b.f;
        if (l25Var != null) {
            l25Var.l(f);
        }
    }
}
