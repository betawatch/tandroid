// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c35 implements d77 {
    public final hh0 a;
    public final rm0 b;
    public final nvb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public jta h;
    public boolean n;
    public boolean r;

    public c35(hh0 hh0Var, rm0 rm0Var, nvb nvbVar, int i) {
        this.a = hh0Var;
        this.b = rm0Var;
        this.c = nvbVar;
        this.d = i;
    }

    @Override // d77
    public final boolean a() {
        return this.n;
    }

    @Override // d77
    public final void b(jta jtaVar, t7 t7Var) {
        boolean z = jtaVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // d77
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // d77
    public final boolean d() {
        return true;
    }

    @Override // d77
    public final boolean e(t7 t7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, jta jtaVar, sy5 sy5Var) {
        FrameLayout frameLayout2;
        if (jtaVar == null || jtaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(sy5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = jtaVar;
        sy5Var.p = new fy0(jtaVar, (byte) 1);
        jtaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) sy5Var.H);
        return true;
    }

    @Override // d77
    public final boolean g() {
        return true;
    }

    @Override // d77
    public final int getButtonsGlassBackgroundColor() {
        rm0 rm0Var = this.b;
        return rm0Var.a(rm0Var.e);
    }

    @Override // d77
    public final dm0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // d77
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // d77
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // d77
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // d77
    public final dm0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // d77
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // d77
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // d77
    public final nvb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // d77
    public final int getMenuRise() {
        return ul.M(8.0f);
    }

    @Override // d77
    public final View getMenuView() {
        return this.f;
    }

    @Override // d77
    public final jta getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // d77
    public final boolean h() {
        return true;
    }

    @Override // d77
    public final boolean i() {
        return false;
    }

    @Override // d77
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // d77
    public final lm0 k(jta jtaVar) {
        lm0 c = this.a.d.c(jtaVar, null, false);
        c.q(this.b);
        er8.r(c, ul.M(23.0f), 6.0f);
        return c;
    }

    @Override // d77
    public final boolean l() {
        return false;
    }

    @Override // d77
    public final void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = this.a.e;
        if (o35Var != null) {
            o35Var.j(f);
        }
    }
}
