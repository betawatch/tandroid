// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class hc implements cf7 {
    public final int a;
    public final View b;
    public final x3b c;
    public final bqd d;
    public final iq2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final gc w = new gc(this, 0);
    public ViewTreeObserver x;

    public hc(int i, View view, iq2 iq2Var, bqd bqdVar) {
        this.a = i;
        this.b = view;
        this.e = iq2Var;
        this.c = (x3b) iq2Var.b;
        this.d = bqdVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, bqdVar, view.getContext());
    }

    @Override // cf7
    public final boolean a() {
        return false;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = x3bVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        fd fdVar = (fd) this;
        int i = yc.h;
        if (fqd.q1(0.06f, fqd.u0(fqd.Fe, fdVar.d)) != 0 && (z = this.h) != z2) {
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
        gc gcVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(gcVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(gcVar);
        }
        if (this.h) {
            return;
        }
        bd bdVar = fdVar.H;
        if (bdVar.a.isFocused()) {
            an.x1(bdVar.a);
        }
        bdVar.a.clearFocus();
    }

    @Override // cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // cf7
    public final boolean d() {
        return true;
    }

    @Override // cf7
    public final boolean f() {
        return false;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        return ((dt1) this.e.f).l();
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return (dt1) this.e.f;
    }

    @Override // cf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return (wn0) this.e.e;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // cf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // cf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // cf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // cf7
    public final bqd getMenuResourcesProvider() {
        return this.d;
    }

    @Override // cf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // cf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // cf7
    public final View getMenuView() {
        return this.b;
    }

    @Override // cf7
    public final x3b getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // cf7
    public final boolean h() {
        return true;
    }

    @Override // cf7
    public final boolean i() {
        return false;
    }

    @Override // cf7
    public final /* synthetic */ float j(RectF rectF) {
        cz6.a(this, rectF);
        return 0.0f;
    }

    @Override // cf7
    public final boolean k() {
        return true;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        iq2 iq2Var = this.e;
        eo0 c = ((go0) iq2Var.c).c(x3bVar, null, false);
        c.q((wn0) iq2Var.e);
        g09.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = (bb5) this.e.d;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
    }
}
