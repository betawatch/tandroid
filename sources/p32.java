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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class p32 extends i22 implements tw7 {
    public final tx0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final j32 T;
    public final sx0 U;
    public final kxa V;
    public final c8 W;
    public final c8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final f32 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public p32(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        this.h0 = new f32(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        kxa a = this.d.h2.D().a(0, R.drawable.ic_ab_other);
        this.V = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, wi6.M0(2131752887, null));
        c8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, wi6.M0(2131752872, null));
        this.W = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, wi6.M0(2131752886, null));
        c8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, wi6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, wi6.M0(2131752869, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, wi6.M0(2131752885, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, wi6.M0(2131752890, null));
        tx0 tx0Var = new tx0(this, context, k0cVar, p0c.u0(p0c.b5, this.c), (byte) 1);
        this.J = tx0Var;
        sx0 sx0Var = new sx0((byte) 1, context, this);
        this.U = sx0Var;
        sx0Var.addView(tx0Var, n6f.c(-1.0f, -1));
        sx0Var.setScrollListener(new f32(this, (byte) 3));
        sx0Var.setScrollEndListener(new f32(this, (byte) 4));
        sx0Var.setDelegate(new g32(this));
        sx0Var.setIsKeyboardVisible(new g32(this));
        addView(sx0Var, n6f.c(-1.0f, -1));
        j32 j32Var = new j32(context, k0cVar);
        this.T = j32Var;
        addView(j32Var, n6f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        tx0Var.setWebViewProgressListener(new dx(this, (byte) 5));
        xw7.e().b(this, xw7.v4);
    }

    private int getCaptureColor() {
        return this.d0 ? this.e0 : p0c.u0(p0c.b5, this.c);
    }

    @Override // i22
    public final boolean A() {
        c0();
        return false;
    }

    @Override // i22
    public final void B(boolean z) {
        if (this.g0) {
            return;
        }
        this.V.setVisibility(z ? 0 : 8);
    }

    @Override // i22
    public final void C() {
        this.d.u(false, false);
    }

    @Override // i22
    public final void D() {
        if (this.g0) {
            return;
        }
        this.c0 = false;
        tx0 tx0Var = this.J;
        if (tx0Var.U) {
            tx0Var.f();
            this.S = true;
        }
    }

    @Override // i22
    public final void I(boolean z) {
        if (z) {
            sx0 sx0Var = this.U;
            float topActionBarOffsetY = sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY());
            if (sx0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                sx0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // i22
    public final void J(int i) {
        tx0 tx0Var = this.J;
        if (i == -1) {
            if (tx0Var.A()) {
                return;
            }
            c0();
            return;
        }
        u22 u22Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            u22Var.k1.presentFragment(new zv1(bundle));
            u22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (tx0Var.getWebView() != null) {
                tx0Var.getWebView().animate().cancel();
                tx0Var.getWebView().animate().alpha(0.0f).start();
            }
            j32 j32Var = this.T;
            j32Var.setLoadProgress(0.0f);
            j32Var.setAlpha(1.0f);
            j32Var.setVisibility(0);
            tx0Var.setBotUser(pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
            tx0Var.p(this.Q, this.L);
            xw7.f(tx0Var.N).d(new gv0(tx0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = uz6.e0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    u22Var.E0(tL_attachMenuBot2, pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            tx0Var.getClass();
            tx0Var.Q = System.currentTimeMillis();
            tx0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            uz6.e0(this.Q).A0(this.L, uz6.f2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            s11.u(getContext(), wi6.M0(2131752868, null));
        } else if (i == R.id.menu_report_bot) {
            mm9.A0(this.Q, getContext(), new j41(u21.a(getContext()), this.c), this.L);
        }
    }

    @Override // i22
    public final void N(int i, int i2) {
        u22 u22Var = this.d;
        float N0 = u22Var.N0();
        sx0 sx0Var = this.U;
        sx0Var.e = N0;
        int i3 = u22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        u22Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (sx0Var.getOffsetY() != f) {
            this.K = true;
            sx0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override // i22
    public final void T(i22 i22Var) {
        CharSequence r = moc.r(pk7.u1(this.Q).Z1(Long.valueOf(this.L)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            r = sy3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        tx0 tx0Var = this.J;
        if (tx0Var.getWebView() != null) {
            tx0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            tx0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(tx0Var.S ? 0 : R.drawable.ic_close_white);
    }

    @Override // i22
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        bm.g3(new f32(this, (byte) 0));
    }

    @Override // i22
    public final void V() {
        sx0 sx0Var = this.U;
        sx0Var.d(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()));
    }

    @Override // i22
    public final boolean X() {
        return false;
    }

    @Override // i22
    public final void b0(ir irVar) {
        int captureColor = getCaptureColor();
        irVar.a(captureColor >>> 16);
        irVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.f0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User Z1 = pk7.u1(this.Q).Z1(Long.valueOf(this.L));
        String m = Z1 != null ? yx2.m(0, Z1.first_name, Z1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        de deVar = alertDialog$Builder.a;
        deVar.S = m;
        deVar.U = wi6.M0(2131752892, null);
        alertDialog$Builder.j(wi6.M0(2131752891, null), new g32(this));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        deVar.show();
        r1c.X((TextView) deVar.d(-1), p0c.k7, this.c);
        return false;
    }

    public final void d0() {
        if (this.g0) {
            return;
        }
        u22 u22Var = this.d;
        boolean z = u22Var.N;
        e eVar = u22Var.k1;
        if (z) {
            return;
        }
        if (u22Var.H1 == this || u22Var.I1 == this) {
            byte b = 1;
            if (!(eVar instanceof zv1) || ((zv1) eVar).n1.J() <= bm.M(20.0f)) {
                setFocusable(true);
                u22Var.u(true, true);
            } else {
                bm.x1(eVar.getFragmentView());
                bm.h3(new f32(this, b), 250L);
            }
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.B1;
        tx0 tx0Var = this.J;
        if (i != i3) {
            if (i == xw7.v4) {
                tx0Var.n.b(p0c.u0(p0c.b5, this.c), xw7.i2);
                return;
            }
            return;
        }
        if (this.N == ((Long) objArr[0]).longValue()) {
            tx0Var.f();
            this.S = true;
            this.d.dismiss();
        }
    }

    @Override // i22
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        sx0 sx0Var = this.U;
        if (sx0Var.getVisibility() != 0 || sx0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (sx0Var.getAlpha() * Color.alpha(captureColor)));
            float x = sx0Var.getX();
            float y = sx0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + sx0Var.getWidth(), y + sx0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override // i22
    public int getButtonsHideOffset() {
        return bm.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override // i22
    public int getCurrentItemTop() {
        sx0 sx0Var = this.U;
        return (int) (sx0Var.getOffsetY() + sx0Var.getSwipeOffsetY());
    }

    @Override // i22
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override // i22
    public int getCustomBackground() {
        return this.e0;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // i22
    public int getImeMode() {
        return 2;
    }

    @Override // i22
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public vw0 getWebViewContainer() {
        return this.J;
    }

    @Override // i22
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override // i22
    public final int r() {
        return 1;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    @Override // i22
    public final boolean s() {
        if (this.J.A()) {
            return true;
        }
        c0();
        return true;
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

    public void setDelegate(yv0 yv0Var) {
        this.J.setDelegate(yv0Var);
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

    @Override // i22
    public final void w() {
        xw7.f(this.Q).n(this, xw7.B1);
        xw7.e().n(this, xw7.v4);
        jxa D = this.d.h2.D();
        kxa kxaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kxaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        D.removeView(kxaVar);
        this.J.f();
        this.g0 = true;
        bm.r(this.h0);
    }
}
