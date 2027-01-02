// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class og8 implements o37 {
    public int H;
    public int J;
    public int K;
    public Runnable L;
    public Runnable M;
    public fe2 N;
    public final Activity a;
    public final View b;
    public final cj1 c;
    public final bka d;
    public final bn0 e;
    public final l25 f;
    public final rm0 h;
    public final tq1 n;
    public final ave r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int I = -1;

    public og8(Activity activity, View view, cj1 cj1Var, bka bkaVar, bn0 bn0Var, l25 l25Var, rm0 rm0Var, tq1 tq1Var, ave aveVar) {
        this.a = activity;
        this.b = view;
        this.c = cj1Var;
        this.d = bkaVar;
        this.e = bn0Var;
        this.f = l25Var;
        this.h = rm0Var;
        this.n = tq1Var;
        this.r = aveVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, aveVar, activity);
    }

    @Override // o37
    public final boolean a() {
        return true;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        boolean z = bkaVar != null;
        this.w = z;
        this.c.p(z);
    }

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        this.c.s(rectF);
        if (this.x) {
            rectF.bottom += pm.M(6.0f);
            return true;
        }
        rectF.top -= pm.M(6.0f);
        return true;
    }

    @Override // o37
    public final boolean d() {
        return false;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(eve.d0(eve.q1(0.12f, eve.u0(eve.y8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(pm.M(220.0f));
        frameLayout.setOnClickListener(new ng8(this, runnable, (byte) 0));
        this.s.a(frameLayout, f2i.o(-1, i));
        this.J = pm.M(i) + this.J;
    }

    @Override // o37
    public final boolean f() {
        return true;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        return this.n.m();
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // o37
    public final int getMenuExtraBelow() {
        return this.H;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // o37
    public final View getMenuHostView() {
        return this.c.w();
    }

    @Override // o37
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return this.K;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return this.r;
    }

    @Override // o37
    public final int getMenuRise() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public final View getMenuView() {
        return this.b;
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return false;
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
    public final boolean k() {
        return this.x;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        zm0 c = this.e.c(bkaVar, null, false);
        c.q(this.h);
        qm8.s(c, pm.M(22.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return false;
    }

    public final void o() {
        bka bkaVar = this.d;
        if (bkaVar.g(this)) {
            return;
        }
        RectF rectF = new RectF();
        cj1 cj1Var = this.c;
        cj1Var.s(rectF);
        View w = cj1Var.w();
        int[] iArr = new int[2];
        w.getLocationInWindow(iArr);
        Rect rect = new Rect();
        w.getWindowVisibleDisplayFrame(rect);
        float M = pm.M(24.0f) + this.J;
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
            i4 = (int) dja.y(M, f3, f2 - pm.M(8.0f), 0.0f);
        }
        this.H = i4;
        this.L = null;
        bkaVar.setOnClosed(new mg8(this, (byte) 1));
        bkaVar.h(this, null, this.s);
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f) {
        l25 l25Var = this.f;
        if (l25Var != null) {
            l25Var.l(f);
        }
        fe2 fe2Var = this.N;
        if (fe2Var != null) {
            ((wwf) fe2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        bka bkaVar = this.d;
        if (bkaVar.L || !this.w) {
            return;
        }
        this.y = false;
        bkaVar.post(new mg8(this, (byte) 0));
    }
}
