// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class g55 implements y97 {
    public final oh0 a;
    public final im0 b;
    public final k0c c;
    public final int d;
    public FrameLayout e;
    public View f;
    public mxa h;
    public boolean n;

    public g55(oh0 oh0Var, im0 im0Var, k0c k0cVar, int i) {
        this.a = oh0Var;
        this.b = im0Var;
        this.c = k0cVar;
        this.d = i;
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(mxa mxaVar, t7 t7Var) {
        boolean z = mxaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // y97
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    public final boolean d(FrameLayout frameLayout, View view, mxa mxaVar, g16 g16Var) {
        FrameLayout frameLayout2;
        if (mxaVar == null || mxaVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(g16Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = mxaVar;
        g16Var.p = new gy0(mxaVar, (byte) 2);
        mxaVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) g16Var.H);
        return true;
    }

    @Override // y97
    public final boolean e() {
        return true;
    }

    @Override // y97
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // y97
    public final boolean g() {
        return true;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        return this.b.j();
    }

    @Override // y97
    public final im0 getButtonsGlassColorProvider() {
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
    public final im0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // y97
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final k0c getMenuResourcesProvider() {
        return this.c;
    }

    @Override // y97
    public final int getMenuRise() {
        return bm.M(8.0f);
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
    public final mxa getOpenMenuOverlay() {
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
        return false;
    }

    @Override // y97
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // y97
    public final qm0 k(mxa mxaVar) {
        qm0 c = this.a.e.c(mxaVar, null, false);
        c.q(this.b);
        vu8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean l() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        v55 v55Var = this.a.f;
        if (v55Var != null) {
            v55Var.l(f);
        }
    }
}
