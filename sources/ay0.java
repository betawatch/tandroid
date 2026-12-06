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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ay0 extends Dialog implements ut7, hz0 {
    public static final HashSet b1 = new HashSet();
    public static final qta c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public at0 D0;
    public final sx0 E;
    public boolean E0;
    public final yx0 F;
    public bz0 F0;
    public final nvb G;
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
    public zvb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public sy5 P0;
    public final Paint Q;
    public oq0 Q0;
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
    public final xx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public uw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public t7 b0;
    public float c;
    public ar0 c0;
    public jxa d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final zx0 f;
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
    public final wx0 n0;
    public final br0 o0;
    public z31 p0;
    public nq0 q0;
    public int r;
    public final FrameLayout r0;
    public final cz0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final v58 u0;
    public final zw0 v0;
    public final yy0 w;
    public int w0;
    public final rx0 x;
    public t7d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        qta qtaVar = new qta(new un0((byte) 8), new un0((byte) 9));
        qtaVar.c = 100.0f;
        c1 = qtaVar;
        d1 = 0;
    }

    public ay0(Context context, nvb nvbVar) {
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
        this.v0 = new zw0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = nvbVar;
        int x0 = svb.x0(null, svb.xj, false);
        this.b = x0;
        this.a = x0;
        rx0 rx0Var = new rx0(b, context, this);
        this.x = rx0Var;
        rx0Var.setAllowFullSizeSwipe(true);
        rx0Var.setShouldWaitWebViewScroll(true);
        int i = svb.d6;
        sx0 sx0Var = new sx0(this, context, nvbVar, svb.w0(i, nvbVar), (byte) 0);
        this.E = sx0Var;
        sx0Var.setOnVerifiedAge(this.M0);
        sx0Var.setDelegate(new vx0(this, context, nvbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(ul.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = svb.w0(i, nvbVar);
        int w0 = svb.w0(svb.a7, nvbVar);
        this.T = w0;
        ul.q3(this, w0, false, null);
        zx0 zx0Var = new zx0(this, context);
        this.f = zx0Var;
        zx0Var.setDelegate(new bx0(this, b));
        FrameLayout.LayoutParams e = n0f.e(-1, -1, 49);
        this.y = e;
        zx0Var.addView(rx0Var, e);
        wx0 wx0Var = new wx0(this, getContext(), nvbVar);
        this.n0 = wx0Var;
        wx0Var.setOnButtonClickListener(new cx0(this, b));
        wx0Var.setOnResizeListener(new zw0(this, (byte) 3));
        zx0Var.addView(wx0Var, n0f.e(-1, -2, 81));
        br0 br0Var = new br0(getContext());
        this.o0 = br0Var;
        br0Var.setAlpha(0.0f);
        byte b3 = 8;
        br0Var.setVisibility(8);
        boolean z = !qh7.s1(this.I).n4.Q1.f && fma.o() >= 2;
        this.g0 = z;
        br0Var.setParentRenderNode(z ? rx0Var.getRenderNode() : null);
        zx0Var.addView(br0Var, n0f.e(-1, -1, yt7.D1));
        br0Var.setOnCloseClickListener(new zw0(this, (byte) 4));
        br0Var.setOnCollapseClickListener(new zw0(this, (byte) 5));
        br0Var.setOnMenuClickListener(new zw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = n0f.e(-1, yt7.d3, 55);
        this.s0 = e2;
        zx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        xx0 xx0Var = new xx0(context, nvbVar);
        this.Y = xx0Var;
        xx0Var.setBackgroundColor(0);
        xx0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        xx0Var.setActionBarMenuOnItemClick(new kx0(this, b2));
        xx0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = n0f.e(-1, -2, 49);
        this.Z = e3;
        zx0Var.addView(xx0Var, e3);
        yx0 yx0Var = new yx0(context, nvbVar);
        this.F = yx0Var;
        zx0Var.addView(yx0Var, n0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        sx0Var.setWebViewProgressListener(new yw(this, b2));
        rx0Var.addView(sx0Var, n0f.c(-1.0f, -1));
        rx0Var.setScrollListener(new zw0(this, (byte) 7));
        rx0Var.setScrollEndListener(new zw0(this, b3));
        rx0Var.setDelegate(new ax0(this));
        rx0Var.setIsKeyboardVisible(new ax0(this));
        v58 v58Var = new v58(context);
        this.u0 = v58Var;
        zx0Var.addView(v58Var, n0f.c(-1.0f, -1));
        setContentView(zx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        cz0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            ys0 ys0Var = new ys0(zx0Var, (byte) 4);
            zw0 zw0Var = new zw0(this, (byte) 2);
            O.J.add(ys0Var);
            O.K.add(zw0Var);
            this.w = new yy0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(i).b.bots;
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
        String a0 = fg6.a0(null, null, 2131752976, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = fg6.M0(2131752975, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(a0);
        alertDialog$Builder.j(fg6.M0(2131747506, null), new uf(i, j, tL_attachMenuBot, runnable));
        er8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public static JSONObject u(nvb nvbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = svb.v(-16777216, svb.w0(svb.h5, nvbVar));
            nkc nkcVar = new nkc() { // from class: dx0
                @Override // nkc
                public final Object a(Object obj) {
                    int v2 = svb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", nkcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", nkcVar.a(Integer.valueOf(svb.w0(svb.d6, nvbVar))));
            int i = svb.a7;
            jSONObject.put("secondary_bg_color", nkcVar.a(Integer.valueOf(svb.w0(i, nvbVar))));
            jSONObject.put("text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.G6, nvbVar))));
            jSONObject.put("hint_color", nkcVar.a(Integer.valueOf(svb.w0(svb.H6, nvbVar))));
            jSONObject.put("link_color", nkcVar.a(Integer.valueOf(svb.w0(svb.J6, nvbVar))));
            jSONObject.put("button_color", nkcVar.a(Integer.valueOf(svb.w0(svb.Di, nvbVar))));
            jSONObject.put("button_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.Hi, nvbVar))));
            jSONObject.put("header_bg_color", nkcVar.a(Integer.valueOf(svb.w0(svb.s8, nvbVar))));
            jSONObject.put("accent_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.q6, nvbVar))));
            jSONObject.put("section_header_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.L6, nvbVar))));
            jSONObject.put("subtitle_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.z6, nvbVar))));
            jSONObject.put("destructive_text_color", nkcVar.a(Integer.valueOf(svb.w0(svb.p7, nvbVar))));
            jSONObject.put("section_separator_color", nkcVar.a(Integer.valueOf(svb.w0(svb.d7, nvbVar))));
            jSONObject.put("bottom_bar_bg_color", nkcVar.a(Integer.valueOf(svb.w0(i, nvbVar))));
            return jSONObject;
        } catch (Exception e) {
            if4.g(e, true);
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
            duration.setInterpolator(n63.f);
            this.U0.addUpdateListener(new xw0(this, color, i, b));
            this.U0.addListener(new vn(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        uw uwVar = this.Z0;
        if (uwVar != null) {
            uwVar.b(ul.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            rx0 rx0Var = this.x;
            if (rx0Var != null) {
                rx0Var.setFullSize(p());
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
        this.g0 = z3 && !qh7.s1(this.I).n4.Q1.f && fma.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        br0 br0Var = this.o0;
        if (br0Var != null) {
            k00 k00Var = br0Var.b0;
            ul.r(k00Var);
            br0Var.N = z;
            if (!z2) {
                br0Var.O.f(z, true);
            }
            br0Var.invalidate();
            if (z) {
                ul.f3(k00Var, 2500L);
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
        if (!ul.Q1() || ul.E || ul.P1()) {
            f = 0.0f;
        } else {
            int i = ul.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -ul.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -ul.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + ul.m) - ul.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + ul.m;
        rx0 rx0Var = this.x;
        jxa jxaVar = rx0Var.w;
        if (jxaVar != null) {
            jxaVar.d();
        }
        jxa jxaVar2 = rx0Var.H;
        if (jxaVar2 != null) {
            jxaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        rx0 rx0Var2 = this.x;
        if (z) {
            rx0Var2.setTopActionBarOffsetY(-ul.M(24.0f));
        } else {
            rx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - ul.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(ul.T1(f3, f4, this.i0));
        this.x.setTranslationX(ul.T1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(ul.T1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new nx0(this, z, f3, f4, f6, f));
        this.W0.addListener(new ox0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(n63.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        wx0 wx0Var = this.n0;
        Paint paint = wx0Var.a;
        wx0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(n63.f);
            duration.addUpdateListener(new xw0(this, i2, i, b2));
            duration.addListener(new px0(this, i2, i, b));
            duration.start();
        } else {
            wx0Var.d.a(i, true);
            this.T = i;
            i();
        }
        ul.q3(this, this.T, false, null);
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
        ofFloat.addListener(new a8((byte) 8, (Object) this, z));
        this.T0.addUpdateListener(new yw0(this, (byte) 0));
        this.T0.setInterpolator(n63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = svb.G6;
            nvb nvbVar = this.G;
            int w0 = svb.w0(i, nvbVar);
            xx0 xx0Var = this.Y;
            xx0Var.setTitleColor(w0);
            xx0Var.L(svb.w0(i, nvbVar), false);
            xx0Var.K(svb.w0(svb.u8, nvbVar), false);
            xx0Var.M(svb.w0(svb.G8, nvbVar), false);
            xx0Var.N(svb.w0(svb.E8, nvbVar), false, false);
            xx0Var.N(svb.w0(svb.F8, nvbVar), true, false);
            xx0Var.O(svb.w0(svb.I5, nvbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        z31 z31Var;
        boolean z;
        pq0 c = pq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        oq0 oq0Var = c.f;
        boolean z2 = true;
        if (oq0Var == null) {
            z31 z31Var2 = this.p0;
            if (z31Var2 != null) {
                z31Var2.b();
                this.p0 = null;
            }
        } else if ((!oq0Var.c() || oq0Var.l) && !oq0Var.k) {
            nq0 nq0Var = this.q0;
            if (nq0Var != null) {
                this.Q0 = oq0Var;
                if (nq0Var.g(oq0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != oq0Var && (z31Var = this.p0) != null) {
                z31Var.b();
                this.p0 = null;
            }
            z31 z31Var3 = this.p0;
            if (z31Var3 == null || !z31Var3.m) {
                this.Q0 = oq0Var;
                nq0 nq0Var2 = new nq0(getContext(), this.G);
                this.q0 = nq0Var2;
                z31 f = z31.f(this.r0, nq0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(oq0Var)) {
                this.p0 = null;
            }
            oq0Var.k = false;
            oq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            oq0 oq0Var2 = (oq0) entry.getKey();
            c8Var.setText(oq0Var2.c);
            if (oq0Var2.c()) {
                Pair b = oq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(ul.j0(((Long) obj).longValue(), false, false) + " / " + ul.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(ul.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(ul.j0(oq0Var2.g, false, false));
            }
            if (oq0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, ul.M(32.0f), 0);
            } else if (oq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new t(this, oq0Var2, (byte) 25));
        }
        ar0 ar0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((oq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (ar0Var.e != z) {
            ar0Var.e = z;
            ar0Var.invalidateSelf();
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
            if (((oq0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        nq0 nq0Var = this.q0;
        if (nq0Var == null) {
            return;
        }
        if (this.f0) {
            nq0Var.setArrow(ul.W1(this.h0, ul.M(24.0f), ul.M(26.0f)));
        } else if (this.c > 0.5f) {
            nq0Var.setArrow(ul.M(24.0f));
        } else {
            nq0Var.setArrow(-1);
        }
    }

    public final void I() {
        br0 br0Var = this.o0;
        Rect rect = this.n;
        br0Var.setInsets(rect);
        boolean z = this.f0;
        sx0 sx0Var = this.E;
        zx0 zx0Var = this.f;
        wx0 wx0Var = this.n0;
        if (z) {
            int i = (wx0Var == null || wx0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (wx0Var != null && wx0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = ul.M(46.0f);
            sx0Var.N(rect2, false);
            sx0Var.M(M, false);
            zx0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            sx0Var.N(new Rect(0, 0, 0, 0), false);
            sx0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            cz0 cz0Var = this.s;
            zx0Var.setPadding(i2, 0, i3, Math.max(i4, (cz0Var != null ? cz0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = ul.M(24.0f);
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
        rx0 rx0Var = this.x;
        if (!z3) {
            rx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                rx0Var.setTopActionBarOffsetY(-ul.M(24.0f));
            } else {
                rx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + ul.m) - ul.M(24.0f));
            }
            rx0Var.setSwipeOffsetAnimationDisallowed(false);
            rx0Var.c();
            rx0Var.invalidate();
            rx0Var.requestLayout();
        }
        if (rx0Var != null) {
            rx0Var.setFullSize(p());
        }
        wx0Var.requestLayout();
        zx0Var.requestLayout();
        br0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !ul.Q1() && qo2.h(svb.x0(null, svb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            zx0 zx0Var = this.f;
            int systemUiVisibility = zx0Var.getSystemUiVisibility();
            zx0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        qw0 webView;
        sx0 sx0Var = this.E;
        if (sx0Var == null || (webView = sx0Var.getWebView()) == null) {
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
            zx0 zx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                wx0 wx0Var = this.n0;
                if ((wx0Var == null || wx0Var.getTotalHeight() <= 0) && !zx0Var.U) {
                    zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // hz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // hz0
    public final bz0 c() {
        bz0 bz0Var = new bz0();
        bz0Var.q = this.S;
        bz0Var.p = this.w0;
        bz0Var.n = this.W;
        bz0Var.o = this.X;
        bz0Var.r = this.R.getColor();
        bz0Var.a = this.x0;
        sx0 sx0Var = this.E;
        bz0Var.t = sx0Var != null && sx0Var.O;
        bz0Var.D = svb.I.o();
        bz0Var.x = sx0Var != null ? sx0Var.getUrlLoaded() : null;
        bz0Var.e = sx0Var != null && sx0Var.u0;
        bz0Var.f = sx0Var != null ? sx0Var.getTrustedOrigin() : null;
        rx0 rx0Var = this.x;
        bz0Var.j = (rx0Var != null && rx0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        bz0Var.z = this.f0;
        bz0Var.A = this.g0;
        Boolean bool = this.B0;
        bz0Var.B = bool == null ? this.A0 : bool.booleanValue();
        bz0Var.k = rx0Var != null ? rx0Var.getOffsetY() : Float.MAX_VALUE;
        bz0Var.C = this.C0;
        bz0Var.u = this.y0;
        bz0Var.y = this.t0;
        bz0Var.v = this.d0;
        bz0Var.l = rx0Var == null || rx0Var.N;
        bz0Var.w = this.n0.e;
        bz0Var.s = this.T;
        at0 at0Var = this.D0;
        if (at0Var != null) {
            at0Var.b();
        }
        bz0Var.K = this.D0;
        qw0 webView = sx0Var != null ? sx0Var.getWebView() : null;
        if (webView != null) {
            sx0Var.J();
            bz0Var.b = webView;
            bz0Var.d = sx0Var.getBotProxy();
            bz0Var.g = webView.getWidth();
            bz0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        bz0Var.G = z;
        if (z) {
            bz0Var.H = this.Y0;
        }
        bz0Var.L = this.E0;
        this.F0 = bz0Var;
        return bz0Var;
    }

    @Override // hz0
    public final iz0 d() {
        return this.f;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != yt7.s4) {
            if (i == yt7.N3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(svb.w0(svb.d6, this.G), yt7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // hz0
    public final int e(int i) {
        return qo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = svb.I.o();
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

    @Override // hz0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        zx0 zx0Var = this.f;
        if (zx0Var != null) {
            zx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            uw uwVar = new uw(getContext());
            this.Z0 = uwVar;
            this.x.addView(uwVar, n0f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new ex0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            ul.V3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // hz0
    public final boolean k(wy0 wy0Var) {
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
        ul.r(this.v0);
        yt7.f(this.I).n(this, yt7.B1);
        yt7.f(this.I).n(this, yt7.N3);
        yt7.e().n(this, yt7.s4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            jxa jxaVar = this.d;
            if (jxaVar != null) {
                jxaVar.m.i = 0.0d;
                jxaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            wx0 wx0Var = this.n0;
            if (wx0Var != null) {
                wx0Var.animate().translationY(wx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(n63.h).start();
            }
            this.E.f();
            rx0 rx0Var = this.x;
            int height = rx0Var.getHeight() + (wx0Var != null ? wx0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            rx0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? ul.M(200.0f) : 0), true, new zw0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? ul.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        t7d t7dVar = this.x0;
        return t7dVar != null && t7dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            jxa jxaVar = new jxa(this, c1);
            kxa kxaVar = new kxa();
            kxaVar.b(1200.0f);
            kxaVar.a(1.0f);
            jxaVar.m = kxaVar;
            this.d = jxaVar;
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
        wx0 wx0Var;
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
        zx0 zx0Var = this.f;
        zx0Var.setFitsSystemWindows(true);
        zx0Var.setSystemUiVisibility(1792);
        zx0Var.setOnApplyWindowInsetsListener(new hx0(this, (byte) 0));
        if (!this.f0 || ((wx0Var = this.n0) != null && wx0Var.getTotalHeight() > 0)) {
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() & (-3));
        } else {
            zx0Var.setSystemUiVisibility(zx0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            ul.k3(this, qo2.h(this.T) >= 0.7210000157356262d);
        }
        yt7.e().b(this, yt7.s4);
        yt7.f(this.I).b(this, yt7.N3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        jxa jxaVar = this.d;
        if (jxaVar != null) {
            jxaVar.d();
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
        wad wadVar = zad.h(view, windowInsets).a;
        uu5 f = wadVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        uu5 f2 = wadVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = ul.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = ul.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = wadVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= ul.M(20.0f)) {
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

    @Override // hz0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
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
                yw6 d0 = yw6.d0(this.I);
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
                    tL_topPeer.rating = Math.exp(max2 / d0.getMessagesController().U2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new sd6((byte) 5));
                    if (d0.m1.size() > 20) {
                        xg4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new qv6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(yt7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            ul.f3(this.v0, max);
            rx0 rx0Var = this.x;
            if (rx0Var != null) {
                rx0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (ul.M1(getContext())) {
            E(true);
            zx0 zx0Var = this.f;
            zx0Var.setAlpha(0.0f);
            zx0Var.addOnLayoutChangeListener(new mx0(this, (byte) 0));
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
            ul.f2(n());
        } else {
            ul.M3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = qh7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? nx2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = m;
        wdVar.U = fg6.M0(2131752891, null);
        alertDialog$Builder.j(fg6.M0(2131752890, null), new ax0(this));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        wdVar.show();
        ((TextView) wdVar.f(-1)).setTextColor(svb.w0(svb.q7, this.G));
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
        TLRPC.User X1 = qh7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = yw6.d0(this.I).b.bots;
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
        sy5 sy5Var = this.P0;
        if (sy5Var != null) {
            sy5Var.v();
        }
        sy5 J = sy5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = pq0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            sy5 M = J.M();
            M.b(R.drawable.msg_arrow_back, fg6.M0(2131753741, null), new uo1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                oq0 oq0Var = (oq0) obj;
                String str = oq0Var.c;
                uc ucVar = new uc(b2);
                nvb nvbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(svb.E8, svb.F8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, svb.E8);
                        }
                        c8Var.setOnClickListener(new po1(M, ucVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(ul.M(i3));
                            M.r(c8Var, n0f.o(M.j0, -2));
                        } else {
                            M.r(c8Var, n0f.o(-1, -2));
                        }
                    } else {
                        intValue = svb.w0(svb.E8, nvbVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(svb.F8, nvbVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new po1(M, ucVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(oq0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.j0 = ul.M(180.0f);
            J.b(R.drawable.menu_download_round, fg6.M0(2131753080, null), new f20(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, fg6.M0(2131752886, null), new zw0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, fg6.M0(2131752871, null), new zw0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, fg6.M0(2131752885, null), new tic((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, fg6.M0(2131754383, null), new zw0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, fg6.M0(2131752868, null), new zw0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, fg6.M0(2131752884, null), new zw0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, fg6.M0(2131752889, null), new zw0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != svb.x0(null, svb.d6, false)) {
            int i6 = ul.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = ul.B(i6) >= 0.721f ? -16777216 : i;
            int r1 = svb.r1(0.85f, i7);
            int r12 = svb.r1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof c8) {
                    c8 c8Var2 = (c8) z;
                    c8Var2.d(i7, r1);
                    c8Var2.setSelectorColor(r12);
                }
            }
        }
        J.Y(5);
        J.d0(-this.n.right, 0.0f);
        J.l0 = true;
        J.t = false;
        J.s = (short) 0;
        J.c0();
    }

    public final void x(e eVar, t7d t7dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        xx0 xx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = t7dVar;
        int i = t7dVar.a;
        this.I = i;
        this.K = t7dVar.b;
        this.J = t7dVar.c;
        this.M = t7dVar.h;
        this.N = t7dVar.i;
        String str = t7dVar.e;
        this.O = str;
        boolean z3 = t7dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = qh7.s1(i).X1(Long.valueOf(this.J));
            charSequence = ijc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(ul.M(20.0f));
            charSequence = yx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        xx0 xx0Var2 = this.Y;
        xx0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : qh7.s1(this.I).Y1(this.J);
        nvb nvbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            qwb.x(xx0Var2.getTitleTextView(), this.N0, svb.Di, nvbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(yt7.d4);
            xx0Var2.getTitleTextView().setDrawablePadding(ul.M(2.0f));
            xx0Var2.getTitleTextView().i(new tk5(this, b2));
        }
        br0 br0Var = this.o0;
        if (br0Var != null) {
            String r = z3 ? t7dVar.e : ijc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            br0Var.U = new hsb(r, 13.0f, ul.o());
            if (z4) {
                br0Var.V = br0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                br0Var.W = br0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                br0Var.V = null;
                br0Var.W = null;
            }
        } else {
            b = 2;
        }
        s6 x = xx0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = yw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        xx0 xx0Var3 = xx0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = x;
                xx0Var = xx0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = x;
            xx0Var = xx0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            x = s6Var;
            xx0Var3 = xx0Var;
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
                qh7.s1(this.I).f3(X1, 0, true, new cx0(this, true ? 1 : 0));
            }
            if (t7dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        ar0 ar0Var = new ar0(getContext());
        this.c0 = ar0Var;
        t7 d = s6Var2.d(0, ar0Var);
        this.b0 = d;
        d.setOnClickListener(new ex0(this, (byte) 1));
        xx0Var.setActionBarMenuOnItemClick(new kx0(this, (byte) 0));
        JSONObject u = u(nvbVar, false);
        sx0 sx0Var = this.E;
        sx0Var.setBotUser(X1);
        if (!z3) {
            sx0Var.p(this.I, this.J);
            TLRPC.User user2 = t7dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                yw6.d0(this.I);
                if (!yw6.B0(yw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = qh7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        df4.H(this.I);
                        if (!df4.L(user2.photo.photo_small, null, true, true).exists()) {
                            yw6.d0(this.I).n1(sr5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (t7dVar.q != null) {
            s();
            return;
        }
        int i3 = t7dVar.g;
        int i4 = yt7.B1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = qh7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = t7dVar.o;
                tL_messages_requestWebView.fullscreen = t7dVar.p;
                String str2 = t7dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    vea.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = qh7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = qh7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new ww0(this, b3));
                yt7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (t7dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (t7dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = t7dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = t7dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(t7dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = t7dVar.f;
                }
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = t7dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new ww0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = qh7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = qh7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = t7dVar.o;
                tL_messages_requestWebView2.fullscreen = t7dVar.p;
                tL_messages_requestWebView2.url = t7dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new ww0(this, b));
                yt7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = t7dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = t7dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    n1 = gw1Var.i() != null ? qh7.n1(gw1Var.i()) : qh7.l1(gw1Var.e);
                } else {
                    n1 = qh7.n1(t7dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = t7dVar.o;
                tL_messages_requestAppWebView.fullscreen = t7dVar.p;
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestAppWebView.start_param = t7dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new ww0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = qh7.s1(this.I).o1(t7dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof gw1) {
                    gw1 gw1Var2 = (gw1) eVar;
                    j1 = gw1Var2.i() != null ? qh7.n1(gw1Var2.i()) : qh7.l1(gw1Var2.e);
                } else {
                    j1 = qh7.s1(this.I).j1(t7dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = t7dVar.o;
                tL_messages_requestMainWebView.fullscreen = t7dVar.p;
                if (!TextUtils.isEmpty(t7dVar.l)) {
                    tL_messages_requestMainWebView.start_param = t7dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new ww0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = t7dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new sc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    sx0Var.q(this.I, t7dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        svb.a(0.35f, -0.1f, i);
        final vw0 vw0Var = new vw0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = vw0Var.a;
        nvb nvbVar = this.G;
        vw0Var.c(sparseIntArray, i3, nvbVar);
        this.W = z;
        this.U = qo2.h(i) < 0.7210000157356262d;
        vw0Var.c(vw0Var.b, this.W ? i : 0, nvbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(n63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = qo2.f(floatValue, i2, i);
                    ay0 ay0Var = ay0.this;
                    ay0Var.S = f;
                    ay0Var.i();
                    zx0 zx0Var = ay0Var.f;
                    zx0Var.invalidate();
                    xx0 xx0Var = ay0Var.Y;
                    xx0Var.setBackgroundColor(ay0Var.S);
                    vw0 vw0Var2 = vw0Var;
                    vw0Var2.b(xx0Var, floatValue);
                    ay0Var.a = vw0Var2.a(svb.xj);
                    zx0Var.invalidate();
                }
            });
            duration.addListener(new qx0(this, i2, i, vw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            zx0 zx0Var = this.f;
            zx0Var.invalidate();
            int i4 = this.S;
            xx0 xx0Var = this.Y;
            xx0Var.setBackgroundColor(i4);
            vw0Var.b(xx0Var, 1.0f);
            this.a = vw0Var.a(svb.xj);
            zx0Var.invalidate();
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
            ul.f2(n());
        } else {
            ul.M3(n());
        }
    }

    @Override // hz0
    public final void b(boolean z) {
    }
}
