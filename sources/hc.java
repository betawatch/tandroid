// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class hc implements zf7 {
    public final int a;
    public final View b;
    public final e5b c;
    public final h8c d;
    public final rq2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final gc w = new gc(this, 0);
    public ViewTreeObserver x;

    public hc(int i, View view, rq2 rq2Var, h8c h8cVar) {
        this.a = i;
        this.b = view;
        this.e = rq2Var;
        this.c = (e5b) rq2Var.b;
        this.d = h8cVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, h8cVar, view.getContext());
    }

    @Override // zf7
    public final boolean a() {
        return false;
    }

    @Override // zf7
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = e5bVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        fd fdVar = (fd) this;
        int i = yc.h;
        if (l8c.q1(0.06f, l8c.u0(l8c.Fe, fdVar.d)) != 0 && (z = this.h) != z2) {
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
            cn.x1(bdVar.a);
        }
        bdVar.a.clearFocus();
    }

    @Override // zf7
    public final boolean c(t7 t7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // zf7
    public final boolean d() {
        return true;
    }

    @Override // zf7
    public final boolean f() {
        return false;
    }

    @Override // zf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // zf7
    public final int getButtonsGlassBackgroundColor() {
        return ((kt1) this.e.f).i();
    }

    @Override // zf7
    public final ao0 getButtonsGlassColorProvider() {
        return (kt1) this.e.f;
    }

    @Override // zf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // zf7
    public final ao0 getMenuGlassColorProvider() {
        return (ao0) this.e.e;
    }

    @Override // zf7
    public final View getMenuHostView() {
        return this.b;
    }

    @Override // zf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // zf7
    public final h8c getMenuResourcesProvider() {
        return this.d;
    }

    @Override // zf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // zf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // zf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // zf7
    public final View getMenuView() {
        return this.b;
    }

    @Override // zf7
    public final e5b getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // zf7
    public final boolean h() {
        return true;
    }

    @Override // zf7
    public final boolean i() {
        return false;
    }

    @Override // zf7
    public final boolean j() {
        return true;
    }

    @Override // zf7
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override // zf7
    public final io0 l(e5b e5bVar) {
        rq2 rq2Var = this.e;
        io0 c = ((ko0) rq2Var.c).c(e5bVar, null, false);
        c.q((ao0) rq2Var.e);
        j19.s(c, cn.M(22.0f), 6.0f);
        return c;
    }

    @Override // zf7
    public final boolean m() {
        return false;
    }

    @Override // zf7
    public final void setMenuGlassFrostedProgress(float f) {
        ib5 ib5Var = (ib5) this.e.d;
        if (ib5Var != null) {
            ib5Var.l(f);
        }
    }
}
