// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class um8 implements u87 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public ah2 K;
    public final Activity a;
    public final View b;
    public final xj1 c;
    public final lva d;
    public final tm0 e;
    public final k55 f;
    public final jm0 h;
    public final sr1 n;
    public final ayb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public um8(Activity activity, View view, xj1 xj1Var, lva lvaVar, tm0 tm0Var, k55 k55Var, jm0 jm0Var, sr1 sr1Var, ayb aybVar) {
        this.a = activity;
        this.b = view;
        this.c = xj1Var;
        this.d = lvaVar;
        this.e = tm0Var;
        this.f = k55Var;
        this.h = jm0Var;
        this.n = sr1Var;
        this.r = aybVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, aybVar, activity);
    }

    @Override // u87
    public final boolean a() {
        return true;
    }

    @Override // u87
    public final void b(lva lvaVar, t7 t7Var) {
        boolean z = lvaVar != null;
        this.w = z;
        this.c.s(z);
    }

    @Override // u87
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.v(rectF);
        if (this.x) {
            rectF.bottom += bm.M(6.0f);
            return true;
        }
        rectF.top -= bm.M(6.0f);
        return true;
    }

    public final void d(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(eyb.c0(eyb.p1(0.12f, eyb.u0(eyb.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(bm.M(220.0f));
        frameLayout.setOnClickListener(new tm8(this, runnable, (byte) 0));
        this.s.a(frameLayout, j3f.o(-1, i));
        this.G = bm.M(i) + this.G;
    }

    @Override // u87
    public final boolean e() {
        return true;
    }

    @Override // u87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // u87
    public final boolean g() {
        return true;
    }

    @Override // u87
    public final int getButtonsGlassBackgroundColor() {
        return this.n.K1();
    }

    @Override // u87
    public final jm0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // u87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // u87
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // u87
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override // u87
    public final jm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // u87
    public final View getMenuHostView() {
        return this.c.E();
    }

    @Override // u87
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override // u87
    public final ayb getMenuResourcesProvider() {
        return this.r;
    }

    @Override // u87
    public final int getMenuRise() {
        return 0;
    }

    @Override // u87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // u87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // u87
    public final View getMenuView() {
        return this.b;
    }

    @Override // u87
    public final lva getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override // u87
    public final boolean h() {
        return false;
    }

    @Override // u87
    public final boolean i() {
        return this.x;
    }

    @Override // u87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // u87
    public final rm0 k(lva lvaVar) {
        rm0 c = this.e.c(lvaVar, null, false);
        c.q(this.h);
        dt8.s(c, bm.M(22.0f), 6.0f);
        return c;
    }

    @Override // u87
    public final boolean l() {
        return false;
    }

    public final void m() {
        lva lvaVar = this.d;
        if (lvaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        xj1 xj1Var = this.c;
        xj1Var.v(rectF);
        View E = xj1Var.E();
        int[] iArr = new int[2];
        E.getLocationInWindow(iArr);
        Rect rect = new Rect();
        E.getWindowVisibleDisplayFrame(rect);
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
        lvaVar.setOnClosed(new sm8(this, (byte) 1));
        lvaVar.f(this, null, this.s);
    }

    @Override // u87
    public final void setMenuGlassFrostedProgress(float f) {
        k55 k55Var = this.f;
        if (k55Var != null) {
            k55Var.j(f);
        }
        ah2 ah2Var = this.K;
        if (ah2Var != null) {
            ((kyc) ah2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        lva lvaVar = this.d;
        if (lvaVar.I || !this.w) {
            return;
        }
        this.y = false;
        lvaVar.post(new sm8(this, (byte) 0));
    }
}
