// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bg8 implements s37 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public cf2 K;
    public final Activity a;
    public final View b;
    public final ni1 c;
    public final foa d;
    public final ll0 e;
    public final m05 f;
    public final bl0 h;
    public final mq1 n;
    public final kqb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public bg8(Activity activity, View view, ni1 ni1Var, foa foaVar, ll0 ll0Var, m05 m05Var, bl0 bl0Var, mq1 mq1Var, kqb kqbVar) {
        this.a = activity;
        this.b = view;
        this.c = ni1Var;
        this.d = foaVar;
        this.e = ll0Var;
        this.f = m05Var;
        this.h = bl0Var;
        this.n = mq1Var;
        this.r = kqbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, kqbVar, activity);
    }

    @Override // s37
    public final boolean a() {
        return true;
    }

    @Override // s37
    public final void b(foa foaVar, r7 r7Var) {
        boolean z = foaVar != null;
        this.w = z;
        this.c.f0(z);
    }

    @Override // s37
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.m0(rectF);
        if (this.x) {
            rectF.bottom += gl.M(6.0f);
            return true;
        }
        rectF.top -= gl.M(6.0f);
        return true;
    }

    @Override // s37
    public final boolean d() {
        return true;
    }

    public final void e(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(pqb.f0(pqb.p1(0.12f, pqb.v0(pqb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(gl.M(220.0f));
        frameLayout.setOnClickListener(new ag8(this, runnable, (byte) 0));
        this.s.a(frameLayout, que.o(-1, i));
        this.G = gl.M(i) + this.G;
    }

    @Override // s37
    public final boolean f() {
        return true;
    }

    @Override // s37
    public final boolean g() {
        return false;
    }

    @Override // s37
    public final int getButtonsGlassBackgroundColor() {
        return this.n.Q1();
    }

    @Override // s37
    public final bl0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // s37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s37
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // s37
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override // s37
    public final bl0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // s37
    public final View getMenuHostView() {
        return this.c.x0();
    }

    @Override // s37
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override // s37
    public final kqb getMenuResourcesProvider() {
        return this.r;
    }

    @Override // s37
    public final int getMenuRise() {
        return 0;
    }

    @Override // s37
    public final View getMenuView() {
        return this.b;
    }

    @Override // s37
    public final foa getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override // s37
    public final boolean h() {
        return this.x;
    }

    @Override // s37
    public final jl0 i(foa foaVar) {
        jl0 c = this.e.c(foaVar, null, false);
        c.q(this.h);
        km8.r(c, gl.M(22.0f), 6.0f);
        return c;
    }

    public final void j() {
        foa foaVar = this.d;
        if (foaVar.d(this)) {
            return;
        }
        RectF rectF = new RectF();
        ni1 ni1Var = this.c;
        ni1Var.m0(rectF);
        View x0 = ni1Var.x0();
        int[] iArr = new int[2];
        x0.getLocationInWindow(iArr);
        Rect rect = new Rect();
        x0.getWindowVisibleDisplayFrame(rect);
        float M = gl.M(24.0f) + this.G;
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
            i4 = (int) Math.max(0.0f, Math.min(f2 - gl.M(8.0f), M - f3));
        }
        this.E = i4;
        this.I = null;
        foaVar.setOnClosed(new zf8(this, (byte) 1));
        foaVar.e(this, null, this.s);
    }

    @Override // s37
    public final void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = this.f;
        if (m05Var != null) {
            m05Var.k(f);
        }
        cf2 cf2Var = this.K;
        if (cf2Var != null) {
            ((pqc) cf2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        foa foaVar = this.d;
        if (foaVar.I || !this.w) {
            return;
        }
        this.y = false;
        foaVar.post(new zf8(this, (byte) 0));
    }
}
