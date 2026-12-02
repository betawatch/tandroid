// default package

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n25 implements m67 {
    public final ch0 a;
    public final lm0 b;
    public final stb c;
    public final int d;
    public FrameLayout e;
    public View f;
    public kra h;
    public boolean n;
    public boolean r;

    public n25(ch0 ch0Var, lm0 lm0Var, stb stbVar, int i) {
        this.a = ch0Var;
        this.b = lm0Var;
        this.c = stbVar;
        this.d = i;
    }

    @Override // m67
    public final boolean a() {
        return this.n;
    }

    @Override // m67
    public final void b(kra kraVar, r7 r7Var) {
        boolean z = kraVar != null;
        this.r = z;
        this.e.setVisibility(z ? 4 : 0);
    }

    @Override // m67
    public final boolean c(r7 r7Var, RectF rectF) {
        int i = this.d;
        rectF.set(i, i, this.e.getWidth() - i, this.e.getHeight() - i);
        return true;
    }

    @Override // m67
    public final boolean d() {
        return true;
    }

    @Override // m67
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(FrameLayout frameLayout, View view, boolean z, kra kraVar, cy5 cy5Var) {
        FrameLayout frameLayout2;
        if (kraVar == null || kraVar.I || !frameLayout.isAttachedToWindow() || frameLayout.getWidth() <= 0 || !(cy5Var.F instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout)) {
            return false;
        }
        if (this.r && (frameLayout2 = this.e) != null && frameLayout2 != frameLayout) {
            frameLayout2.setVisibility(0);
        }
        this.e = frameLayout;
        this.f = view;
        this.n = z;
        this.h = kraVar;
        cy5Var.p = new zx0(kraVar, (byte) 1);
        kraVar.f(this, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) cy5Var.F);
        return true;
    }

    @Override // m67
    public final boolean g() {
        return true;
    }

    @Override // m67
    public final int getButtonsGlassBackgroundColor() {
        lm0 lm0Var = this.b;
        return lm0Var.a(lm0Var.e);
    }

    @Override // m67
    public final yl0 getButtonsGlassColorProvider() {
        return this.b;
    }

    @Override // m67
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // m67
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // m67
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // m67
    public final yl0 getMenuGlassColorProvider() {
        return this.b;
    }

    @Override // m67
    public final View getMenuHostView() {
        return this.e;
    }

    @Override // m67
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // m67
    public final stb getMenuResourcesProvider() {
        return this.c;
    }

    @Override // m67
    public final int getMenuRise() {
        return ol.M(8.0f);
    }

    @Override // m67
    public final View getMenuView() {
        return this.f;
    }

    @Override // m67
    public final kra getOpenMenuOverlay() {
        if (this.r) {
            return this.h;
        }
        return null;
    }

    @Override // m67
    public final boolean h() {
        return true;
    }

    @Override // m67
    public final boolean i() {
        return false;
    }

    @Override // m67
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // m67
    public final gm0 k(kra kraVar) {
        gm0 c = this.a.d.c(kraVar, null, false);
        c.q(this.b);
        op8.r(c, ol.M(23.0f), 6.0f);
        return c;
    }

    @Override // m67
    public final boolean l() {
        return false;
    }

    @Override // m67
    public final void setMenuGlassFrostedProgress(float f) {
        z25 z25Var = this.a.e;
        if (z25Var != null) {
            z25Var.k(f);
        }
    }
}
