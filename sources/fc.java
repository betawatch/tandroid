// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class fc implements s87 {
    public final int a;
    public final View b;
    public final vta c;
    public final wie d;
    public final un2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final ec w = new ec(this, 0);
    public ViewTreeObserver x;

    public fc(int i, View view, un2 un2Var, wie wieVar) {
        this.a = i;
        this.b = view;
        this.e = un2Var;
        this.c = (vta) un2Var.b;
        this.d = wieVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, wieVar, view.getContext());
    }

    @Override // s87
    public final boolean a() {
        return false;
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = vtaVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        bd bdVar = (bd) this;
        int i = uc.h;
        if (aje.q1(0.06f, aje.u0(aje.Fe, bdVar.d)) != 0 && (z = this.h) != z2) {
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
        ec ecVar = this.w;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeOnPreDrawListener(ecVar);
            }
            this.x = null;
        }
        if (this.h) {
            int[] iArr = this.r;
            view.getLocationInWindow(iArr);
            this.s = iArr[1];
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.x = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(ecVar);
        }
        if (this.h) {
            return;
        }
        xc xcVar = bdVar.H;
        if (xcVar.a.isFocused()) {
            nm.x1(xcVar.a);
        }
        xcVar.a.clearFocus();
    }

    @Override // s87
    public final boolean c(r7 r7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // s87
    public final boolean d() {
        return true;
    }

    @Override // s87
    public final boolean f() {
        return false;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // s87
    public final int getButtonsGlassBackgroundColor() {
        return ((sr1) this.e.f).l();
    }

    @Override // s87
    public final an0 getButtonsGlassColorProvider() {
        return (sr1) this.e.f;
    }

    @Override // s87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.e.e;
    }

    @Override // s87
    public final View getMenuHostView() {
        return this.b;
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
        return this.d;
    }

    @Override // s87
    public final int getMenuRise() {
        return 0;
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
        return this.b;
    }

    @Override // s87
    public final vta getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
        }
        return null;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // s87
    public final boolean i() {
        return false;
    }

    @Override // s87
    public final /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public final boolean k() {
        return true;
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        un2 un2Var = this.e;
        in0 c = ((kn0) un2Var.c).c(vtaVar, null, false);
        c.q((an0) un2Var.e);
        vs8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    @Override // s87
    public final void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = (a75) this.e.d;
        if (a75Var != null) {
            a75Var.k(f);
        }
    }
}
