// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s35 implements y57 {
    public final xh0 a;
    public final um0 b;
    public final wue c;
    public final int d;
    public FrameLayout e;
    public View f;
    public yoa h;
    public boolean n;

    public s35(xh0 xh0Var, um0 um0Var, wue wueVar, int i) {
        this.a = xh0Var;
        this.b = um0Var;
        this.c = wueVar;
        this.d = i;
    }

    @Override // y57
    public final boolean a() {
        return false;
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        boolean z = yoaVar != null;
        this.n = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // y57
    public final boolean c(t7 t7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // y57
    public final boolean d() {
        return false;
    }

    public final boolean e(FrameLayout frameLayout, View view, yoa yoaVar, wx5 wx5Var) {
        FrameLayout frameLayout2;
        if (yoaVar == null || yoaVar.L || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(wx5Var.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.n && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.h = yoaVar;
        wx5Var.p = new hy0(yoaVar, (byte) 2);
        yoaVar.h(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) wx5Var.H);
        return true;
    }

    @Override // y57
    public final boolean f() {
        return true;
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // y57
    public final int getButtonsGlassBackgroundColor() {
        return this.b.j();
    }

    @Override // y57
    public final um0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // y57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y57
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y57
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public final um0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // y57
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // y57
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y57
    public final wue getMenuResourcesProvider() {
        return this.c;
    }

    @Override // y57
    public final int getMenuRise() {
        return pm.M(8.0f);
    }

    @Override // y57
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y57
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y57
    public final View getMenuView() {
        return this.f;
    }

    @Override // y57
    public final yoa getOpenMenuOverlay() {
        if (this.n) {
            return this.h;
        }
        return null;
    }

    @Override // y57
    public final boolean h() {
        return true;
    }

    @Override // y57
    public final boolean i() {
        return true;
    }

    @Override // y57
    public final /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public final boolean k() {
        return false;
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        cn0 c = this.a.e.c(yoaVar, null, false);
        c.q(this.b);
        qp8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return false;
    }

    @Override // y57
    public final void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.a.f;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }
}
