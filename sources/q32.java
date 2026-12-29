// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q32 extends k22 implements ax7 {
    public final fy0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final k32 W;
    public final ey0 a0;
    public final nva b0;
    public final a8 c0;
    public final a8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final h32 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public q32(w22 w22Var, ule uleVar, Context context) {
        super(w22Var, uleVar, context);
        this.k0 = new h32(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        nva a = this.d.k2.E().a(0, R.drawable.ic_ab_other);
        this.b0 = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, fj6.M0(2131752855, null));
        a8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, fj6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, fj6.M0(2131752854, null));
        a8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, fj6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, fj6.M0(2131752837, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, fj6.M0(2131752853, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, fj6.M0(2131752858, null));
        fy0 fy0Var = new fy0(this, context, uleVar, yle.u0(yle.b5, this.c), (byte) 1);
        this.M = fy0Var;
        ey0 ey0Var = new ey0((byte) 1, context, this);
        this.a0 = ey0Var;
        ey0Var.addView(fy0Var, euh.c(-1.0f, -1));
        ey0Var.setScrollListener(new h32(this, (byte) 3));
        ey0Var.setScrollEndListener(new h32(this, (byte) 4));
        ey0Var.setDelegate(new i32(this));
        ey0Var.setIsKeyboardVisible(new i32(this));
        addView(ey0Var, euh.c(-1.0f, -1));
        k32 k32Var = new k32(context, uleVar);
        this.W = k32Var;
        addView(k32Var, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        fy0Var.setWebViewProgressListener(new px(this, (byte) 5));
        ex7.e().b(this, ex7.w4);
    }

    private int getCaptureColor() {
        return this.g0 ? this.h0 : yle.u0(yle.b5, this.c);
    }

    @Override // k22
    public final void A(boolean z) {
        if (this.j0) {
            return;
        }
        this.b0.setVisibility(z ? 0 : 8);
    }

    @Override // k22
    public final void B() {
        this.d.u(false, false);
    }

    @Override // k22
    public final void C() {
        if (this.j0) {
            return;
        }
        this.f0 = false;
        fy0 fy0Var = this.M;
        if (fy0Var.a0) {
            fy0Var.f();
            this.V = true;
        }
    }

    @Override // k22
    public final void I(boolean z) {
        if (z) {
            ey0 ey0Var = this.a0;
            float topActionBarOffsetY = ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY());
            if (ey0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                ey0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // k22
    public final void J(int i) {
        fy0 fy0Var = this.M;
        if (i == -1) {
            if (fy0Var.A()) {
                return;
            }
            d0();
            return;
        }
        w22 w22Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            w22Var.n1.presentFragment(new yv1(bundle));
            w22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (fy0Var.getWebView() != null) {
                fy0Var.getWebView().animate().cancel();
                fy0Var.getWebView().animate().alpha(0.0f).start();
            }
            k32 k32Var = this.W;
            k32Var.setLoadProgress(0.0f);
            k32Var.setAlpha(1.0f);
            k32Var.setVisibility(0);
            fy0Var.setBotUser(mk7.w1(this.T).b2(Long.valueOf(this.O)));
            fy0Var.p(this.T, this.O);
            ex7.f(fy0Var.Q).d(new sv0(fy0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<wrb> arrayList = zz6.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                wrb wrbVar = arrayList.get(i2);
                i2++;
                wrb wrbVar2 = wrbVar;
                if (wrbVar2.bot_id == this.O) {
                    w22Var.E0(wrbVar2, mk7.w1(this.T).b2(Long.valueOf(this.O)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            fy0Var.getClass();
            fy0Var.T = System.currentTimeMillis();
            fy0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            zz6.e0(this.T).A0(this.O, zz6.i2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            f21.u(getContext(), fj6.M0(2131752836, null));
        } else if (i == R.id.menu_report_bot) {
            ml9.A0(this.T, getContext(), new v41(i31.a(getContext()), this.c), this.O);
        }
    }

    @Override // k22
    public final void M(int i, int i2) {
        w22 w22Var = this.d;
        float N0 = w22Var.N0();
        ey0 ey0Var = this.a0;
        ey0Var.e = N0;
        int i3 = w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        w22Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (ey0Var.getOffsetY() != f) {
            this.N = true;
            ey0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        CharSequence r = faf.r(mk7.w1(this.T).b2(Long.valueOf(this.O)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(20.0f));
            r = oz3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        fy0 fy0Var = this.M;
        if (fy0Var.getWebView() != null) {
            fy0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            fy0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(fy0Var.V ? 0 : R.drawable.ic_close_white);
    }

    @Override // k22
    public final void U() {
        if (this.M.R) {
            e0();
        }
        this.a0.setSwipeOffsetAnimationDisallowed(false);
        nm.h3(new h32(this, (byte) 0));
    }

    @Override // k22
    public final void W() {
        ey0 ey0Var = this.a0;
        ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
    }

    @Override // k22
    public final boolean Y() {
        return false;
    }

    @Override // k22
    public final void c0(ur urVar) {
        int captureColor = getCaptureColor();
        urVar.a(captureColor >>> 16);
        urVar.a(captureColor & 65535);
    }

    public final boolean d0() {
        if (!this.i0) {
            this.d.dismiss();
            return true;
        }
        k2d b2 = mk7.w1(this.T).b2(Long.valueOf(this.O));
        String m = b2 != null ? jx2.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = m;
        zeVar.X = fj6.M0(2131752860, null);
        alertDialog$Builder.j(fj6.M0(2131752859, null), new i32(this));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        zeVar.show();
        ane.X((TextView) zeVar.d(-1), yle.k7, this.c);
        return false;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.B1;
        fy0 fy0Var = this.M;
        if (i != i3) {
            if (i == ex7.w4) {
                fy0Var.n.b(yle.u0(yle.b5, this.c), ex7.i2);
                return;
            }
            return;
        }
        if (this.Q == ((Long) objArr[0]).longValue()) {
            fy0Var.f();
            this.V = true;
            this.d.dismiss();
        }
    }

    public final void e0() {
        if (this.j0) {
            return;
        }
        w22 w22Var = this.d;
        boolean z = w22Var.Q;
        e eVar = w22Var.n1;
        if (z) {
            return;
        }
        if (w22Var.K1 == this || w22Var.L1 == this) {
            byte b = 1;
            if (!(eVar instanceof yv1) || ((yv1) eVar).q1.J() <= nm.M(20.0f)) {
                setFocusable(true);
                w22Var.u(true, true);
            } else {
                nm.x1(eVar.getFragmentView());
                nm.i3(new h32(this, b), 250L);
            }
        }
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        ey0 ey0Var = this.a0;
        if (ey0Var.getVisibility() != 0 || ey0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (ey0Var.getAlpha() * Color.alpha(captureColor)));
            float x = ey0Var.getX();
            float y = ey0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + ey0Var.getWidth(), y + ey0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return nm.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override // k22
    public int getCurrentItemTop() {
        ey0 ey0Var = this.a0;
        return (int) (ey0Var.getOffsetY() + ey0Var.getSwipeOffsetY());
    }

    @Override // k22
    public int getCustomActionBarBackground() {
        return this.m0;
    }

    public int getCustomActionBarColorKey() {
        return this.p0;
    }

    @Override // k22
    public int getCustomBackground() {
        return this.h0;
    }

    @Override // k22
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getImeMode() {
        return 2;
    }

    @Override // k22
    public int getListTopPadding() {
        return (int) this.a0.getOffsetY();
    }

    public String getStartCommand() {
        return this.U;
    }

    public hx0 getWebViewContainer() {
        return this.M;
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        arrayList.add(this.W);
    }

    @Override // k22
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.N) {
            return;
        }
        super.requestLayout();
    }

    @Override // k22
    public final boolean s() {
        if (this.M.A()) {
            return true;
        }
        d0();
        return true;
    }

    public void setAllowSwipes(boolean z) {
        this.a0.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.l0 = true;
        this.m0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.p0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.o0 = z;
    }

    public void setCustomBackground(int i) {
        this.h0 = i;
        this.g0 = true;
    }

    public void setDelegate(lw0 lw0Var) {
        this.M.setDelegate(lw0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.e0 = i;
        this.a0.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.i0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // k22
    public final void w() {
        ex7.f(this.T).n(this, ex7.B1);
        ex7.e().n(this, ex7.w4);
        mva E = this.d.k2.E();
        nva nvaVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nvaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(nvaVar);
        this.M.f();
        this.j0 = true;
        nm.r(this.k0);
    }

    @Override // k22
    public final boolean z() {
        d0();
        return false;
    }
}
