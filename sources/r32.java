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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r32 extends k22 implements zr7 {
    public final mx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final l32 T;
    public final lx0 U;
    public final hra V;
    public final a8 W;
    public final a8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final h32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public r32(w22 w22Var, rtb rtbVar, Context context) {
        super(w22Var, rtbVar, context);
        this.h0 = new h32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        hra a = this.d.h2.E().a(0, R.drawable.ic_ab_other);
        this.V = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, of6.M0(2131752885, null));
        a8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, of6.M0(2131752870, null));
        this.W = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, of6.M0(2131752884, null));
        a8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, of6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, of6.M0(2131752867, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, of6.M0(2131752883, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, of6.M0(2131752888, null));
        mx0 mx0Var = new mx0(this, context, rtbVar, wtb.v0(wtb.h5, this.c), (byte) 1);
        this.J = mx0Var;
        lx0 lx0Var = new lx0((byte) 1, context, this);
        this.U = lx0Var;
        lx0Var.addView(mx0Var, sye.c(-1.0f, -1));
        lx0Var.setScrollListener(new h32(this, (byte) 3));
        lx0Var.setScrollEndListener(new h32(this, (byte) 4));
        lx0Var.setDelegate(new i32(this));
        lx0Var.setIsKeyboardVisible(new i32(this));
        addView(lx0Var, sye.c(-1.0f, -1));
        l32 l32Var = new l32(context, rtbVar);
        this.T = l32Var;
        addView(l32Var, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        mx0Var.setWebViewProgressListener(new sw(this, (byte) 5));
        ds7.e().b(this, ds7.q4);
    }

    private int getCaptureColor() {
        return this.d0 ? this.e0 : wtb.v0(wtb.h5, this.c);
    }

    @Override // k22
    public final void A() {
        this.d.u(false, false);
    }

    @Override // k22
    public final void B() {
        if (this.g0) {
            return;
        }
        this.c0 = false;
        mx0 mx0Var = this.J;
        if (mx0Var.U) {
            mx0Var.f();
            this.S = true;
        }
    }

    @Override // k22
    public final void I(boolean z) {
        if (z) {
            lx0 lx0Var = this.U;
            float topActionBarOffsetY = lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY());
            if (lx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                lx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // k22
    public final void J(int i) {
        mx0 mx0Var = this.J;
        if (i == -1) {
            if (mx0Var.A()) {
                return;
            }
            c0();
            return;
        }
        w22 w22Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            w22Var.k1.presentFragment(new bw1(bundle));
            w22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (mx0Var.getWebView() != null) {
                mx0Var.getWebView().animate().cancel();
                mx0Var.getWebView().animate().alpha(0.0f).start();
            }
            l32 l32Var = this.T;
            l32Var.setLoadProgress(0.0f);
            l32Var.setAlpha(1.0f);
            l32Var.setVisibility(0);
            mx0Var.setBotUser(yg7.s1(this.Q).X1(Long.valueOf(this.L)));
            mx0Var.p(this.Q, this.L);
            ds7.f(mx0Var.N).d(new zu0(mx0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = gw6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    w22Var.E0(tL_attachMenuBot2, yg7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            mx0Var.getClass();
            mx0Var.Q = System.currentTimeMillis();
            mx0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            gw6.d0(this.Q).z0(this.L, gw6.f2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            k11.u(getContext(), of6.M0(2131752866, null));
        } else if (i == R.id.menu_report_bot) {
            xg9.z0(this.Q, getContext(), new b41(m21.a(getContext()), this.c), this.L);
        }
    }

    @Override // k22
    public final void N(int i, int i2) {
        w22 w22Var = this.d;
        float N0 = w22Var.N0();
        lx0 lx0Var = this.U;
        lx0Var.e = N0;
        int i3 = w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        w22Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (lx0Var.getOffsetY() != f) {
            this.K = true;
            lx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override // k22
    public final void T(k22 k22Var) {
        CharSequence r = lhc.r(yg7.s1(this.Q).X1(Long.valueOf(this.L)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ol.M(20.0f));
            r = sx3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        mx0 mx0Var = this.J;
        if (mx0Var.getWebView() != null) {
            mx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            mx0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(mx0Var.S ? 0 : R.drawable.ic_close_white);
    }

    @Override // k22
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        ol.d3(new h32(this, (byte) 0));
    }

    @Override // k22
    public final void V() {
        lx0 lx0Var = this.U;
        lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
    }

    @Override // k22
    public final boolean X() {
        return false;
    }

    @Override // k22
    public final void b0(uq uqVar) {
        int captureColor = getCaptureColor();
        uqVar.a(captureColor >>> 16);
        uqVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.f0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User X1 = yg7.s1(this.Q).X1(Long.valueOf(this.L));
        String m = X1 != null ? ix2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = m;
        pdVar.U = of6.M0(2131752890, null);
        alertDialog$Builder.j(of6.M0(2131752889, null), new i32(this));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        pdVar.show();
        uub.X((TextView) pdVar.c(-1), wtb.q7, this.c);
        return false;
    }

    public final void d0() {
        if (this.g0) {
            return;
        }
        w22 w22Var = this.d;
        boolean z = w22Var.N;
        e eVar = w22Var.k1;
        if (z) {
            return;
        }
        if (w22Var.H1 == this || w22Var.I1 == this) {
            byte b = 1;
            if (!(eVar instanceof bw1) || ((bw1) eVar).m1.R() <= ol.M(20.0f)) {
                setFocusable(true);
                w22Var.u(true, true);
            } else {
                ol.u1(eVar.getFragmentView());
                ol.e3(new h32(this, b), 250L);
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.z1;
        mx0 mx0Var = this.J;
        if (i != i3) {
            if (i == ds7.q4) {
                mx0Var.n.b(wtb.v0(wtb.h5, this.c), ds7.i2);
                return;
            }
            return;
        }
        if (this.N == ((Long) objArr[0]).longValue()) {
            mx0Var.f();
            this.S = true;
            this.d.dismiss();
        }
    }

    @Override // k22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        lx0 lx0Var = this.U;
        if (lx0Var.getVisibility() != 0 || lx0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (lx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = lx0Var.getX();
            float y = lx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + lx0Var.getWidth(), y + lx0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override // k22
    public int getButtonsHideOffset() {
        return ol.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override // k22
    public int getCurrentItemTop() {
        lx0 lx0Var = this.U;
        return (int) (lx0Var.getOffsetY() + lx0Var.getSwipeOffsetY());
    }

    @Override // k22
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override // k22
    public int getCustomBackground() {
        return this.e0;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getImeMode() {
        return 2;
    }

    @Override // k22
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public ow0 getWebViewContainer() {
        return this.J;
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override // k22
    public final int q() {
        return 1;
    }

    @Override // k22
    public final boolean r() {
        if (this.J.A()) {
            return true;
        }
        c0();
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setAllowSwipes(boolean z) {
        this.U.setAllowSwipes(z);
    }

    public void setCustomActionBarBackground(int i) {
        this.i0 = true;
        this.j0 = i;
    }

    public void setCustomActionBarColorKey(int i) {
        this.m0 = i;
    }

    public void setCustomActionBarColorsOverride(boolean z) {
        this.l0 = z;
    }

    public void setCustomBackground(int i) {
        this.e0 = i;
        this.d0 = true;
    }

    public void setDelegate(sv0 sv0Var) {
        this.J.setDelegate(sv0Var);
    }

    public void setMeasureOffsetY(int i) {
        this.b0 = i;
        this.U.requestLayout();
    }

    public void setNeedCloseConfirmation(boolean z) {
        this.f0 = z;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    @Override // k22
    public final void v() {
        ds7.f(this.Q).n(this, ds7.z1);
        ds7.e().n(this, ds7.q4);
        gra E = this.d.h2.E();
        hra hraVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = hraVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        E.removeView(hraVar);
        this.J.f();
        this.g0 = true;
        ol.r(this.h0);
    }

    @Override // k22
    public final boolean y() {
        c0();
        return false;
    }

    @Override // k22
    public final void z(boolean z) {
        if (this.g0) {
            return;
        }
        this.V.setVisibility(z ? 0 : 8);
    }
}
