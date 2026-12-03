// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m25 implements l67 {
    public final ch0 a;
    public final lm0 b;
    public final rtb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public jra h;
    public boolean n;
    public boolean r;

    public m25(ch0 ch0Var, lm0 lm0Var, rtb rtbVar, int i) {
        this.a = ch0Var;
        this.b = lm0Var;
        this.c = rtbVar;
        this.d = i;
    }

    @Override // l67
    public final boolean a() {
        return this.n;
    }

    @Override // l67
    public final void b(jra jraVar, r7 r7Var) {
        boolean z = jraVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // l67
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // l67
    public final boolean d() {
        return true;
    }

    @Override // l67
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, jra jraVar, by5 by5Var) {
        FrameLayout frameLayout2;
        if (jraVar == null || jraVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(by5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = jraVar;
        by5Var.p = new zx0(jraVar, (byte) 1);
        jraVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) by5Var.F);
        return true;
    }

    @Override // l67
    public final boolean g() {
        return true;
    }

    @Override // l67
    public final int getButtonsGlassBackgroundColor() {
        lm0 lm0Var = this.b;
        return lm0Var.a(lm0Var.e);
    }

    @Override // l67
    public final yl0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // l67
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // l67
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // l67
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // l67
    public final yl0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // l67
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // l67
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // l67
    public final rtb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // l67
    public final int getMenuRise() {
        return ol.M(8.0f);
    }

    @Override // l67
    public final View getMenuView() {
        return this.f;
    }

    @Override // l67
    public final jra getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // l67
    public final boolean h() {
        return true;
    }

    @Override // l67
    public final boolean i() {
        return false;
    }

    @Override // l67
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // l67
    public final gm0 k(jra jraVar) {
        gm0 c = this.a.d.c(jraVar, null, false);
        c.q(this.b);
        np8.r(c, ol.M(23.0f), 6.0f);
        return c;
    }

    @Override // l67
    public final boolean l() {
        return false;
    }

    @Override // l67
    public final void setMenuGlassFrostedProgress(float f) {
        y25 y25Var = this.a.e;
        if (y25Var != null) {
            y25Var.k(f);
        }
    }
}
