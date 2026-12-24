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
import org.telegram.tlgen.TLMethod_messages_requestAppWebView;
import org.telegram.tlgen.TLMethod_messages_requestChatJoinWebView;
import org.telegram.tlgen.TLMethod_messages_requestMainWebView;
import org.telegram.tlgen.TLMethod_messages_requestSimpleWebView;
import org.telegram.tlgen.TLMethod_messages_requestWebView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sz0 extends Dialog implements f38, a11 {
    public static final HashSet e1 = new HashSet();
    public static final m5b f1;
    public static int g1;
    public ind A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public tu0 G0;
    public final kz0 H;
    public boolean H0;
    public final qz0 I;
    public u01 I0;
    public final h8c J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public int L;
    public float L0;
    public long M;
    public boolean M0;
    public long N;
    public boolean N0;
    public long O;
    public int O0;
    public int P;
    public s8c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public g76 S0;
    public final Paint T;
    public ks0 T0;
    public final Paint U;
    public boolean U0;
    public int V;
    public float V0;
    public int W;
    public ValueAnimator W0;
    public boolean X;
    public ValueAnimator X0;
    public final Paint Y;
    public boolean Y0;
    public boolean Z;
    public ValueAnimator Z0;
    public int a;
    public boolean a0;
    public boolean a1;
    public int b;
    public final pz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public cy c1;
    public g9b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final rz0 f;
    public ws0 f0;
    public boolean g0;
    public final Rect h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public boolean m0;
    public final Rect n;
    public int n0;
    public int o0;
    public Activity p0;
    public final oz0 q0;
    public int r;
    public final xs0 r0;
    public final v01 s;
    public w51 s0;
    public js0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final r01 w;
    public boolean w0;
    public final jz0 x;
    public final ag8 x0;
    public final FrameLayout.LayoutParams y;
    public final ry0 y0;
    public int z0;

    static {
        m5b m5bVar = new m5b(new po0((byte) 10), new po0((byte) 11));
        m5bVar.c = 100.0f;
        f1 = m5bVar;
        g1 = 0;
    }

    public sz0(Context context, h8c h8cVar) {
        super(context, R.style.TransparentDialog);
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        byte b = 0;
        this.r = 0;
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.S = paint;
        Paint paint2 = new Paint();
        this.T = paint2;
        this.U = new Paint(1);
        this.Y = new Paint(1);
        this.y0 = new ry0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = h8cVar;
        int v0 = l8c.v0(null, l8c.rj, false);
        this.b = v0;
        this.a = v0;
        jz0 jz0Var = new jz0(b, context, this);
        this.x = jz0Var;
        jz0Var.setAllowFullSizeSwipe(true);
        jz0Var.setShouldWaitWebViewScroll(true);
        int i = l8c.X5;
        kz0 kz0Var = new kz0(this, context, h8cVar, l8c.u0(i, h8cVar), (byte) 0);
        this.H = kz0Var;
        kz0Var.setOnVerifiedAge(this.P0);
        kz0Var.setDelegate(new nz0(this, context, h8cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = l8c.u0(i, h8cVar);
        int u0 = l8c.u0(l8c.U6, h8cVar);
        this.W = u0;
        cn.s3(this, u0, false, null);
        rz0 rz0Var = new rz0(this, context);
        this.f = rz0Var;
        rz0Var.setDelegate(new ty0(this, b));
        FrameLayout.LayoutParams e = mgf.e(-1, -1, 49);
        this.y = e;
        rz0Var.addView(jz0Var, e);
        oz0 oz0Var = new oz0(this, getContext(), h8cVar);
        this.q0 = oz0Var;
        oz0Var.setOnButtonClickListener(new uy0(this, b));
        oz0Var.setOnResizeListener(new ry0(this, (byte) 3));
        rz0Var.addView(oz0Var, mgf.e(-1, -2, 81));
        xs0 xs0Var = new xs0(getContext());
        this.r0 = xs0Var;
        xs0Var.setAlpha(0.0f);
        byte b3 = 8;
        xs0Var.setVisibility(8);
        boolean z = !pq7.v1(this.L).r4.U1.f && yxa.o() >= 2;
        this.j0 = z;
        xs0Var.setParentRenderNode(z ? jz0Var.getRenderNode() : null);
        rz0Var.addView(xs0Var, mgf.e(-1, -1, j38.D1));
        xs0Var.setOnCloseClickListener(new ry0(this, (byte) 4));
        xs0Var.setOnCollapseClickListener(new ry0(this, (byte) 5));
        xs0Var.setOnMenuClickListener(new ry0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = mgf.e(-1, j38.d3, 55);
        this.v0 = e2;
        rz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        pz0 pz0Var = new pz0(context, h8cVar);
        this.b0 = pz0Var;
        pz0Var.setBackgroundColor(0);
        pz0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        pz0Var.setActionBarMenuOnItemClick(new cz0(this, b2));
        pz0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = mgf.e(-1, -2, 49);
        this.c0 = e3;
        rz0Var.addView(pz0Var, e3);
        qz0 qz0Var = new qz0(context, h8cVar);
        this.I = qz0Var;
        rz0Var.addView(qz0Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        kz0Var.setWebViewProgressListener(new gy(this, b2));
        jz0Var.addView(kz0Var, mgf.c(-1.0f, -1));
        jz0Var.setScrollListener(new ry0(this, (byte) 7));
        jz0Var.setScrollEndListener(new ry0(this, b3));
        jz0Var.setDelegate(new sy0(this));
        jz0Var.setIsKeyboardVisible(new sy0(this));
        ag8 ag8Var = new ag8(context);
        this.x0 = ag8Var;
        rz0Var.addView(ag8Var, mgf.c(-1.0f, -1));
        setContentView(rz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.O1;
        v01 P = launchActivity != null ? launchActivity.P() : null;
        this.s = P;
        if (P != null) {
            qu0 qu0Var = new qu0(rz0Var, (byte) 6);
            ry0 ry0Var = new ry0(this, (byte) 2);
            P.M.add(qu0Var);
            P.N.add(ry0Var);
            this.w = new r01(P);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(i).b.bots;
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
        String a0 = xo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = xo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new bh(i, j, tL_attachMenuBot, runnable));
        j19.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(h8c h8cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = l8c.s(-16777216, l8c.u0(l8c.b5, h8cVar));
            lyc lycVar = new lyc() { // from class: vy0
                @Override // lyc
                public final Object a(Object obj) {
                    int s2 = l8c.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", lycVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.X5, h8cVar))));
            int i = l8c.U6;
            jSONObject.put("secondary_bg_color", lycVar.a(Integer.valueOf(l8c.u0(i, h8cVar))));
            jSONObject.put("text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.A6, h8cVar))));
            jSONObject.put("hint_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.B6, h8cVar))));
            jSONObject.put("link_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.D6, h8cVar))));
            jSONObject.put("button_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.xi, h8cVar))));
            jSONObject.put("button_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.Bi, h8cVar))));
            jSONObject.put("header_bg_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.m8, h8cVar))));
            jSONObject.put("accent_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.k6, h8cVar))));
            jSONObject.put("section_header_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.F6, h8cVar))));
            jSONObject.put("subtitle_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.t6, h8cVar))));
            jSONObject.put("destructive_text_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.j7, h8cVar))));
            jSONObject.put("section_separator_color", lycVar.a(Integer.valueOf(l8c.u0(l8c.X6, h8cVar))));
            jSONObject.put("bottom_bar_bg_color", lycVar.a(Integer.valueOf(l8c.u0(i, h8cVar))));
            return jSONObject;
        } catch (Exception e) {
            tk4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.U;
        int color = paint.getColor();
        char c = 1;
        this.a0 = true;
        ValueAnimator valueAnimator = this.X0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        byte b = 0;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.X0 = duration;
            duration.setInterpolator(m93.f);
            this.X0.addUpdateListener(new py0(this, color, i, b));
            this.X0.addListener(new fp(this, i, c == true ? 1 : 0));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        cy cyVar = this.c1;
        if (cyVar != null) {
            cyVar.b(cn.B(paint.getColor()) <= 0.721f, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            jz0 jz0Var = this.x;
            if (jz0Var != null) {
                jz0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        float f3;
        int currentActionBarHeight;
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        this.j0 = z3 && !pq7.v1(this.L).r4.U1.f && yxa.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        xs0 xs0Var = this.r0;
        if (xs0Var != null) {
            h00 h00Var = xs0Var.e0;
            cn.r(h00Var);
            xs0Var.Q = z;
            if (!z2) {
                xs0Var.R.g(z, true);
            }
            xs0Var.invalidate();
            if (z) {
                cn.h3(h00Var, 2500L);
            }
            this.r0.setParentRenderNode(this.j0 ? this.x.getRenderNode() : null);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (!z2) {
            this.m0 = false;
            this.k0 = z ? 1.0f : 0.0f;
            this.l0 = 0.0f;
            I();
            L();
            this.b0.setVisibility(z ? 8 : 0);
            this.b0.setAlpha(1.0f - this.k0);
            this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
            this.q0.setTranslationX(0.0f);
            this.r0.setAlpha(this.k0);
            this.H.setViewPortHeightOffset(0.0f);
            this.H.l(true, true);
            H();
            return;
        }
        I();
        L();
        H();
        if (!cn.S1() || cn.E || cn.R1()) {
            f = 0.0f;
        } else {
            int i = cn.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -cn.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -cn.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + cn.m;
        jz0 jz0Var = this.x;
        g9b g9bVar = jz0Var.w;
        if (g9bVar != null) {
            g9bVar.d();
        }
        g9b g9bVar2 = jz0Var.K;
        if (g9bVar2 != null) {
            g9bVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        jz0 jz0Var2 = this.x;
        if (z) {
            jz0Var2.setTopActionBarOffsetY(-cn.M(24.0f));
        } else {
            jz0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cn.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.l0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.k0 = f5;
        this.b0.setAlpha(1.0f - f5);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.x.setTranslationY(cn.V1(f3, f4, this.l0));
        this.x.setTranslationX(cn.V1(f2, 0.0f, this.l0));
        this.q0.setTranslationX(cn.V1(f, 0.0f, this.l0));
        this.r0.setAlpha(this.k0);
        this.f.invalidate();
        this.H.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.H.l(false, false);
        this.m0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new fz0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new gz0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(m93.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        oz0 oz0Var = this.q0;
        Paint paint = oz0Var.a;
        oz0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(m93.f);
            duration.addUpdateListener(new py0(this, i2, i, b2));
            duration.addListener(new hz0(this, i2, i, b));
            duration.start();
        } else {
            oz0Var.d.a(i, true);
            this.W = i;
            h();
        }
        cn.s3(this, this.W, false, null);
    }

    public final void E(boolean z) {
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Math.abs(this.V0 - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V0, z ? 1.0f : 0.0f);
        this.W0 = ofFloat;
        ofFloat.addListener(new a8((byte) 7, (Object) this, z));
        this.W0.addUpdateListener(new qy0(this, (byte) 0));
        this.W0.setInterpolator(m93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = l8c.A6;
            h8c h8cVar = this.J;
            int u0 = l8c.u0(i, h8cVar);
            pz0 pz0Var = this.b0;
            pz0Var.setTitleColor(u0);
            pz0Var.L(l8c.u0(i, h8cVar), false);
            pz0Var.K(l8c.u0(l8c.o8, h8cVar), false);
            pz0Var.M(l8c.u0(l8c.A8, h8cVar), false);
            pz0Var.N(l8c.u0(l8c.y8, h8cVar), false, false);
            pz0Var.N(l8c.u0(l8c.z8, h8cVar), true, false);
            pz0Var.O(l8c.u0(l8c.C5, h8cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        w51 w51Var;
        boolean z;
        ls0 c = ls0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        ks0 ks0Var = c.f;
        boolean z2 = true;
        if (ks0Var == null) {
            w51 w51Var2 = this.s0;
            if (w51Var2 != null) {
                w51Var2.b();
                this.s0 = null;
            }
        } else if ((!ks0Var.c() || ks0Var.l) && !ks0Var.k) {
            js0 js0Var = this.t0;
            if (js0Var != null) {
                this.T0 = ks0Var;
                if (js0Var.g(ks0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != ks0Var && (w51Var = this.s0) != null) {
                w51Var.b();
                this.s0 = null;
            }
            w51 w51Var3 = this.s0;
            if (w51Var3 == null || !w51Var3.m) {
                this.T0 = ks0Var;
                js0 js0Var2 = new js0(getContext(), this.J);
                this.t0 = js0Var2;
                w51 f = w51.f(this.u0, js0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(ks0Var)) {
                this.s0 = null;
            }
            ks0Var.k = false;
            ks0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            ks0 ks0Var2 = (ks0) entry.getKey();
            c8Var.setText(ks0Var2.c);
            if (ks0Var2.c()) {
                Pair b = ks0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false) + " / " + cn.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(cn.j0(ks0Var2.g, false, false));
            }
            if (ks0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, cn.M(32.0f), 0);
            } else if (ks0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, ks0Var2, (byte) 25));
        }
        ws0 ws0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((ks0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (ws0Var.e != z) {
            ws0Var.e = z;
            ws0Var.invalidateSelf();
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
            if (((ks0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        js0 js0Var = this.t0;
        if (js0Var == null) {
            return;
        }
        if (this.i0) {
            js0Var.setArrow(cn.Y1(this.k0, cn.M(24.0f), cn.M(26.0f)));
        } else if (this.c > 0.5f) {
            js0Var.setArrow(cn.M(24.0f));
        } else {
            js0Var.setArrow(-1);
        }
    }

    public final void I() {
        xs0 xs0Var = this.r0;
        Rect rect = this.n;
        xs0Var.setInsets(rect);
        boolean z = this.i0;
        kz0 kz0Var = this.H;
        rz0 rz0Var = this.f;
        oz0 oz0Var = this.q0;
        if (z) {
            int i = (oz0Var == null || oz0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (oz0Var != null && oz0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = cn.M(46.0f);
            kz0Var.N(rect2, false);
            kz0Var.M(M, false);
            rz0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            kz0Var.N(new Rect(0, 0, 0, 0), false);
            kz0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            v01 v01Var = this.s;
            rz0Var.setPadding(i2, 0, i3, Math.max(i4, (v01Var != null ? v01Var.L : 0) + rect.bottom));
        }
        this.y.topMargin = cn.M(24.0f);
        boolean z2 = this.i0;
        int i5 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams = this.c0;
        layoutParams.leftMargin = i5;
        layoutParams.rightMargin = 0;
        int i6 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams2 = this.v0;
        layoutParams2.leftMargin = i6;
        layoutParams2.rightMargin = !z2 ? 0 : rect.right;
        boolean z3 = this.m0;
        jz0 jz0Var = this.x;
        if (!z3) {
            jz0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                jz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                jz0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f));
            }
            jz0Var.setSwipeOffsetAnimationDisallowed(false);
            jz0Var.c();
            jz0Var.invalidate();
            jz0Var.requestLayout();
        }
        if (jz0Var != null) {
            jz0Var.setFullSize(p());
        }
        oz0Var.requestLayout();
        rz0Var.requestLayout();
        xs0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !cn.S1() && or2.h(l8c.v0(null, l8c.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            rz0 rz0Var = this.f;
            int systemUiVisibility = rz0Var.getSystemUiVisibility();
            rz0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        hy0 webView;
        kz0 kz0Var = this.H;
        if (kz0Var == null || (webView = kz0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.U.getColor());
    }

    public final void L() {
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = Build.VERSION.SDK_INT <= 28 ? 1024 : 512;
            boolean z = this.i0;
            rz0 rz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                oz0 oz0Var = this.q0;
                if ((oz0Var == null || oz0Var.getTotalHeight() <= 0) && !rz0Var.b0) {
                    rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // a11
    public final void a(boolean z) {
        m(false);
    }

    @Override // a11
    public final u01 c() {
        u01 u01Var = new u01();
        u01Var.q = this.V;
        u01Var.p = this.z0;
        u01Var.n = this.Z;
        u01Var.o = this.a0;
        u01Var.r = this.U.getColor();
        u01Var.a = this.A0;
        kz0 kz0Var = this.H;
        u01Var.t = kz0Var != null && kz0Var.R;
        u01Var.D = l8c.I.o();
        u01Var.x = kz0Var != null ? kz0Var.getUrlLoaded() : null;
        u01Var.e = kz0Var != null && kz0Var.x0;
        u01Var.f = kz0Var != null ? kz0Var.getTrustedOrigin() : null;
        jz0 jz0Var = this.x;
        u01Var.j = (jz0Var != null && jz0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        u01Var.z = this.i0;
        u01Var.A = this.j0;
        Boolean bool = this.E0;
        u01Var.B = bool == null ? this.D0 : bool.booleanValue();
        u01Var.k = jz0Var != null ? jz0Var.getOffsetY() : Float.MAX_VALUE;
        u01Var.C = this.F0;
        u01Var.u = this.B0;
        u01Var.y = this.w0;
        u01Var.v = this.g0;
        u01Var.l = jz0Var == null || jz0Var.Q;
        u01Var.w = this.q0.e;
        u01Var.s = this.W;
        tu0 tu0Var = this.G0;
        if (tu0Var != null) {
            tu0Var.b();
        }
        u01Var.K = this.G0;
        hy0 webView = kz0Var != null ? kz0Var.getWebView() : null;
        if (webView != null) {
            kz0Var.J();
            u01Var.b = webView;
            u01Var.d = kz0Var.getBotProxy();
            u01Var.g = webView.getWidth();
            u01Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        u01Var.G = z;
        if (z) {
            u01Var.H = this.b1;
        }
        u01Var.L = this.H0;
        this.I0 = u01Var;
        return u01Var;
    }

    @Override // a11
    public final b11 d() {
        return this.f;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != j38.w4) {
            if (i == j38.Q3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(l8c.u0(l8c.X5, this.J), j38.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // a11
    public final int e(int i) {
        return or2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = l8c.I.o();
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

    public final void h() {
        LaunchActivity launchActivity;
        if (!this.U0 && (launchActivity = LaunchActivity.O1) != null) {
            launchActivity.H(true, true, true);
        }
        rz0 rz0Var = this.f;
        if (rz0Var != null) {
            rz0Var.invalidate();
        }
    }

    @Override // a11
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            cy cyVar = new cy(getContext());
            this.c1 = cyVar;
            this.x.addView(cyVar, mgf.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new wy0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cn.X3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // a11
    public final boolean k(o01 o01Var) {
        return false;
    }

    public final void m(boolean z) {
        LaunchActivity launchActivity;
        if (this.h0) {
            return;
        }
        byte b = 0;
        if (this.P0 != null) {
            z = false;
        }
        this.h0 = true;
        E(false);
        cn.r(this.y0);
        j38.f(this.L).n(this, j38.B1);
        j38.f(this.L).n(this, j38.Q3);
        j38.e().n(this, j38.w4);
        if (z && ((launchActivity = LaunchActivity.O1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            g9b g9bVar = this.d;
            if (g9bVar != null) {
                g9bVar.m.i = 0.0d;
                g9bVar.h();
            }
            LaunchActivity.O1.A0.b(this);
        } else {
            oz0 oz0Var = this.q0;
            if (oz0Var != null) {
                oz0Var.animate().translationY(oz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(m93.h).start();
            }
            this.H.f();
            jz0 jz0Var = this.x;
            int height = jz0Var.getHeight() + (oz0Var != null ? oz0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            jz0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? cn.M(200.0f) : 0), true, new ry0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.O1;
        }
        return ownerActivity == null ? cn.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        ind indVar = this.A0;
        return indVar != null && indVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            g9b g9bVar = new g9b(this, f1);
            h9b h9bVar = new h9b();
            h9bVar.b(1200.0f);
            h9bVar.a(1.0f);
            g9bVar.m = h9bVar;
            this.d = g9bVar;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.x0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else {
            if (this.H.A()) {
                return;
            }
            m(true);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        oz0 oz0Var;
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
        if (this.i0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        rz0 rz0Var = this.f;
        rz0Var.setFitsSystemWindows(true);
        rz0Var.setSystemUiVisibility(1792);
        rz0Var.setOnApplyWindowInsetsListener(new zy0(this, (byte) 0));
        if (!this.i0 || ((oz0Var = this.q0) != null && oz0Var.getTotalHeight() > 0)) {
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() & (-3));
        } else {
            rz0Var.setSystemUiVisibility(rz0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            cn.m3(this, or2.h(this.W) >= 0.7210000157356262d);
        }
        j38.e().b(this, j38.w4);
        j38.f(this.L).b(this, j38.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        g9b g9bVar = this.d;
        if (g9bVar != null) {
            g9bVar.d();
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
            ((LaunchActivity) context).D0.add(this.x0);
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
            ((LaunchActivity) context).D0.remove(this.x0);
        }
    }

    public final boolean p() {
        if (this.i0) {
            return true;
        }
        Boolean bool = this.E0;
        return bool == null ? this.D0 : bool.booleanValue();
    }

    public final /* synthetic */ void q() {
        if (this.U0) {
            return;
        }
        super.dismiss();
        this.U0 = true;
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        oqd oqdVar = rqd.h(view, windowInsets).a;
        b36 f = oqdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        b36 f2 = oqdVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = cn.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = cn.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = oqdVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= cn.M(20.0f)) {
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

    @Override // a11
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.E0 = null;
            TLObject tLObject = this.A0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.O = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.E0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.j0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.J0) {
                x57 e0 = x57.e0(this.L);
                long j = this.A0.c;
                TLRPC.User a2 = e0.getMessagesController().a2(Long.valueOf(j));
                if (a2 != null && a2.bot) {
                    int max2 = e0.getUserConfig().K != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().K) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= e0.p1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) e0.p1.get(i);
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
                        e0.p1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(max2 / e0.getMessagesController().X2) + tL_topPeer.rating;
                    Collections.sort(e0.p1, new jm6((byte) 6));
                    if (e0.p1.size() > 20) {
                        rl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new l47(e0, j, 2, tL_topPeer.rating));
                    e0.getNotificationCenter().k(j38.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cn.h3(this.y0, max);
            jz0 jz0Var = this.x;
            if (jz0Var != null) {
                jz0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            E(true);
            rz0 rz0Var = this.f;
            rz0Var.setAlpha(0.0f);
            rz0Var.addOnLayoutChangeListener(new ez0(this, (byte) 0));
            super.show();
            this.U0 = false;
            e1.add(this);
        }
    }

    public final void t(boolean z) {
        if (this.H0 == z) {
            return;
        }
        this.H0 = z;
        if (this.d1) {
            int i = g1;
            if (z) {
                g1 = i + 1;
            } else {
                g1 = i - 1;
            }
        }
        if (g1 > 0) {
            cn.h2(n());
        } else {
            cn.O3(n());
        }
    }

    public final boolean v() {
        if (!this.w0) {
            m(false);
            return true;
        }
        TLRPC.User a2 = pq7.v1(this.L).a2(Long.valueOf(this.M));
        String m = a2 != null ? j03.m(0, a2.first_name, a2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ef efVar = alertDialog$Builder.a;
        efVar.V = m;
        efVar.X = xo6.M0(2131752860, null);
        alertDialog$Builder.j(xo6.M0(2131752859, null), new sy0(this));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        efVar.show();
        ((TextView) efVar.d(-1)).setTextColor(l8c.u0(l8c.k7, this.J));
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
        TLRPC.User a2 = pq7.v1(this.L).a2(Long.valueOf(this.M));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = x57.e0(this.L).b.bots;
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
            if (tL_attachMenuBot.bot_id == this.M) {
                break;
            }
        }
        g76 g76Var = this.S0;
        if (g76Var != null) {
            g76Var.v();
        }
        g76 J = g76.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = ls0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            g76 M = J.M();
            M.b(R.drawable.msg_arrow_back, xo6.M0(2131753710, null), new yq1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                ks0 ks0Var = (ks0) obj;
                String str = ks0Var.c;
                wd wdVar = new wd(b2);
                h8c h8cVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(l8c.y8, l8c.z8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, l8c.y8);
                        }
                        c8Var.setOnClickListener(new jq1(M, wdVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(cn.M(i3));
                            M.r(c8Var, mgf.o(M.j0, -2));
                        } else {
                            M.r(c8Var, mgf.o(-1, -2));
                        }
                    } else {
                        intValue = l8c.u0(l8c.y8, h8cVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : l8c.u0(l8c.z8, h8cVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new jq1(M, wdVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(ks0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.j0 = cn.M(180.0f);
            J.b(R.drawable.menu_download_round, xo6.M0(2131753049, null), new u30(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, xo6.M0(2131752855, null), new ry0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, xo6.M0(2131752840, null), new ry0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, xo6.M0(2131752854, null), new gwc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, xo6.M0(2131754383, null), new ry0(this, (byte) 11), this.P0 == null && a2 != null && a2.bot_has_main_app);
        J.l(R.drawable.menu_intro, xo6.M0(2131752837, null), new ry0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, xo6.M0(2131752853, null), new ry0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, xo6.M0(2131752858, null), new ry0(this, (byte) 14), this.P0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.V != l8c.v0(null, l8c.X5, false)) {
            int i6 = cn.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = cn.B(i6) >= 0.721f ? -16777216 : i;
            int q1 = l8c.q1(0.85f, i7);
            int q12 = l8c.q1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof c8) {
                    c8 c8Var2 = (c8) z;
                    c8Var2.d(i7, q1);
                    c8Var2.setSelectorColor(q12);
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

    public final void x(e eVar, ind indVar) {
        TLRPC.User a2;
        CharSequence charSequence;
        TLRPC.User user;
        s6 s6Var;
        pz0 pz0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer q1;
        TLRPC.InputPeer m1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.A0 = indVar;
        int i = indVar.a;
        this.L = i;
        this.N = indVar.b;
        this.M = indVar.c;
        this.P = indVar.h;
        this.Q = indVar.i;
        String str = indVar.e;
        this.R = str;
        boolean z3 = indVar.g == 6;
        if (z3) {
            a2 = null;
            charSequence = str;
        } else {
            a2 = pq7.v1(i).a2(Long.valueOf(this.M));
            charSequence = uwc.r(a2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            charSequence = u24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        pz0 pz0Var2 = this.b0;
        pz0Var2.setTitle(charSequence);
        TLRPC.UserFull b2 = z3 ? null : pq7.v1(this.L).b2(this.M);
        byte b = 2;
        h8c h8cVar = this.J;
        if ((a2 != null && a2.verified) || (b2 != null && (user = b2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            n9c.x(pz0Var2.getTitleTextView(), this.Q0, l8c.xi, h8cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(j38.d4);
            pz0Var2.getTitleTextView().setDrawablePadding(cn.M(2.0f));
            pz0Var2.getTitleTextView().i(new vs5(this, b));
        }
        xs0 xs0Var = this.r0;
        if (xs0Var != null) {
            String r = z3 ? indVar.e : uwc.r(a2);
            boolean z4 = a2 != null && a2.verified;
            xs0Var.a0 = new z4c(r, 13.0f, cn.o());
            if (z4) {
                xs0Var.b0 = xs0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                xs0Var.c0 = xs0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                xs0Var.b0 = null;
                xs0Var.c0 = null;
            }
        }
        s6 y = pz0Var2.y();
        y.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = x57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        pz0 pz0Var3 = pz0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = y;
                pz0Var = pz0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = y;
            pz0Var = pz0Var3;
            if (tL_attachMenuBot.bot_id == this.M) {
                break;
            }
            y = s6Var;
            pz0Var3 = pz0Var;
        }
        if (!this.J0 && !z3) {
            if (b2 != null) {
                TL_bots.BotInfo botInfo = b2.bot_info;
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
                pq7.v1(this.L).j3(a2, 0, true, new uy0(this, true ? 1 : 0));
            }
            if (indVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        ws0 ws0Var = new ws0(getContext());
        this.f0 = ws0Var;
        t7 c = s6Var2.c(0, ws0Var);
        this.e0 = c;
        c.setOnClickListener(new wy0(this, (byte) 1));
        pz0Var.setActionBarMenuOnItemClick(new cz0(this, (byte) 0));
        JSONObject u = u(h8cVar, false);
        kz0 kz0Var = this.H;
        kz0Var.setBotUser(a2);
        if (!z3) {
            kz0Var.p(this.L, this.M);
            TLRPC.User user2 = indVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                x57.e0(this.L);
                if (!x57.C0(x57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = pq7.v1(this.L).a2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        ok4.I(this.L);
                        if (!ok4.M(user2.photo.photo_small, null, true, true).exists()) {
                            x57.e0(this.L).o1(xz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (indVar.q != null) {
            s();
            return;
        }
        int i3 = indVar.g;
        int i4 = j38.B1;
        switch (i3) {
            case 0:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView.peer = pq7.v1(this.L).m1(this.N);
                tLMethod_messages_requestWebView.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestWebView.platform = "android";
                tLMethod_messages_requestWebView.compact = indVar.o;
                tLMethod_messages_requestWebView.fullscreen = indVar.p;
                String str2 = indVar.f;
                if (str2 != null) {
                    tLMethod_messages_requestWebView.url = str2;
                }
                if (this.P != 0) {
                    eqa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = pq7.v1(this.L).m1(this.Q);
                        tLMethod_messages_requestWebView.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = pq7.v1(this.L).m1(this.Q);
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView, new oy0(this, (byte) 4));
                j38.f(this.L).b(this, i4);
                break;
            case 1:
                TLMethod_messages_requestSimpleWebView tLMethod_messages_requestSimpleWebView = new TLMethod_messages_requestSimpleWebView();
                tLMethod_messages_requestSimpleWebView.from_switch_webview = (indVar.n & 1) != 0;
                tLMethod_messages_requestSimpleWebView.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestSimpleWebView.platform = "android";
                tLMethod_messages_requestSimpleWebView.from_side_menu = (indVar.n & 2) != 0;
                tLMethod_messages_requestSimpleWebView.compact = indVar.o;
                tLMethod_messages_requestSimpleWebView.fullscreen = indVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                }
                if (!TextUtils.isEmpty(indVar.f)) {
                    tLMethod_messages_requestSimpleWebView.url = indVar.f;
                }
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestSimpleWebView.start_param = indVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestSimpleWebView, new oy0(this, (byte) 3));
                break;
            case 2:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView2 = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView2.bot = pq7.v1(this.L).r1(this.M);
                tLMethod_messages_requestWebView2.peer = pq7.v1(this.L).m1(this.M);
                tLMethod_messages_requestWebView2.platform = "android";
                tLMethod_messages_requestWebView2.compact = indVar.o;
                tLMethod_messages_requestWebView2.fullscreen = indVar.p;
                tLMethod_messages_requestWebView2.url = indVar.f;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView2, new oy0(this, (byte) 2));
                j38.f(this.L).b(this, i4);
                break;
            case 3:
                TLMethod_messages_requestAppWebView tLMethod_messages_requestAppWebView = new TLMethod_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = indVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tLMethod_messages_requestAppWebView.app = tL_inputBotAppID;
                tLMethod_messages_requestAppWebView.write_allowed = indVar.k;
                tLMethod_messages_requestAppWebView.platform = "android";
                if (eVar instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar;
                    q1 = yx1Var.j() != null ? pq7.q1(yx1Var.j()) : pq7.o1(yx1Var.e);
                } else {
                    q1 = pq7.q1(indVar.m);
                }
                tLMethod_messages_requestAppWebView.peer = q1;
                tLMethod_messages_requestAppWebView.compact = indVar.o;
                tLMethod_messages_requestAppWebView.fullscreen = indVar.p;
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestAppWebView.start_param = indVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestAppWebView, new oy0(this, (byte) 5), 66);
                break;
            case 4:
                TLMethod_messages_requestMainWebView tLMethod_messages_requestMainWebView = new TLMethod_messages_requestMainWebView();
                tLMethod_messages_requestMainWebView.bot = pq7.v1(this.L).r1(indVar.c);
                tLMethod_messages_requestMainWebView.platform = "android";
                if (eVar instanceof yx1) {
                    yx1 yx1Var2 = (yx1) eVar;
                    m1 = yx1Var2.j() != null ? pq7.q1(yx1Var2.j()) : pq7.o1(yx1Var2.e);
                } else {
                    m1 = pq7.v1(this.L).m1(indVar.b);
                }
                tLMethod_messages_requestMainWebView.peer = m1;
                tLMethod_messages_requestMainWebView.compact = indVar.o;
                tLMethod_messages_requestMainWebView.fullscreen = indVar.p;
                if (!TextUtils.isEmpty(indVar.l)) {
                    tLMethod_messages_requestMainWebView.start_param = indVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestMainWebView, new oy0(this, (byte) 0), 66);
                break;
            case 5:
                TLMethod_messages_requestChatJoinWebView tLMethod_messages_requestChatJoinWebView = new TLMethod_messages_requestChatJoinWebView();
                tLMethod_messages_requestChatJoinWebView.platform = "android";
                tLMethod_messages_requestChatJoinWebView.query_id = indVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod_messages_requestChatJoinWebView, new oc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    kz0Var.q(this.L, indVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        l8c.a(0.35f, -0.1f, i);
        final ny0 ny0Var = new ny0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = ny0Var.a;
        h8c h8cVar = this.J;
        ny0Var.c(sparseIntArray, i3, h8cVar);
        this.Z = z;
        this.X = or2.h(i) < 0.7210000157356262d;
        ny0Var.c(ny0Var.b, this.Z ? i : 0, h8cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(m93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xy0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = or2.f(floatValue, i2, i);
                    sz0 sz0Var = sz0.this;
                    sz0Var.V = f;
                    sz0Var.h();
                    rz0 rz0Var = sz0Var.f;
                    rz0Var.invalidate();
                    pz0 pz0Var = sz0Var.b0;
                    pz0Var.setBackgroundColor(sz0Var.V);
                    ny0 ny0Var2 = ny0Var;
                    ny0Var2.b(pz0Var, floatValue);
                    sz0Var.a = ny0Var2.a(l8c.rj);
                    rz0Var.invalidate();
                }
            });
            duration.addListener(new iz0(this, i2, i, ny0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            rz0 rz0Var = this.f;
            rz0Var.invalidate();
            int i4 = this.V;
            pz0 pz0Var = this.b0;
            pz0Var.setBackgroundColor(i4);
            ny0Var.b(pz0Var, 1.0f);
            this.a = ny0Var.a(l8c.rj);
            rz0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.d1 == z) {
            return;
        }
        this.d1 = z;
        boolean z2 = this.H0;
        if (z) {
            if (z2) {
                g1++;
            }
        } else if (z2) {
            g1--;
        }
        if (g1 > 0) {
            cn.h2(n());
        } else {
            cn.O3(n());
        }
    }

    @Override // a11
    public final void b(boolean z) {
    }
}
