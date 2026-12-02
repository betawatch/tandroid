// default package

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oi8 implements s57 {
    public int E;
    public int G;
    public int H;
    public Runnable I;
    public Runnable J;
    public wf2 K;
    public final Activity a;
    public final View b;
    public final zi1 c;
    public final uqa d;
    public final wl0 e;
    public final e25 f;
    public final ml0 h;
    public final yq1 n;
    public final atb r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public boolean w;
    public boolean y;
    public boolean x = true;
    public int F = -1;

    public oi8(Activity activity, View view, zi1 zi1Var, uqa uqaVar, wl0 wl0Var, e25 e25Var, ml0 ml0Var, yq1 yq1Var, atb atbVar) {
        this.a = activity;
        this.b = view;
        this.c = zi1Var;
        this.d = uqaVar;
        this.e = wl0Var;
        this.f = e25Var;
        this.h = ml0Var;
        this.n = yq1Var;
        this.r = atbVar;
        this.s = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert2, 1, atbVar, activity);
    }

    @Override // s57
    public final boolean a() {
        return true;
    }

    @Override // s57
    public final void b(uqa uqaVar, r7 r7Var) {
        boolean z = uqaVar != null;
        this.w = z;
        this.c.E(z);
    }

    @Override // s57
    public final boolean c(r7 r7Var, RectF rectF) {
        this.c.G(rectF);
        if (this.x) {
            rectF.bottom += gl.M(6.0f);
            return true;
        }
        rectF.top -= gl.M(6.0f);
        return true;
    }

    @Override // s57
    public final boolean d() {
        return true;
    }

    @Override // s57
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final void f(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(etb.f0(etb.p1(0.12f, etb.v0(etb.E8, this.r)), 2, -1));
        frameLayout.setMinimumWidth(gl.M(220.0f));
        frameLayout.setOnClickListener(new ni8(this, runnable, (byte) 0));
        this.s.a(frameLayout, vxe.o(-1, i));
        this.G = gl.M(i) + this.G;
    }

    @Override // s57
    public final boolean g() {
        return true;
    }

    @Override // s57
    public final int getButtonsGlassBackgroundColor() {
        return this.n.K1();
    }

    @Override // s57
    public final ml0 getButtonsGlassColorProvider() {
        return this.n;
    }

    @Override // s57
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s57
    public final int getMenuDimAlpha() {
        return 51;
    }

    @Override // s57
    public final int getMenuExtraBelow() {
        return this.E;
    }

    @Override // s57
    public final ml0 getMenuGlassColorProvider() {
        return this.h;
    }

    @Override // s57
    public final View getMenuHostView() {
        return this.c.J();
    }

    @Override // s57
    public final int getMenuMaxHeight() {
        return this.H;
    }

    @Override // s57
    public final atb getMenuResourcesProvider() {
        return this.r;
    }

    @Override // s57
    public final int getMenuRise() {
        return 0;
    }

    @Override // s57
    public final View getMenuView() {
        return this.b;
    }

    @Override // s57
    public final uqa getOpenMenuOverlay() {
        if (this.w) {
            return this.d;
        }
        return null;
    }

    @Override // s57
    public final boolean h() {
        return false;
    }

    @Override // s57
    public final boolean i() {
        return this.x;
    }

    @Override // s57
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // s57
    public final ul0 k(uqa uqaVar) {
        ul0 c = this.e.c(uqaVar, null, false);
        c.q(this.h);
        zo8.r(c, gl.M(22.0f), 6.0f);
        return c;
    }

    @Override // s57
    public final boolean l() {
        return false;
    }

    public final void m() {
        uqa uqaVar = this.d;
        if (uqaVar.e(this)) {
            return;
        }
        RectF rectF = new RectF();
        zi1 zi1Var = this.c;
        zi1Var.G(rectF);
        View J = zi1Var.J();
        int[] iArr = new int[2];
        J.getLocationInWindow(iArr);
        Rect rect = new Rect();
        J.getWindowVisibleDisplayFrame(rect);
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
        uqaVar.setOnClosed(new mi8(this, (byte) 1));
        uqaVar.f(this, null, this.s);
    }

    @Override // s57
    public final void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.k(f);
        }
        wf2 wf2Var = this.K;
        if (wf2Var != null) {
            ((etc) wf2Var.b).setEditMenuProgress(f);
        }
        if (f > 0.9f) {
            this.y = true;
        }
        if (!this.y || f >= 0.06f) {
            return;
        }
        uqa uqaVar = this.d;
        if (uqaVar.I || !this.w) {
            return;
        }
        this.y = false;
        uqaVar.post(new mi8(this, (byte) 0));
    }
}
