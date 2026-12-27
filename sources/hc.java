// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class hc implements qf7 {
    public final int a;
    public final View b;
    public final w4b c;
    public final krd d;
    public final jq2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final gc w = new gc(this, 0);
    public ViewTreeObserver x;

    public hc(int i, View view, jq2 jq2Var, krd krdVar) {
        this.a = i;
        this.b = view;
        this.e = jq2Var;
        this.c = (w4b) jq2Var.b;
        this.d = krdVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, krdVar, view.getContext());
    }

    @Override // qf7
    public final boolean a() {
        return false;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = w4bVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        fd fdVar = (fd) this;
        int i = yc.h;
        if (ord.q1(0.06f, ord.u0(ord.Fe, fdVar.d)) != 0 && (z = this.h) != z2) {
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

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // qf7
    public final boolean d() {
        return true;
    }

    @Override // qf7
    public final boolean f() {
        return false;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        return ((et1) this.e.f).l();
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return (et1) this.e.f;
    }

    @Override // qf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return (wn0) this.e.e;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // qf7
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return this.d;
    }

    @Override // qf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public final View getMenuView() {
        return this.b;
    }

    @Override // qf7
    public final w4b getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // qf7
    public final boolean i() {
        return false;
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
    public final boolean k() {
        return true;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        jq2 jq2Var = this.e;
        eo0 c = ((go0) jq2Var.c).c(w4bVar, null, false);
        c.q((wn0) jq2Var.e);
        g19.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = (cb5) this.e.d;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
    }
}
