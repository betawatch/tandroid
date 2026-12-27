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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n52 extends h42 implements a38 {
    public final fz0 M;
    public boolean N;
    public long O;
    public long P;
    public long Q;
    public int R;
    public long S;
    public int T;
    public String U;
    public boolean V;
    public final h52 W;
    public final ez0 a0;
    public final u4b b0;
    public final c8 c0;
    public final c8 d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public final e52 k0;
    public boolean l0;
    public int m0;
    public final Paint n0;
    public boolean o0;
    public int p0;

    public n52(t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        this.k0 = new e52(this, (byte) 2);
        this.n0 = new Paint();
        this.p0 = -1;
        u4b a = this.d.k2.E().a(0, R.drawable.ic_ab_other);
        this.b0 = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, qo6.M0(2131752855, null));
        c8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, qo6.M0(2131752840, null));
        this.c0 = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, qo6.M0(2131752854, null));
        c8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, qo6.M0(2131754383, null));
        this.d0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, qo6.M0(2131752837, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, qo6.M0(2131752853, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, qo6.M0(2131752858, null));
        fz0 fz0Var = new fz0(this, context, krdVar, ord.u0(ord.b5, this.c), (byte) 1);
        this.M = fz0Var;
        ez0 ez0Var = new ez0((byte) 1, context, this);
        this.a0 = ez0Var;
        ez0Var.addView(fz0Var, tzg.c(-1.0f, -1));
        ez0Var.setScrollListener(new e52(this, (byte) 3));
        ez0Var.setScrollEndListener(new e52(this, (byte) 4));
        ez0Var.setDelegate(new f52(this));
        ez0Var.setIsKeyboardVisible(new f52(this));
        addView(ez0Var, tzg.c(-1.0f, -1));
        h52 h52Var = new h52(context, krdVar);
        this.W = h52Var;
        addView(h52Var, tzg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        fz0Var.setWebViewProgressListener(new ey(this, (byte) 5));
        e38.e().b(this, e38.w4);
    }

    private int getCaptureColor() {
        return this.g0 ? this.h0 : ord.u0(ord.b5, this.c);
    }

    @Override // h42
    public final void A(boolean z) {
        if (this.j0) {
            return;
        }
        this.b0.setVisibility(z ? 0 : 8);
    }

    @Override // h42
    public final void B() {
        this.d.u(false, false);
    }

    @Override // h42
    public final void C() {
        if (this.j0) {
            return;
        }
        this.f0 = false;
        fz0 fz0Var = this.M;
        if (fz0Var.a0) {
            fz0Var.f();
            this.V = true;
        }
    }

    @Override // h42
    public final void H(boolean z) {
        if (z) {
            ez0 ez0Var = this.a0;
            float topActionBarOffsetY = ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY());
            if (ez0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                ez0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // h42
    public final void I(int i) {
        fz0 fz0Var = this.M;
        if (i == -1) {
            if (fz0Var.A()) {
                return;
            }
            c0();
            return;
        }
        t42 t42Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.O);
            t42Var.n1.presentFragment(new rx1(bundle));
            t42Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (fz0Var.getWebView() != null) {
                fz0Var.getWebView().animate().cancel();
                fz0Var.getWebView().animate().alpha(0.0f).start();
            }
            h52 h52Var = this.W;
            h52Var.setLoadProgress(0.0f);
            h52Var.setAlpha(1.0f);
            h52Var.setVisibility(0);
            fz0Var.setBotUser(kq7.w1(this.T).b2(Long.valueOf(this.O)));
            fz0Var.p(this.T, this.O);
            e38.f(fz0Var.Q).d(new sw0(fz0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(this.T).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.O) {
                    t42Var.E0(tL_attachMenuBot2, kq7.w1(this.T).b2(Long.valueOf(this.O)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            fz0Var.getClass();
            fz0Var.T = System.currentTimeMillis();
            fz0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            q57.e0(this.T).A0(this.O, q57.i2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            g31.u(getContext(), qo6.M0(2131752836, null));
        } else if (i == R.id.menu_report_bot) {
            zs9.A0(this.T, getContext(), new x51(j41.a(getContext()), this.c), this.O);
        }
    }

    @Override // h42
    public final void L(int i, int i2) {
        t42 t42Var = this.d;
        float N0 = t42Var.N0();
        ez0 ez0Var = this.a0;
        ez0Var.e = N0;
        int i3 = t42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        t42Var.M = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (ez0Var.getOffsetY() != f) {
            this.N = true;
            ez0Var.setOffsetY(f);
            this.N = false;
        }
    }

    @Override // h42
    public final void T(h42 h42Var) {
        CharSequence r = zfe.r(kq7.w1(this.T).b2(Long.valueOf(this.O)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(an.M(20.0f));
            r = p24.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.a0.setSwipeOffsetY(0.0f);
        fz0 fz0Var = this.M;
        if (fz0Var.getWebView() != null) {
            fz0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.n1;
        if (eVar != null) {
            fz0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(fz0Var.V ? 0 : R.drawable.ic_close_white);
    }

    @Override // h42
    public final void U() {
        if (this.M.R) {
            d0();
        }
        this.a0.setSwipeOffsetAnimationDisallowed(false);
        an.h3(new e52(this, (byte) 0));
    }

    @Override // h42
    public final void V() {
        ez0 ez0Var = this.a0;
        ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
    }

    @Override // h42
    public final boolean X() {
        return false;
    }

    @Override // h42
    public final void b0(hs hsVar) {
        int captureColor = getCaptureColor();
        hsVar.a(captureColor >>> 16);
        hsVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.i0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User b2 = kq7.w1(this.T).b2(Long.valueOf(this.O));
        String m = b2 != null ? b03.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        df dfVar = alertDialog$Builder.a;
        dfVar.V = m;
        dfVar.X = qo6.M0(2131752860, null);
        alertDialog$Builder.j(qo6.M0(2131752859, null), new f52(this));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        dfVar.show();
        qsd.X((TextView) dfVar.d(-1), ord.k7, this.c);
        return false;
    }

    public final void d0() {
        if (this.j0) {
            return;
        }
        t42 t42Var = this.d;
        boolean z = t42Var.Q;
        e eVar = t42Var.n1;
        if (z) {
            return;
        }
        if (t42Var.K1 == this || t42Var.L1 == this) {
            byte b = 1;
            if (!(eVar instanceof rx1) || ((rx1) eVar).q1.J() <= an.M(20.0f)) {
                setFocusable(true);
                t42Var.u(true, true);
            } else {
                an.x1(eVar.getFragmentView());
                an.i3(new e52(this, b), 250L);
            }
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.B1;
        fz0 fz0Var = this.M;
        if (i != i3) {
            if (i == e38.w4) {
                fz0Var.n.b(ord.u0(ord.b5, this.c), e38.i2);
                return;
            }
            return;
        }
        if (this.Q == ((Long) objArr[0]).longValue()) {
            fz0Var.f();
            this.V = true;
            this.d.dismiss();
        }
    }

    @Override // h42
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        ez0 ez0Var = this.a0;
        if (ez0Var.getVisibility() != 0 || ez0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.n0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (ez0Var.getAlpha() * Color.alpha(captureColor)));
            float x = ez0Var.getX();
            float y = ez0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + ez0Var.getWidth(), y + ez0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.W, false);
    }

    @Override // h42
    public int getButtonsHideOffset() {
        return an.M(12.0f) + ((int) this.a0.getTopActionBarOffsetY());
    }

    @Override // h42
    public int getCurrentItemTop() {
        ez0 ez0Var = this.a0;
        return (int) (ez0Var.getOffsetY() + ez0Var.getSwipeOffsetY());
    }

    @Override // h42
    public int getCustomActionBarBackground() {
        return this.m0;
    }

    public int getCustomActionBarColorKey() {
        return this.p0;
    }

    @Override // h42
    public int getCustomBackground() {
        return this.h0;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // h42
    public int getImeMode() {
        return 2;
    }

    @Override // h42
    public int getListTopPadding() {
        return (int) this.a0.getOffsetY();
    }

    public String getStartCommand() {
        return this.U;
    }

    public hy0 getWebViewContainer() {
        return this.M;
    }

    @Override // h42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.a0);
        arrayList.add(this.W);
    }

    @Override // h42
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

    @Override // h42
    public final boolean s() {
        if (this.M.A()) {
            return true;
        }
        c0();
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

    public void setDelegate(kx0 kx0Var) {
        this.M.setDelegate(kx0Var);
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

    @Override // h42
    public final void w() {
        e38.f(this.T).n(this, e38.B1);
        e38.e().n(this, e38.w4);
        t4b E = this.d.k2.E();
        u4b u4bVar = this.b0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u4bVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(u4bVar);
        this.M.f();
        this.j0 = true;
        an.r(this.k0);
    }

    @Override // h42
    public final boolean z() {
        c0();
        return false;
    }
}
