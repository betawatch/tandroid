// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m65 implements y97 {
    public final di0 a;
    public final an0 b;
    public final ule c;
    public final int d;
    public FrameLayout e;
    public View f;
    public pva h;
    public boolean n;

    public m65(di0 di0Var, an0 an0Var, ule uleVar, int i) {
        this.a = di0Var;
        this.b = an0Var;
        this.c = uleVar;
        this.d = i;
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z = pvaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // y97
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // y97
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, pva pvaVar, h16 h16Var) {
        FrameLayout frameLayout2;
        if (pvaVar == null || pvaVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(h16Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = pvaVar;
        h16Var.p = new sy0(pvaVar, (byte) 2);
        pvaVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) h16Var.H);
        return true;
    }

    @Override // y97
    public final boolean f() {
        return true;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        return this.b.l();
    }

    @Override // y97
    public final an0 getButtonsGlassColorProvider() {
        return this.b;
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
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final an0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // y97
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y97
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y97
    public final View getMenuLiftedView() {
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
        return nm.M(8.0f);
    }

    @Override // y97
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y97
    public final View getMenuView() {
        return this.f;
    }

    @Override // y97
    public final pva getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return true;
    }

    @Override // y97
    public final boolean i() {
        return true;
    }

    @Override // y97
    public final /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override // y97
    public final boolean k() {
        return false;
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        in0 c = this.a.e.c(pvaVar, null, false);
        c.q(this.b);
        nu8.s(c, nm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = this.a.f;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }
}
