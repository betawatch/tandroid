// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qm8 implements q87 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public ah2 K;
    public final Activity a;
    public final View b;
    public final xj1 c;
    public final hva d;
    public final tm0 e;
    public final h55 f;
    public final jm0 h;
    public final sr1 n;
    public final rxb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public qm8(Activity activity, View view, xj1 xj1Var, hva hvaVar, tm0 tm0Var, h55 h55Var, jm0 jm0Var, sr1 sr1Var, rxb rxbVar) {
        this.a = activity;
        this.b = view;
        this.c = xj1Var;
        this.d = hvaVar;
        this.e = tm0Var;
        this.f = h55Var;
        this.h = jm0Var;
        this.n = sr1Var;
        this.r = rxbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, rxbVar, activity);
    }

    @Override // q87
    public final boolean a() {
        return true;
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        boolean z = hvaVar != null;
        this.w = z;
        this.c.s(z);
    }

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.w(rectF);
        if (this.x) {
            rectF.bottom += bm.M(6.0f);
            return true;
        }
        rectF.top -= bm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(vxb.c0(vxb.p1(0.12f, vxb.u0(vxb.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(bm.M(220.0f));
        frameLayout.setOnClickListener(new pm8(this, runnable, (byte) 0));
        this.s.a(frameLayout, x2f.o(-1, i));
        this.G = bm.M(i) + this.G;
    }

    @Override // q87
    public final boolean e() {
        return true;
    }

    @Override // q87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // q87
    public final boolean g() {
        return true;
    }

    @Override // q87
    public final int getButtonsGlassBackgroundColor() {
        return this.n.K1();
    }

    @Override // q87
    public final jm0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // q87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // q87
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // q87
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override // q87
    public final jm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // q87
    public final View getMenuHostView() {
        return this.c.F();
    }

    @Override // q87
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override // q87
    public final rxb getMenuResourcesProvider() {
        return this.r;
    }

    @Override // q87
    public final int getMenuRise() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // q87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // q87
    public final View getMenuView() {
        return this.b;
    }

    @Override // q87
    public final hva getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override // q87
    public final boolean h() {
        return false;
    }

    @Override // q87
    public final boolean i() {
        return this.x;
    }

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        rm0 c = this.e.c(hvaVar, null, false);
        c.q(this.h);
        zs8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    public final void m() {
        hva hvaVar = this.d;
        if (hvaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        xj1 xj1Var = this.c;
        xj1Var.w(rectF);
        View F = xj1Var.F();
        int[] iArr = new int[2];
        F.getLocationInWindow(iArr);
        Rect rect = new Rect();
        F.getWindowVisibleDisplayFrame(rect);
        float M = bm.M(24.0f) + this.G;
        int i = this.H;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.F;
        int i3 = rect.bottom;
        if (i2 > 0) {
            i3 = Math.min(i3, i2);
        }
        float f = iArr[1];
        float f2 = i3 - (rectF.bottom + f);
        float f3 = (f + rectF.top) - rect.top;
        int i4 = 0;
        boolean z = f2 < M && f2 <= f3;
        this.x = z;
        if (z && f3 < M) {
            i4 = (int) Math.max(0.0f, Math.min(f2 - bm.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        hvaVar.setOnClosed(new om8(this, (byte) 1));
        hvaVar.f(this, null, this.s);
    }

    @Override // q87
    public final void setMenuGlassFrostedProgress(float f) {
        h55 h55Var = this.f;
        if (h55Var != null) {
            h55Var.j(f);
        }
        ah2 ah2Var = this.K;
        if (ah2Var != null) {
            ((zxc) ah2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        hva hvaVar = this.d;
        if (hvaVar.I || !this.w) {
            return;
        }
        this.y = false;
        hvaVar.post(new om8(this, (byte) 0));
    }
}
