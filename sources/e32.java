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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e32 extends x12 implements jr7 {
    public final ax0 J;
    public boolean K;
    public long L;
    public long M;
    public long N;
    public int O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public final y22 T;
    public final zw0 U;
    public final rqa V;
    public final a8 W;
    public final a8 a0;
    public int b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final u22 h0;
    public boolean i0;
    public int j0;
    public final Paint k0;
    public boolean l0;
    public int m0;

    public e32(j22 j22Var, ysb ysbVar, Context context) {
        super(j22Var, ysbVar, context);
        this.h0 = new u22(this, (byte) 2);
        this.k0 = new Paint();
        this.m0 = -1;
        rqa a = this.d.h2.F().a(0, R.drawable.ic_ab_other);
        this.V = a;
        a.setVisibility(8);
        a.e(R.id.menu_open_bot, R.drawable.msg_bot, ve6.M0(2131752885, null));
        a8 e = a.e(R.id.menu_settings, R.drawable.msg_settings, ve6.M0(2131752870, null));
        this.W = e;
        e.setVisibility(8);
        a.e(R.id.menu_reload_page, R.drawable.msg_retry, ve6.M0(2131752884, null));
        a8 e2 = a.e(R.id.menu_add_to_home_screen_bot, R.drawable.msg_home, ve6.M0(2131754383, null));
        this.a0 = e2;
        e2.setVisibility(8);
        a.e(R.id.menu_tos_bot, R.drawable.menu_intro, ve6.M0(2131752867, null));
        a.e(R.id.menu_report_bot, R.drawable.msg_report, ve6.M0(2131752883, null));
        a.e(R.id.menu_delete_bot, R.drawable.msg_delete, ve6.M0(2131752888, null));
        ax0 ax0Var = new ax0(this, context, ysbVar, ctb.v0(ctb.h5, this.c), (byte) 1);
        this.J = ax0Var;
        zw0 zw0Var = new zw0((byte) 1, context, this);
        this.U = zw0Var;
        zw0Var.addView(ax0Var, uxe.c(-1.0f, -1));
        zw0Var.setScrollListener(new u22(this, (byte) 3));
        zw0Var.setScrollEndListener(new u22(this, (byte) 4));
        zw0Var.setDelegate(new v22(this));
        zw0Var.setIsKeyboardVisible(new v22(this));
        addView(zw0Var, uxe.c(-1.0f, -1));
        y22 y22Var = new y22(context, ysbVar);
        this.T = y22Var;
        addView(y22Var, uxe.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 84.0f));
        ax0Var.setWebViewProgressListener(new fw(this, (byte) 5));
        nr7.e().b(this, nr7.q4);
    }

    private int getCaptureColor() {
        return this.d0 ? this.e0 : ctb.v0(ctb.h5, this.c);
    }

    @Override // x12
    public final void A(boolean z) {
        if (this.g0) {
            return;
        }
        this.V.setVisibility(z ? 0 : 8);
    }

    @Override // x12
    public final void B() {
        this.d.u(false, false);
    }

    @Override // x12
    public final void C() {
        if (this.g0) {
            return;
        }
        this.c0 = false;
        ax0 ax0Var = this.J;
        if (ax0Var.U) {
            ax0Var.f();
            this.S = true;
        }
    }

    @Override // x12
    public final void I(boolean z) {
        if (z) {
            zw0 zw0Var = this.U;
            float topActionBarOffsetY = zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY());
            if (zw0Var.getSwipeOffsetY() != topActionBarOffsetY) {
                zw0Var.d(topActionBarOffsetY);
            }
        }
    }

    @Override // x12
    public final void J(int i) {
        ax0 ax0Var = this.J;
        if (i == -1) {
            if (ax0Var.A()) {
                return;
            }
            c0();
            return;
        }
        j22 j22Var = this.d;
        if (i == R.id.menu_open_bot) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", this.L);
            j22Var.k1.presentFragment(new ov1(bundle));
            j22Var.dismiss();
            return;
        }
        int i2 = 0;
        if (i == R.id.menu_reload_page) {
            if (ax0Var.getWebView() != null) {
                ax0Var.getWebView().animate().cancel();
                ax0Var.getWebView().animate().alpha(0.0f).start();
            }
            y22 y22Var = this.T;
            y22Var.setLoadProgress(0.0f);
            y22Var.setAlpha(1.0f);
            y22Var.setVisibility(0);
            ax0Var.setBotUser(fg7.s1(this.Q).X1(Long.valueOf(this.L)));
            ax0Var.p(this.Q, this.L);
            nr7.f(ax0Var.N).d(new nu0(ax0Var, (byte) 1));
            return;
        }
        if (i == R.id.menu_delete_bot) {
            ArrayList<TLRPC.TL_attachMenuBot> arrayList = ov6.d0(this.Q).b.bots;
            int size = arrayList.size();
            while (i2 < size) {
                TLRPC.TL_attachMenuBot tL_attachMenuBot = arrayList.get(i2);
                i2++;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = tL_attachMenuBot;
                if (tL_attachMenuBot2.bot_id == this.L) {
                    j22Var.E0(tL_attachMenuBot2, fg7.s1(this.Q).X1(Long.valueOf(this.L)));
                    return;
                }
            }
            return;
        }
        if (i == R.id.menu_settings) {
            ax0Var.getClass();
            ax0Var.Q = System.currentTimeMillis();
            ax0Var.v("settings_button_pressed", null);
        } else if (i == R.id.menu_add_to_home_screen_bot) {
            ov6.d0(this.Q).z0(this.L, ov6.f2 ? 1 : 0, null);
        } else if (i == R.id.menu_tos_bot) {
            y01.u(getContext(), ve6.M0(2131752866, null));
        } else if (i == R.id.menu_report_bot) {
            ig9.z0(this.Q, getContext(), new p31(a21.a(getContext()), this.c), this.L);
        }
    }

    @Override // x12
    public final void N(int i, int i2) {
        j22 j22Var = this.d;
        float N0 = j22Var.N0();
        zw0 zw0Var = this.U;
        zw0Var.e = N0;
        int i3 = j22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
        j22Var.J = true;
        if (i3 < 0) {
            i3 = 0;
        }
        float f = i3;
        if (zw0Var.getOffsetY() != f) {
            this.K = true;
            zw0Var.setOffsetY(f);
            this.K = false;
        }
    }

    @Override // x12
    public final void T(x12 x12Var) {
        CharSequence r = ogc.r(fg7.s1(this.Q).X1(Long.valueOf(this.L)));
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(20.0f));
            r = zw3.m(r, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        setHeaderTitle(r);
        this.U.setSwipeOffsetY(0.0f);
        ax0 ax0Var = this.J;
        if (ax0Var.getWebView() != null) {
            ax0Var.getWebView().scrollTo(0, 0);
        }
        e eVar = this.d.k1;
        if (eVar != null) {
            ax0Var.setParentActivity(eVar.getParentActivity());
        }
        setHeaderBackIcon(ax0Var.S ? 0 : R.drawable.ic_close_white);
    }

    @Override // x12
    public final void U() {
        if (this.J.O) {
            d0();
        }
        this.U.setSwipeOffsetAnimationDisallowed(false);
        gl.d3(new u22(this, (byte) 0));
    }

    @Override // x12
    public final void V() {
        zw0 zw0Var = this.U;
        zw0Var.d(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()));
    }

    @Override // x12
    public final boolean X() {
        return false;
    }

    @Override // x12
    public final void b0(hq hqVar) {
        int captureColor = getCaptureColor();
        hqVar.a(captureColor >>> 16);
        hqVar.a(captureColor & 65535);
    }

    public final boolean c0() {
        if (!this.f0) {
            this.d.dismiss();
            return true;
        }
        TLRPC.User X1 = fg7.s1(this.Q).X1(Long.valueOf(this.L));
        String m = X1 != null ? pw2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = m;
        hdVar.U = ve6.M0(2131752890, null);
        alertDialog$Builder.j(ve6.M0(2131752889, null), new v22(this));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        hdVar.show();
        aub.X((TextView) hdVar.c(-1), ctb.q7, this.c);
        return false;
    }

    public final void d0() {
        if (this.g0) {
            return;
        }
        j22 j22Var = this.d;
        boolean z = j22Var.N;
        e eVar = j22Var.k1;
        if (z) {
            return;
        }
        if (j22Var.H1 == this || j22Var.I1 == this) {
            byte b = 1;
            if (!(eVar instanceof ov1) || ((ov1) eVar).m1.Q() <= gl.M(20.0f)) {
                setFocusable(true);
                j22Var.u(true, true);
            } else {
                gl.u1(eVar.getFragmentView());
                gl.e3(new u22(this, b), 250L);
            }
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.z1;
        ax0 ax0Var = this.J;
        if (i != i3) {
            if (i == nr7.q4) {
                ax0Var.n.b(ctb.v0(ctb.h5, this.c), nr7.i2);
                return;
            }
            return;
        }
        if (this.N == ((Long) objArr[0]).longValue()) {
            ax0Var.f();
            this.S = true;
            this.d.dismiss();
        }
    }

    @Override // x12
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        zw0 zw0Var = this.U;
        if (zw0Var.getVisibility() != 0 || zw0Var.getAlpha() <= 0.0f) {
            canvas2 = canvas;
        } else {
            int captureColor = getCaptureColor();
            Paint paint = this.k0;
            paint.setColor(captureColor);
            paint.setAlpha((int) (zw0Var.getAlpha() * Color.alpha(captureColor)));
            float x = zw0Var.getX();
            float y = zw0Var.getY();
            canvas2 = canvas;
            canvas2.drawRect(x, y, x + zw0Var.getWidth(), y + zw0Var.getHeight(), paint);
        }
        h(canvas2, rectF, this.T, false);
    }

    @Override // x12
    public int getButtonsHideOffset() {
        return gl.M(12.0f) + ((int) this.U.getTopActionBarOffsetY());
    }

    @Override // x12
    public int getCurrentItemTop() {
        zw0 zw0Var = this.U;
        return (int) (zw0Var.getOffsetY() + zw0Var.getSwipeOffsetY());
    }

    @Override // x12
    public int getCustomActionBarBackground() {
        return this.j0;
    }

    public int getCustomActionBarColorKey() {
        return this.m0;
    }

    @Override // x12
    public int getCustomBackground() {
        return this.e0;
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // x12
    public int getImeMode() {
        return 2;
    }

    @Override // x12
    public int getListTopPadding() {
        return (int) this.U.getOffsetY();
    }

    public String getStartCommand() {
        return this.R;
    }

    public cw0 getWebViewContainer() {
        return this.J;
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.U);
        arrayList.add(this.T);
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    @Override // x12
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

    public void setDelegate(gv0 gv0Var) {
        this.J.setDelegate(gv0Var);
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

    @Override // x12
    public final void w() {
        nr7.f(this.Q).n(this, nr7.z1);
        nr7.e().n(this, nr7.q4);
        qqa F = this.d.h2.F();
        rqa rqaVar = this.V;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = rqaVar.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        F.removeView(rqaVar);
        this.J.f();
        this.g0 = true;
        gl.r(this.h0);
    }

    @Override // x12
    public final boolean z() {
        c0();
        return false;
    }
}
