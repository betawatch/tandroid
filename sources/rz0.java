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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rz0 extends Dialog implements r28, z01 {
    public static final HashSet e1 = new HashSet();
    public static final n4b f1;
    public static int g1;
    public amd A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public su0 G0;
    public final jz0 H;
    public boolean H0;
    public final pz0 I;
    public t01 I0;
    public final z6c J;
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
    public k7c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public d76 S0;
    public final Paint T;
    public js0 T0;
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
    public final oz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public cy c1;
    public h8b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final qz0 f;
    public vs0 f0;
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
    public final nz0 q0;
    public int r;
    public final ws0 r0;
    public final u01 s;
    public u51 s0;
    public is0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final q01 w;
    public boolean w0;
    public final iz0 x;
    public final af8 x0;
    public final FrameLayout.LayoutParams y;
    public final qy0 y0;
    public int z0;

    static {
        n4b n4bVar = new n4b(new oo0((byte) 10), new oo0((byte) 11));
        n4bVar.c = 100.0f;
        f1 = n4bVar;
        g1 = 0;
    }

    public rz0(Context context, z6c z6cVar) {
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
        this.y0 = new qy0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = z6cVar;
        int v0 = d7c.v0(null, d7c.rj, false);
        this.b = v0;
        this.a = v0;
        iz0 iz0Var = new iz0(b, context, this);
        this.x = iz0Var;
        iz0Var.setAllowFullSizeSwipe(true);
        iz0Var.setShouldWaitWebViewScroll(true);
        int i = d7c.X5;
        jz0 jz0Var = new jz0(this, context, z6cVar, d7c.u0(i, z6cVar), (byte) 0);
        this.H = jz0Var;
        jz0Var.setOnVerifiedAge(this.P0);
        jz0Var.setDelegate(new mz0(this, context, z6cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cn.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = d7c.u0(i, z6cVar);
        int u0 = d7c.u0(d7c.U6, z6cVar);
        this.W = u0;
        cn.s3(this, u0, false, null);
        qz0 qz0Var = new qz0(this, context);
        this.f = qz0Var;
        qz0Var.setDelegate(new sy0(this, b));
        FrameLayout.LayoutParams e = eff.e(-1, -1, 49);
        this.y = e;
        qz0Var.addView(iz0Var, e);
        nz0 nz0Var = new nz0(this, getContext(), z6cVar);
        this.q0 = nz0Var;
        nz0Var.setOnButtonClickListener(new ty0(this, b));
        nz0Var.setOnResizeListener(new qy0(this, (byte) 3));
        qz0Var.addView(nz0Var, eff.e(-1, -2, 81));
        ws0 ws0Var = new ws0(getContext());
        this.r0 = ws0Var;
        ws0Var.setAlpha(0.0f);
        byte b3 = 8;
        ws0Var.setVisibility(8);
        boolean z = !cq7.w1(this.L).r4.U1.f && xwa.o() >= 2;
        this.j0 = z;
        ws0Var.setParentRenderNode(z ? iz0Var.getRenderNode() : null);
        qz0Var.addView(ws0Var, eff.e(-1, -1, v28.D1));
        ws0Var.setOnCloseClickListener(new qy0(this, (byte) 4));
        ws0Var.setOnCollapseClickListener(new qy0(this, (byte) 5));
        ws0Var.setOnMenuClickListener(new qy0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = eff.e(-1, v28.d3, 55);
        this.v0 = e2;
        qz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        oz0 oz0Var = new oz0(context, z6cVar);
        this.b0 = oz0Var;
        oz0Var.setBackgroundColor(0);
        oz0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        oz0Var.setActionBarMenuOnItemClick(new bz0(this, b2));
        oz0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = eff.e(-1, -2, 49);
        this.c0 = e3;
        qz0Var.addView(oz0Var, e3);
        pz0 pz0Var = new pz0(context, z6cVar);
        this.I = pz0Var;
        qz0Var.addView(pz0Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        jz0Var.setWebViewProgressListener(new gy(this, b2));
        iz0Var.addView(jz0Var, eff.c(-1.0f, -1));
        iz0Var.setScrollListener(new qy0(this, (byte) 7));
        iz0Var.setScrollEndListener(new qy0(this, b3));
        iz0Var.setDelegate(new ry0(this));
        iz0Var.setIsKeyboardVisible(new ry0(this));
        af8 af8Var = new af8(context);
        this.x0 = af8Var;
        qz0Var.addView(af8Var, eff.c(-1.0f, -1));
        setContentView(qz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        u01 P = launchActivity != null ? launchActivity.P() : null;
        this.s = P;
        if (P != null) {
            pu0 pu0Var = new pu0(qz0Var, (byte) 6);
            qy0 qy0Var = new qy0(this, (byte) 2);
            P.M.add(pu0Var);
            P.N.add(qy0Var);
            this.w = new q01(P);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(i).b.bots;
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
        String a0 = uo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = uo6.M0(2131752944, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(a0);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new bh(i, j, tL_attachMenuBot, runnable));
        k09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(z6c z6cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = d7c.s(-16777216, d7c.u0(d7c.b5, z6cVar));
            dxc dxcVar = new dxc() { // from class: uy0
                @Override // dxc
                public final Object a(Object obj) {
                    int s2 = d7c.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", dxcVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.X5, z6cVar))));
            int i = d7c.U6;
            jSONObject.put("secondary_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(i, z6cVar))));
            jSONObject.put("text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.A6, z6cVar))));
            jSONObject.put("hint_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.B6, z6cVar))));
            jSONObject.put("link_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.D6, z6cVar))));
            jSONObject.put("button_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.xi, z6cVar))));
            jSONObject.put("button_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.Bi, z6cVar))));
            jSONObject.put("header_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.m8, z6cVar))));
            jSONObject.put("accent_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.k6, z6cVar))));
            jSONObject.put("section_header_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.F6, z6cVar))));
            jSONObject.put("subtitle_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.t6, z6cVar))));
            jSONObject.put("destructive_text_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.j7, z6cVar))));
            jSONObject.put("section_separator_color", dxcVar.a(Integer.valueOf(d7c.u0(d7c.X6, z6cVar))));
            jSONObject.put("bottom_bar_bg_color", dxcVar.a(Integer.valueOf(d7c.u0(i, z6cVar))));
            return jSONObject;
        } catch (Exception e) {
            rk4.g(e, true);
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
            duration.setInterpolator(k93.f);
            this.X0.addUpdateListener(new oy0(this, color, i, b));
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
            iz0 iz0Var = this.x;
            if (iz0Var != null) {
                iz0Var.setFullSize(p());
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
        this.j0 = z3 && !cq7.w1(this.L).r4.U1.f && xwa.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ws0 ws0Var = this.r0;
        if (ws0Var != null) {
            h00 h00Var = ws0Var.e0;
            cn.r(h00Var);
            ws0Var.Q = z;
            if (!z2) {
                ws0Var.R.g(z, true);
            }
            ws0Var.invalidate();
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
        iz0 iz0Var = this.x;
        h8b h8bVar = iz0Var.w;
        if (h8bVar != null) {
            h8bVar.d();
        }
        h8b h8bVar2 = iz0Var.K;
        if (h8bVar2 != null) {
            h8bVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        iz0 iz0Var2 = this.x;
        if (z) {
            iz0Var2.setTopActionBarOffsetY(-cn.M(24.0f));
        } else {
            iz0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cn.M(24.0f));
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
        ofFloat.addUpdateListener(new ez0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new fz0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(k93.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        nz0 nz0Var = this.q0;
        Paint paint = nz0Var.a;
        nz0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new oy0(this, i2, i, b2));
            duration.addListener(new gz0(this, i2, i, b));
            duration.start();
        } else {
            nz0Var.d.a(i, true);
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
        this.W0.addUpdateListener(new py0(this, (byte) 0));
        this.W0.setInterpolator(k93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = d7c.A6;
            z6c z6cVar = this.J;
            int u0 = d7c.u0(i, z6cVar);
            oz0 oz0Var = this.b0;
            oz0Var.setTitleColor(u0);
            oz0Var.M(d7c.u0(i, z6cVar), false);
            oz0Var.L(d7c.u0(d7c.o8, z6cVar), false);
            oz0Var.N(d7c.u0(d7c.A8, z6cVar), false);
            oz0Var.O(d7c.u0(d7c.y8, z6cVar), false, false);
            oz0Var.O(d7c.u0(d7c.z8, z6cVar), true, false);
            oz0Var.P(d7c.u0(d7c.C5, z6cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        u51 u51Var;
        boolean z;
        ks0 c = ks0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        js0 js0Var = c.f;
        boolean z2 = true;
        if (js0Var == null) {
            u51 u51Var2 = this.s0;
            if (u51Var2 != null) {
                u51Var2.b();
                this.s0 = null;
            }
        } else if ((!js0Var.c() || js0Var.l) && !js0Var.k) {
            is0 is0Var = this.t0;
            if (is0Var != null) {
                this.T0 = js0Var;
                if (is0Var.g(js0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != js0Var && (u51Var = this.s0) != null) {
                u51Var.b();
                this.s0 = null;
            }
            u51 u51Var3 = this.s0;
            if (u51Var3 == null || !u51Var3.m) {
                this.T0 = js0Var;
                is0 is0Var2 = new is0(getContext(), this.J);
                this.t0 = is0Var2;
                u51 f = u51.f(this.u0, is0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(js0Var)) {
                this.s0 = null;
            }
            js0Var.k = false;
            js0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            js0 js0Var2 = (js0) entry.getKey();
            c8Var.setText(js0Var2.c);
            if (js0Var2.c()) {
                Pair b = js0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false) + " / " + cn.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cn.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(cn.j0(js0Var2.g, false, false));
            }
            if (js0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, cn.M(32.0f), 0);
            } else if (js0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, js0Var2, (byte) 25));
        }
        vs0 vs0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((js0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (vs0Var.e != z) {
            vs0Var.e = z;
            vs0Var.invalidateSelf();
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
            if (((js0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        is0 is0Var = this.t0;
        if (is0Var == null) {
            return;
        }
        if (this.i0) {
            is0Var.setArrow(cn.Y1(this.k0, cn.M(24.0f), cn.M(26.0f)));
        } else if (this.c > 0.5f) {
            is0Var.setArrow(cn.M(24.0f));
        } else {
            is0Var.setArrow(-1);
        }
    }

    public final void I() {
        ws0 ws0Var = this.r0;
        Rect rect = this.n;
        ws0Var.setInsets(rect);
        boolean z = this.i0;
        jz0 jz0Var = this.H;
        qz0 qz0Var = this.f;
        nz0 nz0Var = this.q0;
        if (z) {
            int i = (nz0Var == null || nz0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (nz0Var != null && nz0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = cn.M(46.0f);
            jz0Var.N(rect2, false);
            jz0Var.M(M, false);
            qz0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            jz0Var.N(new Rect(0, 0, 0, 0), false);
            jz0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            u01 u01Var = this.s;
            qz0Var.setPadding(i2, 0, i3, Math.max(i4, (u01Var != null ? u01Var.L : 0) + rect.bottom));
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
        iz0 iz0Var = this.x;
        if (!z3) {
            iz0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                iz0Var.setTopActionBarOffsetY(-cn.M(24.0f));
            } else {
                iz0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cn.m) - cn.M(24.0f));
            }
            iz0Var.setSwipeOffsetAnimationDisallowed(false);
            iz0Var.c();
            iz0Var.invalidate();
            iz0Var.requestLayout();
        }
        if (iz0Var != null) {
            iz0Var.setFullSize(p());
        }
        nz0Var.requestLayout();
        qz0Var.requestLayout();
        ws0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !cn.S1() && mr2.h(d7c.v0(null, d7c.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            qz0 qz0Var = this.f;
            int systemUiVisibility = qz0Var.getSystemUiVisibility();
            qz0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        gy0 webView;
        jz0 jz0Var = this.H;
        if (jz0Var == null || (webView = jz0Var.getWebView()) == null) {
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
            qz0 qz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                nz0 nz0Var = this.q0;
                if ((nz0Var == null || nz0Var.getTotalHeight() <= 0) && !qz0Var.b0) {
                    qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // z01
    public final void a(boolean z) {
        m(false);
    }

    @Override // z01
    public final t01 c() {
        t01 t01Var = new t01();
        t01Var.q = this.V;
        t01Var.p = this.z0;
        t01Var.n = this.Z;
        t01Var.o = this.a0;
        t01Var.r = this.U.getColor();
        t01Var.a = this.A0;
        jz0 jz0Var = this.H;
        t01Var.t = jz0Var != null && jz0Var.R;
        t01Var.D = d7c.I.o();
        t01Var.x = jz0Var != null ? jz0Var.getUrlLoaded() : null;
        t01Var.e = jz0Var != null && jz0Var.x0;
        t01Var.f = jz0Var != null ? jz0Var.getTrustedOrigin() : null;
        iz0 iz0Var = this.x;
        t01Var.j = (iz0Var != null && iz0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        t01Var.z = this.i0;
        t01Var.A = this.j0;
        Boolean bool = this.E0;
        t01Var.B = bool == null ? this.D0 : bool.booleanValue();
        t01Var.k = iz0Var != null ? iz0Var.getOffsetY() : Float.MAX_VALUE;
        t01Var.C = this.F0;
        t01Var.u = this.B0;
        t01Var.y = this.w0;
        t01Var.v = this.g0;
        t01Var.l = iz0Var == null || iz0Var.Q;
        t01Var.w = this.q0.e;
        t01Var.s = this.W;
        su0 su0Var = this.G0;
        if (su0Var != null) {
            su0Var.b();
        }
        t01Var.K = this.G0;
        gy0 webView = jz0Var != null ? jz0Var.getWebView() : null;
        if (webView != null) {
            jz0Var.J();
            t01Var.b = webView;
            t01Var.d = jz0Var.getBotProxy();
            t01Var.g = webView.getWidth();
            t01Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        t01Var.G = z;
        if (z) {
            t01Var.H = this.b1;
        }
        t01Var.L = this.H0;
        this.I0 = t01Var;
        return t01Var;
    }

    @Override // z01
    public final a11 d() {
        return this.f;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != v28.w4) {
            if (i == v28.Q3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(d7c.u0(d7c.X5, this.J), v28.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // z01
    public final int e(int i) {
        return mr2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = d7c.I.o();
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
        if (!this.U0 && (launchActivity = LaunchActivity.N1) != null) {
            launchActivity.H(true, true, true);
        }
        qz0 qz0Var = this.f;
        if (qz0Var != null) {
            qz0Var.invalidate();
        }
    }

    @Override // z01
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            cy cyVar = new cy(getContext());
            this.c1 = cyVar;
            this.x.addView(cyVar, eff.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new vy0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cn.X3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // z01
    public final boolean k(n01 n01Var) {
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
        v28.f(this.L).n(this, v28.B1);
        v28.f(this.L).n(this, v28.Q3);
        v28.e().n(this, v28.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            h8b h8bVar = this.d;
            if (h8bVar != null) {
                h8bVar.m.i = 0.0d;
                h8bVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            nz0 nz0Var = this.q0;
            if (nz0Var != null) {
                nz0Var.animate().translationY(nz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(k93.h).start();
            }
            this.H.f();
            iz0 iz0Var = this.x;
            int height = iz0Var.getHeight() + (nz0Var != null ? nz0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            iz0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? cn.M(200.0f) : 0), true, new qy0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        return ownerActivity == null ? cn.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        amd amdVar = this.A0;
        return amdVar != null && amdVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            h8b h8bVar = new h8b(this, f1);
            i8b i8bVar = new i8b();
            i8bVar.b(1200.0f);
            i8bVar.a(1.0f);
            h8bVar.m = i8bVar;
            this.d = h8bVar;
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
        nz0 nz0Var;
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
        qz0 qz0Var = this.f;
        qz0Var.setFitsSystemWindows(true);
        qz0Var.setSystemUiVisibility(1792);
        qz0Var.setOnApplyWindowInsetsListener(new yy0(this, (byte) 0));
        if (!this.i0 || ((nz0Var = this.q0) != null && nz0Var.getTotalHeight() > 0)) {
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() & (-3));
        } else {
            qz0Var.setSystemUiVisibility(qz0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            cn.m3(this, mr2.h(this.W) >= 0.7210000157356262d);
        }
        v28.e().b(this, v28.w4);
        v28.f(this.L).b(this, v28.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        h8b h8bVar = this.d;
        if (h8bVar != null) {
            h8bVar.d();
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
        fpd fpdVar = ipd.h(view, windowInsets).a;
        x26 f = fpdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        x26 f2 = fpdVar.f(647);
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
        int i3 = fpdVar.f(8).d;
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

    @Override // z01
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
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
                i57 e0 = i57.e0(this.L);
                long j = this.A0.c;
                TLRPC.User b2 = e0.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null && b2.bot) {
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
                    Collections.sort(e0.p1, new gm6((byte) 6));
                    if (e0.p1.size() > 20) {
                        pl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new x37(e0, j, 2, tL_topPeer.rating));
                    e0.getNotificationCenter().k(v28.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cn.h3(this.y0, max);
            iz0 iz0Var = this.x;
            if (iz0Var != null) {
                iz0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cn.O1(getContext())) {
            E(true);
            qz0 qz0Var = this.f;
            qz0Var.setAlpha(0.0f);
            qz0Var.addOnLayoutChangeListener(new dz0(this, (byte) 0));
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
        TLRPC.User b2 = cq7.w1(this.L).b2(Long.valueOf(this.M));
        String m = b2 != null ? h03.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ef efVar = alertDialog$Builder.a;
        efVar.V = m;
        efVar.X = uo6.M0(2131752860, null);
        alertDialog$Builder.j(uo6.M0(2131752859, null), new ry0(this));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        efVar.show();
        ((TextView) efVar.d(-1)).setTextColor(d7c.u0(d7c.k7, this.J));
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
        TLRPC.User b2 = cq7.w1(this.L).b2(Long.valueOf(this.M));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = i57.e0(this.L).b.bots;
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
        d76 d76Var = this.S0;
        if (d76Var != null) {
            d76Var.v();
        }
        d76 J = d76.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = ks0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b3 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            d76 M = J.M();
            M.b(R.drawable.msg_arrow_back, uo6.M0(2131753710, null), new wq1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                js0 js0Var = (js0) obj;
                String str = js0Var.c;
                wd wdVar = new wd(b3);
                z6c z6cVar = M.d;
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
                        c8Var.c(d7c.y8, d7c.z8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, d7c.y8);
                        }
                        c8Var.setOnClickListener(new hq1(M, wdVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(cn.M(i3));
                            M.r(c8Var, eff.o(M.j0, -2));
                        } else {
                            M.r(c8Var, eff.o(-1, -2));
                        }
                    } else {
                        intValue = d7c.u0(d7c.y8, z6cVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(d7c.z8, z6cVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new hq1(M, wdVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(js0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b3 = 10;
            }
            i = -1;
            G();
            M.j0 = cn.M(180.0f);
            J.b(R.drawable.menu_download_round, uo6.M0(2131753049, null), new u30(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, uo6.M0(2131752855, null), new qy0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, uo6.M0(2131752840, null), new qy0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, uo6.M0(2131752854, null), new xuc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, uo6.M0(2131754383, null), new qy0(this, (byte) 11), this.P0 == null && b2 != null && b2.bot_has_main_app);
        J.l(R.drawable.menu_intro, uo6.M0(2131752837, null), new qy0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, uo6.M0(2131752853, null), new qy0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, uo6.M0(2131752858, null), new qy0(this, (byte) 14), this.P0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.V != d7c.v0(null, d7c.X5, false)) {
            int i6 = cn.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = cn.B(i6) >= 0.721f ? -16777216 : i;
            int q1 = d7c.q1(0.85f, i7);
            int q12 = d7c.q1(0.1f, i7);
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

    public final void x(e eVar, amd amdVar) {
        TLRPC.User b2;
        CharSequence charSequence;
        TLRPC.User user;
        s6 s6Var;
        oz0 oz0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer r1;
        TLRPC.InputPeer n1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.A0 = amdVar;
        int i = amdVar.a;
        this.L = i;
        this.N = amdVar.b;
        this.M = amdVar.c;
        this.P = amdVar.h;
        this.Q = amdVar.i;
        String str = amdVar.e;
        this.R = str;
        boolean z3 = amdVar.g == 6;
        if (z3) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = cq7.w1(i).b2(Long.valueOf(this.M));
            charSequence = lvc.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cn.M(20.0f));
            charSequence = s24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        oz0 oz0Var2 = this.b0;
        oz0Var2.setTitle(charSequence);
        TLRPC.UserFull c2 = z3 ? null : cq7.w1(this.L).c2(this.M);
        byte b = 2;
        z6c z6cVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (user = c2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            f8c.x(oz0Var2.getTitleTextView(), this.Q0, d7c.xi, z6cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(v28.d4);
            oz0Var2.getTitleTextView().setDrawablePadding(cn.M(2.0f));
            oz0Var2.getTitleTextView().i(new rs5(this, b));
        }
        ws0 ws0Var = this.r0;
        if (ws0Var != null) {
            String r = z3 ? amdVar.e : lvc.r(b2);
            boolean z4 = b2 != null && b2.verified;
            ws0Var.a0 = new t3c(r, 13.0f, cn.o());
            if (z4) {
                ws0Var.b0 = ws0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                ws0Var.c0 = ws0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                ws0Var.b0 = null;
                ws0Var.c0 = null;
            }
        }
        s6 z5 = oz0Var2.z();
        z5.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = i57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        oz0 oz0Var3 = oz0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = z5;
                oz0Var = oz0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = z5;
            oz0Var = oz0Var3;
            if (tL_attachMenuBot.bot_id == this.M) {
                break;
            }
            z5 = s6Var;
            oz0Var3 = oz0Var;
        }
        if (!this.J0 && !z3) {
            if (c2 != null) {
                TL_bots.BotInfo botInfo = c2.bot_info;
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
                cq7.w1(this.L).k3(b2, 0, true, new ty0(this, true ? 1 : 0));
            }
            if (amdVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        vs0 vs0Var = new vs0(getContext());
        this.f0 = vs0Var;
        t7 c = s6Var2.c(0, vs0Var);
        this.e0 = c;
        c.setOnClickListener(new vy0(this, (byte) 1));
        oz0Var.setActionBarMenuOnItemClick(new bz0(this, (byte) 0));
        JSONObject u = u(z6cVar, false);
        jz0 jz0Var = this.H;
        jz0Var.setBotUser(b2);
        if (!z3) {
            jz0Var.p(this.L, this.M);
            TLRPC.User user2 = amdVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                i57.e0(this.L);
                if (!i57.C0(i57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = cq7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        mk4.I(this.L);
                        if (!mk4.M(user2.photo.photo_small, null, true, true).exists()) {
                            i57.e0(this.L).o1(tz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (amdVar.q != null) {
            s();
            return;
        }
        int i3 = amdVar.g;
        int i4 = v28.B1;
        switch (i3) {
            case 0:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView.peer = cq7.w1(this.L).n1(this.N);
                tLMethod_messages_requestWebView.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestWebView.platform = "android";
                tLMethod_messages_requestWebView.compact = amdVar.o;
                tLMethod_messages_requestWebView.fullscreen = amdVar.p;
                String str2 = amdVar.f;
                if (str2 != null) {
                    tLMethod_messages_requestWebView.url = str2;
                }
                if (this.P != 0) {
                    epa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = cq7.w1(this.L).n1(this.Q);
                        tLMethod_messages_requestWebView.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tLMethod_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = cq7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView, new ny0(this, (byte) 4));
                v28.f(this.L).b(this, i4);
                break;
            case 1:
                TLMethod_messages_requestSimpleWebView tLMethod_messages_requestSimpleWebView = new TLMethod_messages_requestSimpleWebView();
                tLMethod_messages_requestSimpleWebView.from_switch_webview = (amdVar.n & 1) != 0;
                tLMethod_messages_requestSimpleWebView.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestSimpleWebView.platform = "android";
                tLMethod_messages_requestSimpleWebView.from_side_menu = (amdVar.n & 2) != 0;
                tLMethod_messages_requestSimpleWebView.compact = amdVar.o;
                tLMethod_messages_requestSimpleWebView.fullscreen = amdVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                }
                if (!TextUtils.isEmpty(amdVar.f)) {
                    tLMethod_messages_requestSimpleWebView.url = amdVar.f;
                }
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestSimpleWebView.start_param = amdVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestSimpleWebView, new ny0(this, (byte) 3));
                break;
            case 2:
                TLMethod_messages_requestWebView tLMethod_messages_requestWebView2 = new TLMethod_messages_requestWebView();
                tLMethod_messages_requestWebView2.bot = cq7.w1(this.L).s1(this.M);
                tLMethod_messages_requestWebView2.peer = cq7.w1(this.L).n1(this.M);
                tLMethod_messages_requestWebView2.platform = "android";
                tLMethod_messages_requestWebView2.compact = amdVar.o;
                tLMethod_messages_requestWebView2.fullscreen = amdVar.p;
                tLMethod_messages_requestWebView2.url = amdVar.f;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestWebView2, new ny0(this, (byte) 2));
                v28.f(this.L).b(this, i4);
                break;
            case 3:
                TLMethod_messages_requestAppWebView tLMethod_messages_requestAppWebView = new TLMethod_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = amdVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tLMethod_messages_requestAppWebView.app = tL_inputBotAppID;
                tLMethod_messages_requestAppWebView.write_allowed = amdVar.k;
                tLMethod_messages_requestAppWebView.platform = "android";
                if (eVar instanceof wx1) {
                    wx1 wx1Var = (wx1) eVar;
                    r1 = wx1Var.j() != null ? cq7.r1(wx1Var.j()) : cq7.p1(wx1Var.e);
                } else {
                    r1 = cq7.r1(amdVar.m);
                }
                tLMethod_messages_requestAppWebView.peer = r1;
                tLMethod_messages_requestAppWebView.compact = amdVar.o;
                tLMethod_messages_requestAppWebView.fullscreen = amdVar.p;
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestAppWebView.start_param = amdVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestAppWebView, new ny0(this, (byte) 5), 66);
                break;
            case 4:
                TLMethod_messages_requestMainWebView tLMethod_messages_requestMainWebView = new TLMethod_messages_requestMainWebView();
                tLMethod_messages_requestMainWebView.bot = cq7.w1(this.L).s1(amdVar.c);
                tLMethod_messages_requestMainWebView.platform = "android";
                if (eVar instanceof wx1) {
                    wx1 wx1Var2 = (wx1) eVar;
                    n1 = wx1Var2.j() != null ? cq7.r1(wx1Var2.j()) : cq7.p1(wx1Var2.e);
                } else {
                    n1 = cq7.w1(this.L).n1(amdVar.b);
                }
                tLMethod_messages_requestMainWebView.peer = n1;
                tLMethod_messages_requestMainWebView.compact = amdVar.o;
                tLMethod_messages_requestMainWebView.fullscreen = amdVar.p;
                if (!TextUtils.isEmpty(amdVar.l)) {
                    tLMethod_messages_requestMainWebView.start_param = amdVar.l;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tLMethod_messages_requestMainWebView, new ny0(this, (byte) 0), 66);
                break;
            case 5:
                TLMethod_messages_requestChatJoinWebView tLMethod_messages_requestChatJoinWebView = new TLMethod_messages_requestChatJoinWebView();
                tLMethod_messages_requestChatJoinWebView.platform = "android";
                tLMethod_messages_requestChatJoinWebView.query_id = amdVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tLMethod_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tLMethod_messages_requestChatJoinWebView, new oc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    jz0Var.q(this.L, amdVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        d7c.a(0.35f, -0.1f, i);
        final my0 my0Var = new my0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = my0Var.a;
        z6c z6cVar = this.J;
        my0Var.c(sparseIntArray, i3, z6cVar);
        this.Z = z;
        this.X = mr2.h(i) < 0.7210000157356262d;
        my0Var.c(my0Var.b, this.Z ? i : 0, z6cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wy0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = mr2.f(floatValue, i2, i);
                    rz0 rz0Var = rz0.this;
                    rz0Var.V = f;
                    rz0Var.h();
                    qz0 qz0Var = rz0Var.f;
                    qz0Var.invalidate();
                    oz0 oz0Var = rz0Var.b0;
                    oz0Var.setBackgroundColor(rz0Var.V);
                    my0 my0Var2 = my0Var;
                    my0Var2.b(oz0Var, floatValue);
                    rz0Var.a = my0Var2.a(d7c.rj);
                    qz0Var.invalidate();
                }
            });
            duration.addListener(new hz0(this, i2, i, my0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            qz0 qz0Var = this.f;
            qz0Var.invalidate();
            int i4 = this.V;
            oz0 oz0Var = this.b0;
            oz0Var.setBackgroundColor(i4);
            my0Var.b(oz0Var, 1.0f);
            this.a = my0Var.a(d7c.rj);
            qz0Var.invalidate();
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

    @Override // z01
    public final void b(boolean z) {
    }
}
