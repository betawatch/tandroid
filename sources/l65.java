// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l65 implements s87 {
    public final di0 a;
    public final an0 b;
    public final wie c;
    public final int d;
    public FrameLayout e;
    public View f;
    public vta h;
    public boolean n;

    public l65(di0 di0Var, an0 an0Var, wie wieVar, int i) {
        this.a = di0Var;
        this.b = an0Var;
        this.c = wieVar;
        this.d = i;
    }

    @Override // s87
    public final boolean a() {
        return false;
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z = vtaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // s87
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // s87
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, vta vtaVar, g16 g16Var) {
        FrameLayout frameLayout2;
        if (vtaVar == null || vtaVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(g16Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = vtaVar;
        g16Var.p = new sy0(vtaVar, (byte) 2);
        vtaVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) g16Var.H);
        return true;
    }

    @Override // s87
    public final boolean f() {
        return true;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // s87
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override // s87
    public final an0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // s87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public final an0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // s87
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // s87
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // s87
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // s87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s87
    public final wie getMenuResourcesProvider() {
        return this.c;
    }

    @Override // s87
    public final int getMenuRise() {
        return nm.M(8.0f);
    }

    @Override // s87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // s87
    public final View getMenuView() {
        return this.f;
    }

    @Override // s87
    public final vta getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // s87
    public final boolean i() {
        return true;
    }

    @Override // s87
    public final /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public final boolean k() {
        return false;
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        in0 c = this.a.e.c(vtaVar, null, false);
        c.q(this.b);
        vs8.s(c, nm.M(23.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    @Override // s87
    public final void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = this.a.f;
        if (a75Var != null) {
            a75Var.k(f);
        }
    }
}
