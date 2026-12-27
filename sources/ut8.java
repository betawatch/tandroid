// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ut8 implements cf7 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public xi2 N;
    public final Activity a;
    public final View b;
    public final jl1 c;
    public final x3b d;
    public final go0 e;
    public final bb5 f;
    public final wn0 h;
    public final dt1 n;
    public final bqd r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public ut8(Activity activity, View view, jl1 jl1Var, x3b x3bVar, go0 go0Var, bb5 bb5Var, wn0 wn0Var, dt1 dt1Var, bqd bqdVar) {
        this.a = activity;
        this.b = view;
        this.c = jl1Var;
        this.d = x3bVar;
        this.e = go0Var;
        this.f = bb5Var;
        this.h = wn0Var;
        this.n = dt1Var;
        this.r = bqdVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, bqdVar, activity);
    }

    @Override // cf7
    public final boolean a() {
        return true;
    }

    @Override // cf7
    public final void b(x3b x3bVar, t7 t7Var) {
        boolean z = x3bVar != null;
        this.w = z;
        this.c.d0(z);
    }

    @Override // cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.h0(rectF);
        if (this.x) {
            rectF.bottom += an.M(6.0f);
            return true;
        }
        rectF.top -= an.M(6.0f);
        return true;
    }

    @Override // cf7
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(fqd.d0(fqd.q1(0.12f, fqd.u0(fqd.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(an.M(220.0f));
        frameLayout.setOnClickListener(new tt8(this, runnable, (byte) 0));
        this.s.a(frameLayout, hyg.o(-1, i));
        this.J = an.M(i) + this.J;
    }

    @Override // cf7
    public final boolean f() {
        return true;
    }

    @Override // cf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // cf7
    public final int getButtonsGlassBackgroundColor() {
        return this.n.l();
    }

    @Override // cf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // cf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // cf7
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // cf7
    public final int getMenuExtraBelow() {
        return this.H;
    }

    @Override // cf7
    public final wn0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // cf7
    public final View getMenuHostView() {
        return this.c.B0();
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
        return this.K;
    }

    @Override // cf7
    public final bqd getMenuResourcesProvider() {
        return this.r;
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
        if (this.w) {
            return this.d;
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
        return this.x;
    }

    @Override // cf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // cf7
    public final eo0 m(x3b x3bVar) {
        eo0 c = this.e.c(x3bVar, null, false);
        c.q(this.h);
        g09.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // cf7
    public final boolean n() {
        return false;
    }

    public final void o() {
        x3b x3bVar = this.d;
        if (x3bVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        jl1 jl1Var = this.c;
        jl1Var.h0(rectF);
        View B0 = jl1Var.B0();
        int[] iArr = new int[2];
        B0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        B0.getWindowVisibleDisplayFrame(rect);
        float M = an.M(24.0f) + this.J;
        int i = this.K;
        if (i > 0) {
            M = Math.min(M, i);
        }
        int i2 = this.I;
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
            i4 = (int) uwb.z(M, f3, f2 - an.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        x3bVar.setOnClosed(new st8(this, (byte) 1));
        x3bVar.h(this, null, this.s);
    }

    @Override // cf7
    public final void setMenuGlassFrostedProgress(float f) {
        bb5 bb5Var = this.f;
        if (bb5Var != null) {
            bb5Var.l(f);
        }
        xi2 xi2Var = this.N;
        if (xi2Var != null) {
            ((ate) xi2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        x3b x3bVar = this.d;
        if (x3bVar.L || !this.w) {
            return;
        }
        this.y = false;
        x3bVar.post(new st8(this, (byte) 0));
    }
}
