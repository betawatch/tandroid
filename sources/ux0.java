// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ux0 extends Dialog implements zr7, bz0 {
    public static final HashSet b1 = new HashSet();
    public static final qra c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public us0 D0;
    public final mx0 E;
    public boolean E0;
    public final sx0 F;
    public vy0 F0;
    public final rtb G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public int I;
    public float I0;
    public long J;
    public boolean J0;
    public long K;
    public boolean K0;
    public long L;
    public int L0;
    public int M;
    public dub M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public by5 P0;
    public final Paint Q;
    public iq0 Q0;
    public final Paint R;
    public boolean R0;
    public int S;
    public float S0;
    public int T;
    public ValueAnimator T0;
    public boolean U;
    public ValueAnimator U0;
    public final Paint V;
    public boolean V0;
    public boolean W;
    public ValueAnimator W0;
    public boolean X;
    public boolean X0;
    public final rx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public ow Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public uq0 c0;
    public mva d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final tx0 f;
    public boolean f0;
    public boolean g0;
    public final Rect h;
    public float h0;
    public float i0;
    public boolean j0;
    public int k0;
    public int l0;
    public Activity m0;
    public final Rect n;
    public final qx0 n0;
    public final vq0 o0;
    public t31 p0;
    public hq0 q0;
    public int r;
    public final FrameLayout r0;
    public final wy0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final d48 u0;
    public final tw0 v0;
    public final sy0 w;
    public int w0;
    public final lx0 x;
    public w5d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        qra qraVar = new qra(new on0((byte) 8), new on0((byte) 9));
        qraVar.c = 100.0f;
        c1 = qraVar;
        d1 = 0;
    }

    public ux0(Context context, rtb rtbVar) {
        super(context, R.style.TransparentDialog);
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        byte b = 0;
        this.r = 0;
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint();
        this.Q = paint2;
        this.R = new Paint(1);
        this.V = new Paint(1);
        this.v0 = new tw0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = rtbVar;
        int w0 = wtb.w0(null, wtb.zj, false);
        this.b = w0;
        this.a = w0;
        lx0 lx0Var = new lx0(b, context, this);
        this.x = lx0Var;
        lx0Var.setAllowFullSizeSwipe(true);
        lx0Var.setShouldWaitWebViewScroll(true);
        int i = wtb.d6;
        mx0 mx0Var = new mx0(this, context, rtbVar, wtb.v0(i, rtbVar), (byte) 0);
        this.E = mx0Var;
        mx0Var.setOnVerifiedAge(this.M0);
        mx0Var.setDelegate(new px0(this, context, rtbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ol.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = wtb.v0(i, rtbVar);
        int v0 = wtb.v0(wtb.a7, rtbVar);
        this.T = v0;
        ol.p3(this, v0, false, null);
        tx0 tx0Var = new tx0(this, context);
        this.f = tx0Var;
        tx0Var.setDelegate(new vw0(this, b));
        FrameLayout.LayoutParams e = sye.e(-1, -1, 49);
        this.y = e;
        tx0Var.addView(lx0Var, e);
        qx0 qx0Var = new qx0(this, getContext(), rtbVar);
        this.n0 = qx0Var;
        qx0Var.setOnButtonClickListener(new ww0(this, b));
        qx0Var.setOnResizeListener(new tw0(this, (byte) 3));
        tx0Var.addView(qx0Var, sye.e(-1, -2, 81));
        vq0 vq0Var = new vq0(getContext());
        this.o0 = vq0Var;
        vq0Var.setAlpha(0.0f);
        byte b3 = 8;
        vq0Var.setVisibility(8);
        boolean z = !yg7.s1(this.I).l4.P1.f && lka.o() >= 2;
        this.g0 = z;
        vq0Var.setParentRenderNode(z ? lx0Var.getRenderNode() : null);
        tx0Var.addView(vq0Var, sye.e(-1, -1, ds7.D1));
        vq0Var.setOnCloseClickListener(new tw0(this, (byte) 4));
        vq0Var.setOnCollapseClickListener(new tw0(this, (byte) 5));
        vq0Var.setOnMenuClickListener(new tw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = sye.e(-1, ds7.d3, 55);
        this.s0 = e2;
        tx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        rx0 rx0Var = new rx0(context, rtbVar);
        this.Y = rx0Var;
        rx0Var.setBackgroundColor(0);
        rx0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        rx0Var.setActionBarMenuOnItemClick(new ex0(this, b2));
        rx0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = sye.e(-1, -2, 49);
        this.Z = e3;
        tx0Var.addView(rx0Var, e3);
        sx0 sx0Var = new sx0(context, rtbVar);
        this.F = sx0Var;
        tx0Var.addView(sx0Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        mx0Var.setWebViewProgressListener(new sw(this, b2));
        lx0Var.addView(mx0Var, sye.c(-1.0f, -1));
        lx0Var.setScrollListener(new tw0(this, (byte) 7));
        lx0Var.setScrollEndListener(new tw0(this, b3));
        lx0Var.setDelegate(new uw0(this));
        lx0Var.setIsKeyboardVisible(new uw0(this));
        d48 d48Var = new d48(context);
        this.u0 = d48Var;
        tx0Var.addView(d48Var, sye.c(-1.0f, -1));
        setContentView(tx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        wy0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            ss0 ss0Var = new ss0(tx0Var, (byte) 4);
            tw0 tw0Var = new tw0(this, (byte) 2);
            O.J.add(ss0Var);
            O.K.add(tw0Var);
            this.w = new sy0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = gw6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            TLRPC.TL_attachMenuBot tL_attachMenuBot3 = tL_attachMenuBot2;
            if (tL_attachMenuBot3.bot_id == j) {
                tL_attachMenuBot = tL_attachMenuBot3;
                break;
            }
        }
        if (tL_attachMenuBot == null) {
            return;
        }
        String a0 = of6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = of6.M0(2131752974, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(a0);
        alertDialog$Builder.j(of6.M0(2131747545, null), new nf(i, j, tL_attachMenuBot, runnable));
        np8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(rtb rtbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = wtb.v(-16777216, wtb.v0(wtb.h5, rtbVar));
            qic qicVar = new qic() { // from class: xw0
                @Override // qic
                public final Object a(Object obj) {
                    int v2 = wtb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", qicVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.d6, rtbVar))));
            int i = wtb.a7;
            jSONObject.put("secondary_bg_color", qicVar.a(Integer.valueOf(wtb.v0(i, rtbVar))));
            jSONObject.put("text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.G6, rtbVar))));
            jSONObject.put("hint_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.H6, rtbVar))));
            jSONObject.put("link_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.J6, rtbVar))));
            jSONObject.put("button_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.Fi, rtbVar))));
            jSONObject.put("button_text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.Ji, rtbVar))));
            jSONObject.put("header_bg_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.s8, rtbVar))));
            jSONObject.put("accent_text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.q6, rtbVar))));
            jSONObject.put("section_header_text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.L6, rtbVar))));
            jSONObject.put("subtitle_text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.z6, rtbVar))));
            jSONObject.put("destructive_text_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.p7, rtbVar))));
            jSONObject.put("section_separator_color", qicVar.a(Integer.valueOf(wtb.v0(wtb.d7, rtbVar))));
            jSONObject.put("bottom_bar_bg_color", qicVar.a(Integer.valueOf(wtb.v0(i, rtbVar))));
            return jSONObject;
        } catch (Exception e) {
            ue4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.R;
        int color = paint.getColor();
        char c = 1;
        this.X = true;
        ValueAnimator valueAnimator = this.U0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        byte b = 0;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.U0 = duration;
            duration.setInterpolator(j63.f);
            this.U0.addUpdateListener(new rw0(this, color, i, b));
            this.U0.addListener(new pn(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        ow owVar = this.Z0;
        if (owVar != null) {
            owVar.b(ol.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            lx0 lx0Var = this.x;
            if (lx0Var != null) {
                lx0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        float f3;
        int currentActionBarHeight;
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        this.g0 = z3 && !yg7.s1(this.I).l4.P1.f && lka.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vq0 vq0Var = this.o0;
        if (vq0Var != null) {
            e00 e00Var = vq0Var.b0;
            ol.r(e00Var);
            vq0Var.N = z;
            if (!z2) {
                vq0Var.O.f(z, true);
            }
            vq0Var.invalidate();
            if (z) {
                ol.e3(e00Var, 2500L);
            }
            this.o0.setParentRenderNode(this.g0 ? this.x.getRenderNode() : null);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (!z2) {
            this.j0 = false;
            this.h0 = z ? 1.0f : 0.0f;
            this.i0 = 0.0f;
            I();
            L();
            this.Y.setVisibility(z ? 8 : 0);
            this.Y.setAlpha(1.0f - this.h0);
            this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
            this.n0.setTranslationX(0.0f);
            this.o0.setAlpha(this.h0);
            this.E.setViewPortHeightOffset(0.0f);
            this.E.l(true, true);
            H();
            return;
        }
        I();
        L();
        H();
        if (!ol.P1() || ol.E || ol.O1()) {
            f = 0.0f;
        } else {
            int i = ol.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -ol.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -ol.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + ol.m) - ol.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + ol.m;
        lx0 lx0Var = this.x;
        mva mvaVar = lx0Var.w;
        if (mvaVar != null) {
            mvaVar.d();
        }
        mva mvaVar2 = lx0Var.H;
        if (mvaVar2 != null) {
            mvaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        lx0 lx0Var2 = this.x;
        if (z) {
            lx0Var2.setTopActionBarOffsetY(-ol.M(24.0f));
        } else {
            lx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - ol.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(ol.S1(f3, f4, this.i0));
        this.x.setTranslationX(ol.S1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(ol.S1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new hx0(this, z, f3, f4, f6, f));
        this.W0.addListener(new ix0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(j63.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        qx0 qx0Var = this.n0;
        Paint paint = qx0Var.a;
        qx0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new rw0(this, i2, i, b2));
            duration.addListener(new jx0(this, i2, i, b));
            duration.start();
        } else {
            qx0Var.d.a(i, true);
            this.T = i;
            i();
        }
        ol.p3(this, this.T, false, null);
    }

    public final void E(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Math.abs(this.S0 - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addListener(new y7((byte) 8, (Object) this, z));
        this.T0.addUpdateListener(new sw0(this, (byte) 0));
        this.T0.setInterpolator(j63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = wtb.G6;
            rtb rtbVar = this.G;
            int v0 = wtb.v0(i, rtbVar);
            rx0 rx0Var = this.Y;
            rx0Var.setTitleColor(v0);
            rx0Var.L(wtb.v0(i, rtbVar), false);
            rx0Var.K(wtb.v0(wtb.u8, rtbVar), false);
            rx0Var.M(wtb.v0(wtb.G8, rtbVar), false);
            rx0Var.N(wtb.v0(wtb.E8, rtbVar), false, false);
            rx0Var.N(wtb.v0(wtb.F8, rtbVar), true, false);
            rx0Var.O(wtb.v0(wtb.I5, rtbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        t31 t31Var;
        boolean z;
        jq0 c = jq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        iq0 iq0Var = c.f;
        boolean z2 = true;
        if (iq0Var == null) {
            t31 t31Var2 = this.p0;
            if (t31Var2 != null) {
                t31Var2.b();
                this.p0 = null;
            }
        } else if ((!iq0Var.c() || iq0Var.l) && !iq0Var.k) {
            hq0 hq0Var = this.q0;
            if (hq0Var != null) {
                this.Q0 = iq0Var;
                if (hq0Var.g(iq0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != iq0Var && (t31Var = this.p0) != null) {
                t31Var.b();
                this.p0 = null;
            }
            t31 t31Var3 = this.p0;
            if (t31Var3 == null || !t31Var3.m) {
                this.Q0 = iq0Var;
                hq0 hq0Var2 = new hq0(getContext(), this.G);
                this.q0 = hq0Var2;
                t31 f = t31.f(this.r0, hq0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(iq0Var)) {
                this.p0 = null;
            }
            iq0Var.k = false;
            iq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            iq0 iq0Var2 = (iq0) entry.getKey();
            a8Var.setText(iq0Var2.c);
            if (iq0Var2.c()) {
                Pair b = iq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(ol.j0(((Long) obj).longValue(), false, false) + " / " + ol.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(ol.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(ol.j0(iq0Var2.g, false, false));
            }
            if (iq0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, ol.M(32.0f), 0);
            } else if (iq0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, iq0Var2, (byte) 25));
        }
        uq0 uq0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((iq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (uq0Var.e != z) {
            uq0Var.e = z;
            uq0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = false;
                break;
            }
            Object obj3 = arrayList.get(i2);
            i2++;
            if (((iq0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        hq0 hq0Var = this.q0;
        if (hq0Var == null) {
            return;
        }
        if (this.f0) {
            hq0Var.setArrow(ol.V1(this.h0, ol.M(24.0f), ol.M(26.0f)));
        } else if (this.c > 0.5f) {
            hq0Var.setArrow(ol.M(24.0f));
        } else {
            hq0Var.setArrow(-1);
        }
    }

    public final void I() {
        vq0 vq0Var = this.o0;
        Rect rect = this.n;
        vq0Var.setInsets(rect);
        boolean z = this.f0;
        mx0 mx0Var = this.E;
        tx0 tx0Var = this.f;
        qx0 qx0Var = this.n0;
        if (z) {
            int i = (qx0Var == null || qx0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (qx0Var != null && qx0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = ol.M(46.0f);
            mx0Var.N(rect2, false);
            mx0Var.M(M, false);
            tx0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            mx0Var.N(new Rect(0, 0, 0, 0), false);
            mx0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            wy0 wy0Var = this.s;
            tx0Var.setPadding(i2, 0, i3, Math.max(i4, (wy0Var != null ? wy0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = ol.M(24.0f);
        boolean z2 = this.f0;
        int i5 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams = this.Z;
        layoutParams.leftMargin = i5;
        layoutParams.rightMargin = 0;
        int i6 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams2 = this.s0;
        layoutParams2.leftMargin = i6;
        layoutParams2.rightMargin = !z2 ? 0 : rect.right;
        boolean z3 = this.j0;
        lx0 lx0Var = this.x;
        if (!z3) {
            lx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                lx0Var.setTopActionBarOffsetY(-ol.M(24.0f));
            } else {
                lx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + ol.m) - ol.M(24.0f));
            }
            lx0Var.setSwipeOffsetAnimationDisallowed(false);
            lx0Var.c();
            lx0Var.invalidate();
            lx0Var.requestLayout();
        }
        if (lx0Var != null) {
            lx0Var.setFullSize(p());
        }
        qx0Var.requestLayout();
        tx0Var.requestLayout();
        vq0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !ol.P1() && lo2.h(wtb.w0(null, wtb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            tx0 tx0Var = this.f;
            int systemUiVisibility = tx0Var.getSystemUiVisibility();
            tx0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        kw0 webView;
        mx0 mx0Var = this.E;
        if (mx0Var == null || (webView = mx0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.R.getColor());
    }

    public final void L() {
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = Build.VERSION.SDK_INT <= 28 ? 1024 : 512;
            boolean z = this.f0;
            tx0 tx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                qx0 qx0Var = this.n0;
                if ((qx0Var == null || qx0Var.getTotalHeight() <= 0) && !tx0Var.r0) {
                    tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // bz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // bz0
    public final vy0 c() {
        vy0 vy0Var = new vy0();
        vy0Var.q = this.S;
        vy0Var.p = this.w0;
        vy0Var.n = this.W;
        vy0Var.o = this.X;
        vy0Var.r = this.R.getColor();
        vy0Var.a = this.x0;
        mx0 mx0Var = this.E;
        vy0Var.t = mx0Var != null && mx0Var.O;
        vy0Var.D = wtb.I.o();
        vy0Var.x = mx0Var != null ? mx0Var.getUrlLoaded() : null;
        vy0Var.e = mx0Var != null && mx0Var.u0;
        vy0Var.f = mx0Var != null ? mx0Var.getTrustedOrigin() : null;
        lx0 lx0Var = this.x;
        vy0Var.j = (lx0Var != null && lx0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        vy0Var.z = this.f0;
        vy0Var.A = this.g0;
        Boolean bool = this.B0;
        vy0Var.B = bool == null ? this.A0 : bool.booleanValue();
        vy0Var.k = lx0Var != null ? lx0Var.getOffsetY() : Float.MAX_VALUE;
        vy0Var.C = this.C0;
        vy0Var.u = this.y0;
        vy0Var.y = this.t0;
        vy0Var.v = this.d0;
        vy0Var.l = lx0Var == null || lx0Var.N;
        vy0Var.w = this.n0.e;
        vy0Var.s = this.T;
        us0 us0Var = this.D0;
        if (us0Var != null) {
            us0Var.b();
        }
        vy0Var.K = this.D0;
        kw0 webView = mx0Var != null ? mx0Var.getWebView() : null;
        if (webView != null) {
            mx0Var.J();
            vy0Var.b = webView;
            vy0Var.d = mx0Var.getBotProxy();
            vy0Var.g = webView.getWidth();
            vy0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        vy0Var.G = z;
        if (z) {
            vy0Var.H = this.Y0;
        }
        vy0Var.L = this.E0;
        this.F0 = vy0Var;
        return vy0Var;
    }

    @Override // bz0
    public final cz0 d() {
        return this.f;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != ds7.q4) {
            if (i == ds7.L3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(wtb.v0(wtb.d6, this.G), ds7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // bz0
    public final int e(int i) {
        return lo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = wtb.I.o();
            int i = botappsettings.flags;
            boolean z2 = ((o ? 4 : 2) & i) != 0;
            if ((i & (o ? 16 : 8)) != 0) {
                y((o ? botappsettings.header_dark_color : botappsettings.header_color) | (-16777216), true, z);
            }
            if (z2) {
                A((o ? botappsettings.background_dark_color : botappsettings.background_color) | (-16777216), z);
                D((o ? botappsettings.background_dark_color : botappsettings.background_color) | (-16777216), z);
            }
        }
    }

    @Override // bz0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        tx0 tx0Var = this.f;
        if (tx0Var != null) {
            tx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            ow owVar = new ow(getContext());
            this.Z0 = owVar;
            this.x.addView(owVar, sye.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new yw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            ol.U3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // bz0
    public final boolean k(qy0 qy0Var) {
        return false;
    }

    public final void m(boolean z) {
        LaunchActivity launchActivity;
        if (this.e0) {
            return;
        }
        byte b = 0;
        if (this.M0 != null) {
            z = false;
        }
        this.e0 = true;
        E(false);
        ol.r(this.v0);
        ds7.f(this.I).n(this, ds7.z1);
        ds7.f(this.I).n(this, ds7.L3);
        ds7.e().n(this, ds7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            mva mvaVar = this.d;
            if (mvaVar != null) {
                mvaVar.m.i = 0.0d;
                mvaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            qx0 qx0Var = this.n0;
            if (qx0Var != null) {
                qx0Var.animate().translationY(qx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(j63.h).start();
            }
            this.E.f();
            lx0 lx0Var = this.x;
            int height = lx0Var.getHeight() + (qx0Var != null ? qx0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            lx0Var.e(this.f.R() + height + rect.top + rect.bottom + (p() ? ol.M(200.0f) : 0), true, new tw0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? ol.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        w5d w5dVar = this.x0;
        return w5dVar != null && w5dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            mva mvaVar = new mva(this, c1);
            nva nvaVar = new nva();
            nvaVar.b(1200.0f);
            nvaVar.a(1.0f);
            mvaVar.m = nvaVar;
            this.d = mvaVar;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.u0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else {
            if (this.E.A()) {
                return;
            }
            m(true);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        qx0 qx0Var;
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(R.style.DialogNoAnimation);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i2 = attributes.flags;
        int i3 = i2 & (-3);
        attributes.flags = i3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        tx0 tx0Var = this.f;
        tx0Var.setFitsSystemWindows(true);
        tx0Var.setSystemUiVisibility(1792);
        tx0Var.setOnApplyWindowInsetsListener(new bx0(this, (byte) 0));
        if (!this.f0 || ((qx0Var = this.n0) != null && qx0Var.getTotalHeight() > 0)) {
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() & (-3));
        } else {
            tx0Var.setSystemUiVisibility(tx0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            ol.j3(this, lo2.h(this.T) >= 0.7210000157356262d);
        }
        ds7.e().b(this, ds7.q4);
        ds7.f(this.I).b(this, ds7.L3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        mva mvaVar = this.d;
        if (mvaVar != null) {
            mvaVar.d();
            this.d = null;
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.u0);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.u0);
        }
    }

    public final boolean p() {
        if (this.f0) {
            return true;
        }
        Boolean bool = this.B0;
        return bool == null ? this.A0 : bool.booleanValue();
    }

    public final /* synthetic */ void q() {
        if (this.R0) {
            return;
        }
        super.dismiss();
        this.R0 = true;
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        a9d a9dVar = d9d.h(view, windowInsets).a;
        eu5 f = a9dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        eu5 f2 = a9dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = ol.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = ol.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = a9dVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= ol.M(20.0f)) {
            this.r = 0;
        } else {
            this.r = i3;
        }
        I();
        if (i < 30) {
            return windowInsets.consumeSystemWindowInsets();
        }
        windowInsets2 = WindowInsets.CONSUMED;
        return windowInsets2;
    }

    @Override // bz0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.x0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.x0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.B0 = null;
            TLObject tLObject = this.x0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.L = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.B0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.G0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.g0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.G0) {
                gw6 d0 = gw6.d0(this.I);
                long j = this.x0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    int max2 = d0.getUserConfig().H != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().H) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= d0.m1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.m1.get(i);
                        if (tL_topPeer2.peer.user_id == j) {
                            tL_topPeer = tL_topPeer2;
                            break;
                        }
                        i++;
                    }
                    if (tL_topPeer == null) {
                        tL_topPeer = new TLRPC.TL_topPeer();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_topPeer.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        d0.m1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(max2 / d0.getMessagesController().S2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new cd6((byte) 5));
                    if (d0.m1.size() > 20) {
                        ig4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new yu6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(ds7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            ol.e3(this.v0, max);
            lx0 lx0Var = this.x;
            if (lx0Var != null) {
                lx0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ol.L1(getContext())) {
            E(true);
            tx0 tx0Var = this.f;
            tx0Var.setAlpha(0.0f);
            tx0Var.addOnLayoutChangeListener(new gx0(this, (byte) 0));
            super.show();
            this.R0 = false;
            b1.add(this);
        }
    }

    public final void t(boolean z) {
        if (this.E0 == z) {
            return;
        }
        this.E0 = z;
        if (this.a1) {
            int i = d1;
            if (z) {
                d1 = i + 1;
            } else {
                d1 = i - 1;
            }
        }
        if (d1 > 0) {
            ol.e2(n());
        } else {
            ol.L3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = yg7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? ix2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = m;
        pdVar.U = of6.M0(2131752890, null);
        alertDialog$Builder.j(of6.M0(2131752889, null), new uw0(this));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        pdVar.show();
        ((TextView) pdVar.c(-1)).setTextColor(wtb.v0(wtb.q7, this.G));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        int i;
        ArrayList arrayList;
        int i2;
        int intValue;
        Integer num;
        int i3;
        boolean o = o();
        TLRPC.User X1 = yg7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = gw6.d0(this.I).b.bots;
        int size = arrayList2.size();
        byte b = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList2.get(i4);
            i4++;
            tL_attachMenuBot = tL_attachMenuBot2;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
        }
        by5 by5Var = this.P0;
        if (by5Var != null) {
            by5Var.v();
        }
        by5 J = by5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = jq0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            by5 M = J.M();
            M.b(R.drawable.msg_arrow_back, of6.M0(2131753741, null), new wo1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                iq0 iq0Var = (iq0) obj;
                String str = iq0Var.c;
                rc rcVar = new rc(b2);
                rtb rtbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = M.u0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.v0 == null) {
                        a8Var.c(wtb.E8, wtb.F8);
                        num = M.w0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.h(0.12f, wtb.E8);
                        }
                        a8Var.setOnClickListener(new ro1(M, rcVar));
                        i3 = M.d0;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(ol.M(i3));
                            M.r(a8Var, sye.o(M.d0, -2));
                        } else {
                            M.r(a8Var, sye.o(-1, -2));
                        }
                    } else {
                        intValue = wtb.v0(wtb.E8, rtbVar);
                    }
                    Integer num3 = M.v0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : wtb.v0(wtb.F8, rtbVar));
                    num = M.w0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new ro1(M, rcVar));
                    i3 = M.d0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(iq0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.d0 = ol.M(180.0f);
            J.b(R.drawable.menu_download_round, of6.M0(2131753079, null), new z10(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, of6.M0(2131752885, null), new tw0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, of6.M0(2131752870, null), new tw0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, of6.M0(2131752884, null), new wgc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, of6.M0(2131754383, null), new tw0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, of6.M0(2131752867, null), new tw0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, of6.M0(2131752883, null), new tw0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, of6.M0(2131752888, null), new tw0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != wtb.w0(null, wtb.d6, false)) {
            int i6 = ol.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = ol.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = wtb.p1(0.85f, i7);
            int p12 = wtb.p1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof a8) {
                    a8 a8Var2 = (a8) z;
                    a8Var2.d(i7, p1);
                    a8Var2.setSelectorColor(p12);
                }
            }
        }
        J.Y(5);
        J.d0(-this.n.right, 0.0f);
        J.f0 = true;
        J.t = false;
        J.s = (short) 0;
        J.c0();
    }

    public final void x(e eVar, w5d w5dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        rx0 rx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = w5dVar;
        int i = w5dVar.a;
        this.I = i;
        this.K = w5dVar.b;
        this.J = w5dVar.c;
        this.M = w5dVar.h;
        this.N = w5dVar.i;
        String str = w5dVar.e;
        this.O = str;
        boolean z3 = w5dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = yg7.s1(i).X1(Long.valueOf(this.J));
            charSequence = lhc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ol.M(20.0f));
            charSequence = sx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        rx0 rx0Var2 = this.Y;
        rx0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : yg7.s1(this.I).Y1(this.J);
        rtb rtbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            uub.x(rx0Var2.getTitleTextView(), this.N0, wtb.Fi, rtbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(ds7.d4);
            rx0Var2.getTitleTextView().setDrawablePadding(ol.M(2.0f));
            rx0Var2.getTitleTextView().i(new dk5(this, b2));
        }
        vq0 vq0Var = this.o0;
        if (vq0Var != null) {
            String r = z3 ? w5dVar.e : lhc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            vq0Var.U = new mqb(r, 13.0f, ol.o());
            if (z4) {
                vq0Var.V = vq0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                vq0Var.W = vq0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                vq0Var.V = null;
                vq0Var.W = null;
            }
        } else {
            b = 2;
        }
        r6 w = rx0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = gw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        rx0 rx0Var3 = rx0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = w;
                rx0Var = rx0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            r6Var = w;
            rx0Var = rx0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            w = r6Var;
            rx0Var3 = rx0Var;
        }
        if (!this.G0 && !z3) {
            if (Y1 != null) {
                TL_bots.BotInfo botInfo = Y1.bot_info;
                if (botInfo == null || (botappsettings = botInfo.app_settings) == null) {
                    z = false;
                } else {
                    z = false;
                    g(botappsettings, false);
                }
                z2 = true;
            } else {
                z = false;
                z2 = true;
                yg7.s1(this.I).e3(X1, 0, true, new ww0(this, true ? 1 : 0));
            }
            if (w5dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        uq0 uq0Var = new uq0(getContext());
        this.c0 = uq0Var;
        r7 d = r6Var2.d(0, uq0Var);
        this.b0 = d;
        d.setOnClickListener(new yw0(this, (byte) 1));
        rx0Var.setActionBarMenuOnItemClick(new ex0(this, (byte) 0));
        JSONObject u = u(rtbVar, false);
        mx0 mx0Var = this.E;
        mx0Var.setBotUser(X1);
        if (!z3) {
            mx0Var.p(this.I, this.J);
            TLRPC.User user2 = w5dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                gw6.d0(this.I);
                if (!gw6.B0(gw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = yg7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        pe4.H(this.I);
                        if (!pe4.L(user2.photo.photo_small, null, true, true).exists()) {
                            gw6.d0(this.I).n1(cr5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (w5dVar.q != null) {
            s();
            return;
        }
        int i3 = w5dVar.g;
        int i4 = ds7.z1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = yg7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = yg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = w5dVar.o;
                tL_messages_requestWebView.fullscreen = w5dVar.p;
                String str2 = w5dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    cda.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = yg7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = yg7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new qw0(this, b3));
                ds7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (w5dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = yg7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (w5dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = w5dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = w5dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(w5dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = w5dVar.f;
                }
                if (!TextUtils.isEmpty(w5dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = w5dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new qw0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = yg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = yg7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = w5dVar.o;
                tL_messages_requestWebView2.fullscreen = w5dVar.p;
                tL_messages_requestWebView2.url = w5dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new qw0(this, b));
                ds7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = w5dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = w5dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var = (bw1) eVar;
                    n1 = bw1Var.i() != null ? yg7.n1(bw1Var.i()) : yg7.l1(bw1Var.e);
                } else {
                    n1 = yg7.n1(w5dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = w5dVar.o;
                tL_messages_requestAppWebView.fullscreen = w5dVar.p;
                if (!TextUtils.isEmpty(w5dVar.l)) {
                    tL_messages_requestAppWebView.start_param = w5dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new qw0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = yg7.s1(this.I).o1(w5dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof bw1) {
                    bw1 bw1Var2 = (bw1) eVar;
                    j1 = bw1Var2.i() != null ? yg7.n1(bw1Var2.i()) : yg7.l1(bw1Var2.e);
                } else {
                    j1 = yg7.s1(this.I).j1(w5dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = w5dVar.o;
                tL_messages_requestMainWebView.fullscreen = w5dVar.p;
                if (!TextUtils.isEmpty(w5dVar.l)) {
                    tL_messages_requestMainWebView.start_param = w5dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new qw0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = w5dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new pc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    mx0Var.q(this.I, w5dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        wtb.a(0.35f, -0.1f, i);
        final pw0 pw0Var = new pw0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = pw0Var.a;
        rtb rtbVar = this.G;
        pw0Var.c(sparseIntArray, i3, rtbVar);
        this.W = z;
        this.U = lo2.h(i) < 0.7210000157356262d;
        pw0Var.c(pw0Var.b, this.W ? i : 0, rtbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(j63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zw0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = lo2.f(floatValue, i2, i);
                    ux0 ux0Var = ux0.this;
                    ux0Var.S = f;
                    ux0Var.i();
                    tx0 tx0Var = ux0Var.f;
                    tx0Var.invalidate();
                    rx0 rx0Var = ux0Var.Y;
                    rx0Var.setBackgroundColor(ux0Var.S);
                    pw0 pw0Var2 = pw0Var;
                    pw0Var2.b(rx0Var, floatValue);
                    ux0Var.a = pw0Var2.a(wtb.zj);
                    tx0Var.invalidate();
                }
            });
            duration.addListener(new kx0(this, i2, i, pw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            tx0 tx0Var = this.f;
            tx0Var.invalidate();
            int i4 = this.S;
            rx0 rx0Var = this.Y;
            rx0Var.setBackgroundColor(i4);
            pw0Var.b(rx0Var, 1.0f);
            this.a = pw0Var.a(wtb.zj);
            tx0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.a1 == z) {
            return;
        }
        this.a1 = z;
        boolean z2 = this.E0;
        if (z) {
            if (z2) {
                d1++;
            }
        } else if (z2) {
            d1--;
        }
        if (d1 > 0) {
            ol.e2(n());
        } else {
            ol.L3(n());
        }
    }

    @Override // bz0
    public final void b(boolean z) {
    }
}
