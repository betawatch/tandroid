// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class fc implements y97 {
    public final int a;
    public final View b;
    public final pva c;
    public final ule d;
    public final vn2 e;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout f;
    public boolean h;
    public Drawable n;
    public final int[] r = new int[2];
    public int s = TLObject.FLAG_31;
    public final ec w = new ec(this, 0);
    public ViewTreeObserver x;

    public fc(int i, View view, vn2 vn2Var, ule uleVar) {
        this.a = i;
        this.b = view;
        this.e = vn2Var;
        this.c = (pva) vn2Var.b;
        this.d = uleVar;
        this.f = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 4, uleVar, view.getContext());
    }

    @Override // y97
    public final boolean a() {
        return false;
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        boolean z2 = this.h;
        boolean z3 = pvaVar != null;
        this.h = z3;
        float f = z3 ? 0.0f : 1.0f;
        View view = this.b;
        view.setAlpha(f);
        bd bdVar = (bd) this;
        int i = uc.h;
        if (yle.q1(0.06f, yle.u0(yle.Fe, bdVar.d)) != 0 && (z = this.h) != z2) {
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

    @Override // y97
    public final boolean c(r7 r7Var, RectF rectF) {
        View view = this.b;
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        return true;
    }

    @Override // y97
    public final boolean d() {
        return true;
    }

    @Override // y97
    public final boolean f() {
        return false;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        return ((ur1) this.e.f).l();
    }

    @Override // y97
    public final an0 getButtonsGlassColorProvider() {
        return (ur1) this.e.f;
    }

    @Override // y97
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final an0 getMenuGlassColorProvider() {
        return (an0) this.e.e;
    }

    @Override // y97
    public final View getMenuHostView() {
        return this.b;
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
        return this.d;
    }

    @Override // y97
    public final int getMenuRise() {
        return 0;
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
        return this.b;
    }

    @Override // y97
    public final pva getOpenMenuOverlay() {
        if (this.h) {
            return this.c;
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
    public final /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override // y97
    public final boolean k() {
        return true;
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        vn2 vn2Var = this.e;
        in0 c = ((kn0) vn2Var.c).c(pvaVar, null, false);
        c.q((an0) vn2Var.e);
        nu8.s(c, nm.M(22.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f) {
        b75 b75Var = (b75) this.e.d;
        if (b75Var != null) {
            b75Var.k(f);
        }
    }
}
