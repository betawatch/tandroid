// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ec implements m47 {
    public final int a;
    public final View b;
    public final ooa c;
    public final wqb d;
    public final hn2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final dc w = new dc(this, 0);
    public ViewTreeObserver x;

    public ec(int i, View view, hn2 hn2Var, wqb wqbVar) {
        this.a = i;
        this.b = view;
        this.e = hn2Var;
        this.c = (ooa) hn2Var.b;
        this.d = wqbVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, wqbVar, view.getContext());
    }

    @Override // m47
    public final boolean a() {
        return false;
    }

    @Override // m47
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = ooaVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        bd bdVar = (bd) this;
        int i = uc.h;
        if (brb.p1(0.06f, brb.v0(brb.Le, bdVar.d)) != 0 && (z = this.h) != z2) {
            if (z) {
                this.n = view.getBackground();
                view.setBackground(null);
            } else {
                Drawable drawable = this.n;
                if (drawable != null) {
                    view.setBackground(drawable);
                    this.n = null;
                }
            }
        }
        ViewTreeObserver viewTreeObserver = this.x;
        dc dcVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(dcVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(dcVar);
        }
        if (this.h) {
            return;
        }
        xc xcVar = bdVar.E;
        if (xcVar.a.isFocused()) {
            hm.t1(xcVar.a);
        }
        xcVar.a.clearFocus();
    }

    @Override // m47
    public final boolean c(r7 r7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // m47
    public final boolean d() {
        return true;
    }

    @Override // m47
    public final boolean e() {
        return false;
    }

    @Override // m47
    public final boolean g() {
        return true;
    }

    @Override // m47
    public final int getButtonsGlassBackgroundColor() {
        return ((kr1) this.e.f).Q1();
    }

    @Override // m47
    public final bm0 getButtonsGlassColorProvider() {
        return (kr1) this.e.f;
    }

    @Override // m47
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // m47
    public final bm0 getMenuGlassColorProvider() {
        return (bm0) this.e.e;
    }

    @Override // m47
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // m47
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // m47
    public final wqb getMenuResourcesProvider() {
        return this.d;
    }

    @Override // m47
    public final int getMenuRise() {
        return 0;
    }

    @Override // m47
    public final View getMenuView() {
        return this.b;
    }

    @Override // m47
    public final ooa getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // m47
    public final boolean h() {
        return false;
    }

    @Override // m47
    public final boolean i() {
        return true;
    }

    @Override // m47
    public final jm0 j(ooa ooaVar) {
        hn2 hn2Var = this.e;
        jm0 c = ((lm0) hn2Var.c).c(ooaVar, null, false);
        c.q((bm0) hn2Var.e);
        um8.r(c, hm.L(22.0f), 6.0f);
        return c;
    }

    @Override // m47
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = (i15) this.e.d;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }
}
