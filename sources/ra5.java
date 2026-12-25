// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ra5 implements kf7 {
    public final zi0 a;
    public final zn0 b;
    public final z6c c;
    public final int d;
    public FrameLayout e;
    public View f;
    public e4b h;
    public boolean n;

    public ra5(zi0 zi0Var, zn0 zn0Var, z6c z6cVar, int i) {
        this.a = zi0Var;
        this.b = zn0Var;
        this.c = z6cVar;
        this.d = i;
    }

    @Override // kf7
    public final boolean a() {
        return false;
    }

    @Override // kf7
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z = e4bVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // kf7
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // kf7
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, e4b e4bVar, d76 d76Var) {
        FrameLayout frameLayout2;
        if (e4bVar == null || e4bVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(d76Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = e4bVar;
        d76Var.p = new wz0(e4bVar, (byte) 2);
        e4bVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) d76Var.H);
        return true;
    }

    @Override // kf7
    public final boolean f() {
        return true;
    }

    @Override // kf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // kf7
    public final int getButtonsGlassBackgroundColor() {
        return this.b.i();
    }

    @Override // kf7
    public final zn0 getButtonsGlassColorProvider() {
        return this.b;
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
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // kf7
    public final zn0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // kf7
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // kf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // kf7
    public final View getMenuLiftedView() {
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
        return cn.M(8.0f);
    }

    @Override // kf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // kf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // kf7
    public final View getMenuView() {
        return this.f;
    }

    @Override // kf7
    public final e4b getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // kf7
    public final boolean h() {
        return true;
    }

    @Override // kf7
    public final boolean i() {
        return true;
    }

    @Override // kf7
    public final /* synthetic */ float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override // kf7
    public final boolean k() {
        return false;
    }

    @Override // kf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // kf7
    public final ho0 m(e4b e4bVar) {
        ho0 c = this.a.e.c(e4bVar, null, false);
        c.q(this.b);
        k09.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override // kf7
    public final boolean n() {
        return false;
    }

    @Override // kf7
    public final void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.a.f;
        if (gb5Var != null) {
            gb5Var.l(f);
        }
    }
}
