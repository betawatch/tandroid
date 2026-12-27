// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uu8 implements qf7 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public yi2 N;
    public final Activity a;
    public final View b;
    public final kl1 c;
    public final w4b d;
    public final go0 e;
    public final cb5 f;
    public final wn0 h;
    public final et1 n;
    public final krd r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public uu8(Activity activity, View view, kl1 kl1Var, w4b w4bVar, go0 go0Var, cb5 cb5Var, wn0 wn0Var, et1 et1Var, krd krdVar) {
        this.a = activity;
        this.b = view;
        this.c = kl1Var;
        this.d = w4bVar;
        this.e = go0Var;
        this.f = cb5Var;
        this.h = wn0Var;
        this.n = et1Var;
        this.r = krdVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, krdVar, activity);
    }

    @Override // qf7
    public final boolean a() {
        return true;
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z = w4bVar != null;
        this.w = z;
        this.c.d0(z);
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.g0(rectF);
        if (this.x) {
            rectF.bottom += an.M(6.0f);
            return true;
        }
        rectF.top -= an.M(6.0f);
        return true;
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(ord.d0(ord.q1(0.12f, ord.u0(ord.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(an.M(220.0f));
        frameLayout.setOnClickListener(new tu8(this, runnable, (byte) 0));
        this.s.a(frameLayout, tzg.o(-1, i));
        this.J = an.M(i) + this.J;
    }

    @Override // qf7
    public final boolean f() {
        return true;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // qf7
    public final int getButtonsGlassBackgroundColor() {
        return this.n.l();
    }

    @Override // qf7
    public final wn0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // qf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // qf7
    public final int getMenuExtraBelow() {
        return this.H;
    }

    @Override // qf7
    public final wn0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // qf7
    public final View getMenuHostView() {
        return this.c.B0();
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
        return this.K;
    }

    @Override // qf7
    public final krd getMenuResourcesProvider() {
        return this.r;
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
        if (this.w) {
            return this.d;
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
        return this.x;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        eo0 c = this.e.c(w4bVar, null, false);
        c.q(this.h);
        g19.s(c, an.M(22.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    public final void o() {
        w4b w4bVar = this.d;
        if (w4bVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        kl1 kl1Var = this.c;
        kl1Var.g0(rectF);
        View B0 = kl1Var.B0();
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
            i4 = (int) ayb.z(M, f3, f2 - an.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        w4bVar.setOnClosed(new su8(this, (byte) 1));
        w4bVar.h(this, null, this.s);
    }

    @Override // qf7
    public final void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.f;
        if (cb5Var != null) {
            cb5Var.l(f);
        }
        yi2 yi2Var = this.N;
        if (yi2Var != null) {
            ((oue) yi2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        w4b w4bVar = this.d;
        if (w4bVar.L || !this.w) {
            return;
        }
        this.y = false;
        w4bVar.post(new su8(this, (byte) 0));
    }
}
