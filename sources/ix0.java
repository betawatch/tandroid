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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ix0 extends Dialog implements kr7, py0 {
    public static final HashSet b1 = new HashSet();
    public static final bra c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public is0 D0;
    public final ax0 E;
    public boolean E0;
    public final gx0 F;
    public jy0 F0;
    public final atb G;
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
    public ltb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public hx5 P0;
    public final Paint Q;
    public wp0 Q0;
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
    public final fx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public bw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public iq0 c0;
    public uua d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final hx0 f;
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
    public final ex0 n0;
    public final jq0 o0;
    public h31 p0;
    public vp0 q0;
    public int r;
    public final FrameLayout r0;
    public final ky0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final o38 u0;
    public final hw0 v0;
    public final gy0 w;
    public int w0;
    public final zw0 x;
    public z4d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        bra braVar = new bra(new cn0((byte) 8), new cn0((byte) 9));
        braVar.c = 100.0f;
        c1 = braVar;
        d1 = 0;
    }

    public ix0(Context context, atb atbVar) {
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
        this.v0 = new hw0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = atbVar;
        int w0 = etb.w0(null, etb.zj, false);
        this.b = w0;
        this.a = w0;
        zw0 zw0Var = new zw0(b, context, this);
        this.x = zw0Var;
        zw0Var.setAllowFullSizeSwipe(true);
        zw0Var.setShouldWaitWebViewScroll(true);
        int i = etb.d6;
        ax0 ax0Var = new ax0(this, context, atbVar, etb.v0(i, atbVar), (byte) 0);
        this.E = ax0Var;
        ax0Var.setOnVerifiedAge(this.M0);
        ax0Var.setDelegate(new dx0(this, context, atbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = etb.v0(i, atbVar);
        int v0 = etb.v0(etb.a7, atbVar);
        this.T = v0;
        gl.p3(this, v0, false, null);
        hx0 hx0Var = new hx0(this, context);
        this.f = hx0Var;
        hx0Var.setDelegate(new jw0(this, b));
        FrameLayout.LayoutParams e = vxe.e(-1, -1, 49);
        this.y = e;
        hx0Var.addView(zw0Var, e);
        ex0 ex0Var = new ex0(this, getContext(), atbVar);
        this.n0 = ex0Var;
        ex0Var.setOnButtonClickListener(new kw0(this, b));
        ex0Var.setOnResizeListener(new hw0(this, (byte) 3));
        hx0Var.addView(ex0Var, vxe.e(-1, -2, 81));
        jq0 jq0Var = new jq0(getContext());
        this.o0 = jq0Var;
        jq0Var.setAlpha(0.0f);
        byte b3 = 8;
        jq0Var.setVisibility(8);
        boolean z = !fg7.s1(this.I).l4.O1.f && wja.o() >= 2;
        this.g0 = z;
        jq0Var.setParentRenderNode(z ? zw0Var.getRenderNode() : null);
        hx0Var.addView(jq0Var, vxe.e(-1, -1, or7.D1));
        jq0Var.setOnCloseClickListener(new hw0(this, (byte) 4));
        jq0Var.setOnCollapseClickListener(new hw0(this, (byte) 5));
        jq0Var.setOnMenuClickListener(new hw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = vxe.e(-1, or7.d3, 55);
        this.s0 = e2;
        hx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        fx0 fx0Var = new fx0(context, atbVar);
        this.Y = fx0Var;
        fx0Var.setBackgroundColor(0);
        fx0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        fx0Var.setActionBarMenuOnItemClick(new sw0(this, b2));
        fx0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = vxe.e(-1, -2, 49);
        this.Z = e3;
        hx0Var.addView(fx0Var, e3);
        gx0 gx0Var = new gx0(context, atbVar);
        this.F = gx0Var;
        hx0Var.addView(gx0Var, vxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ax0Var.setWebViewProgressListener(new fw(this, b2));
        zw0Var.addView(ax0Var, vxe.c(-1.0f, -1));
        zw0Var.setScrollListener(new hw0(this, (byte) 7));
        zw0Var.setScrollEndListener(new hw0(this, b3));
        zw0Var.setDelegate(new iw0(this));
        zw0Var.setIsKeyboardVisible(new iw0(this));
        o38 o38Var = new o38(context);
        this.u0 = o38Var;
        hx0Var.addView(o38Var, vxe.c(-1.0f, -1));
        setContentView(hx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        ky0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            gs0 gs0Var = new gs0(hx0Var, (byte) 4);
            hw0 hw0Var = new hw0(this, (byte) 2);
            O.J.add(gs0Var);
            O.K.add(hw0Var);
            this.w = new gy0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(i).b.bots;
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
        String a0 = ue6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = ue6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(ue6.M0(2131747548, null), new ef(i, j, tL_attachMenuBot, runnable));
        zo8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(atb atbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = etb.v(-16777216, etb.v0(etb.h5, atbVar));
            whc whcVar = new whc() { // from class: lw0
                @Override // whc
                public final Object a(Object obj) {
                    int v2 = etb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", whcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", whcVar.a(Integer.valueOf(etb.v0(etb.d6, atbVar))));
            int i = etb.a7;
            jSONObject.put("secondary_bg_color", whcVar.a(Integer.valueOf(etb.v0(i, atbVar))));
            jSONObject.put("text_color", whcVar.a(Integer.valueOf(etb.v0(etb.G6, atbVar))));
            jSONObject.put("hint_color", whcVar.a(Integer.valueOf(etb.v0(etb.H6, atbVar))));
            jSONObject.put("link_color", whcVar.a(Integer.valueOf(etb.v0(etb.J6, atbVar))));
            jSONObject.put("button_color", whcVar.a(Integer.valueOf(etb.v0(etb.Fi, atbVar))));
            jSONObject.put("button_text_color", whcVar.a(Integer.valueOf(etb.v0(etb.Ji, atbVar))));
            jSONObject.put("header_bg_color", whcVar.a(Integer.valueOf(etb.v0(etb.s8, atbVar))));
            jSONObject.put("accent_text_color", whcVar.a(Integer.valueOf(etb.v0(etb.q6, atbVar))));
            jSONObject.put("section_header_text_color", whcVar.a(Integer.valueOf(etb.v0(etb.L6, atbVar))));
            jSONObject.put("subtitle_text_color", whcVar.a(Integer.valueOf(etb.v0(etb.z6, atbVar))));
            jSONObject.put("destructive_text_color", whcVar.a(Integer.valueOf(etb.v0(etb.p7, atbVar))));
            jSONObject.put("section_separator_color", whcVar.a(Integer.valueOf(etb.v0(etb.d7, atbVar))));
            jSONObject.put("bottom_bar_bg_color", whcVar.a(Integer.valueOf(etb.v0(i, atbVar))));
            return jSONObject;
        } catch (Exception e) {
            zd4.g(e, true);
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
            duration.setInterpolator(q53.f);
            this.U0.addUpdateListener(new fw0(this, color, i, b));
            this.U0.addListener(new cn(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        bw bwVar = this.Z0;
        if (bwVar != null) {
            bwVar.b(gl.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            zw0 zw0Var = this.x;
            if (zw0Var != null) {
                zw0Var.setFullSize(p());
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
        this.g0 = z3 && !fg7.s1(this.I).l4.O1.f && wja.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jq0 jq0Var = this.o0;
        if (jq0Var != null) {
            rz rzVar = jq0Var.b0;
            gl.r(rzVar);
            jq0Var.N = z;
            if (!z2) {
                jq0Var.O.f(z, true);
            }
            jq0Var.invalidate();
            if (z) {
                gl.e3(rzVar, 2500L);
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
        if (!gl.P1() || gl.E || gl.O1()) {
            f = 0.0f;
        } else {
            int i = gl.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -gl.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -gl.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
        zw0 zw0Var = this.x;
        uua uuaVar = zw0Var.w;
        if (uuaVar != null) {
            uuaVar.d();
        }
        uua uuaVar2 = zw0Var.H;
        if (uuaVar2 != null) {
            uuaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        zw0 zw0Var2 = this.x;
        if (z) {
            zw0Var2.setTopActionBarOffsetY(-gl.M(24.0f));
        } else {
            zw0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - gl.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(gl.S1(f3, f4, this.i0));
        this.x.setTranslationX(gl.S1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(gl.S1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new vw0(this, z, f3, f4, f6, f));
        this.W0.addListener(new ww0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(q53.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        ex0 ex0Var = this.n0;
        Paint paint = ex0Var.a;
        ex0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new fw0(this, i2, i, b2));
            duration.addListener(new xw0(this, i2, i, b));
            duration.start();
        } else {
            ex0Var.d.a(i, true);
            this.T = i;
            i();
        }
        gl.p3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new gw0(this, (byte) 0));
        this.T0.setInterpolator(q53.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = etb.G6;
            atb atbVar = this.G;
            int v0 = etb.v0(i, atbVar);
            fx0 fx0Var = this.Y;
            fx0Var.setTitleColor(v0);
            fx0Var.L(etb.v0(i, atbVar), false);
            fx0Var.K(etb.v0(etb.u8, atbVar), false);
            fx0Var.M(etb.v0(etb.G8, atbVar), false);
            fx0Var.N(etb.v0(etb.E8, atbVar), false, false);
            fx0Var.N(etb.v0(etb.F8, atbVar), true, false);
            fx0Var.O(etb.v0(etb.I5, atbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        h31 h31Var;
        boolean z;
        xp0 c = xp0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        wp0 wp0Var = c.f;
        boolean z2 = true;
        if (wp0Var == null) {
            h31 h31Var2 = this.p0;
            if (h31Var2 != null) {
                h31Var2.b();
                this.p0 = null;
            }
        } else if ((!wp0Var.c() || wp0Var.l) && !wp0Var.k) {
            vp0 vp0Var = this.q0;
            if (vp0Var != null) {
                this.Q0 = wp0Var;
                if (vp0Var.g(wp0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != wp0Var && (h31Var = this.p0) != null) {
                h31Var.b();
                this.p0 = null;
            }
            h31 h31Var3 = this.p0;
            if (h31Var3 == null || !h31Var3.m) {
                this.Q0 = wp0Var;
                vp0 vp0Var2 = new vp0(getContext(), this.G);
                this.q0 = vp0Var2;
                h31 f = h31.f(this.r0, vp0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(wp0Var)) {
                this.p0 = null;
            }
            wp0Var.k = false;
            wp0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            wp0 wp0Var2 = (wp0) entry.getKey();
            a8Var.setText(wp0Var2.c);
            if (wp0Var2.c()) {
                Pair b = wp0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false) + " / " + gl.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(gl.j0(wp0Var2.g, false, false));
            }
            if (wp0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, gl.M(32.0f), 0);
            } else if (wp0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, wp0Var2, (byte) 25));
        }
        iq0 iq0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((wp0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (iq0Var.e != z) {
            iq0Var.e = z;
            iq0Var.invalidateSelf();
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
            if (((wp0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        vp0 vp0Var = this.q0;
        if (vp0Var == null) {
            return;
        }
        if (this.f0) {
            vp0Var.setArrow(gl.V1(this.h0, gl.M(24.0f), gl.M(26.0f)));
        } else if (this.c > 0.5f) {
            vp0Var.setArrow(gl.M(24.0f));
        } else {
            vp0Var.setArrow(-1);
        }
    }

    public final void I() {
        jq0 jq0Var = this.o0;
        Rect rect = this.n;
        jq0Var.setInsets(rect);
        boolean z = this.f0;
        ax0 ax0Var = this.E;
        hx0 hx0Var = this.f;
        ex0 ex0Var = this.n0;
        if (z) {
            int i = (ex0Var == null || ex0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (ex0Var != null && ex0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = gl.M(46.0f);
            ax0Var.N(rect2, false);
            ax0Var.M(M, false);
            hx0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            ax0Var.N(new Rect(0, 0, 0, 0), false);
            ax0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            ky0 ky0Var = this.s;
            hx0Var.setPadding(i2, 0, i3, Math.max(i4, (ky0Var != null ? ky0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = gl.M(24.0f);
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
        zw0 zw0Var = this.x;
        if (!z3) {
            zw0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                zw0Var.setTopActionBarOffsetY(-gl.M(24.0f));
            } else {
                zw0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f));
            }
            zw0Var.setSwipeOffsetAnimationDisallowed(false);
            zw0Var.c();
            zw0Var.invalidate();
            zw0Var.requestLayout();
        }
        if (zw0Var != null) {
            zw0Var.setFullSize(p());
        }
        ex0Var.requestLayout();
        hx0Var.requestLayout();
        jq0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !gl.P1() && yn2.h(etb.w0(null, etb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            hx0 hx0Var = this.f;
            int systemUiVisibility = hx0Var.getSystemUiVisibility();
            hx0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        yv0 webView;
        ax0 ax0Var = this.E;
        if (ax0Var == null || (webView = ax0Var.getWebView()) == null) {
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
            hx0 hx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                ex0 ex0Var = this.n0;
                if ((ex0Var == null || ex0Var.getTotalHeight() <= 0) && !hx0Var.n0) {
                    hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // py0
    public final void a(boolean z) {
        m(false);
    }

    @Override // py0
    public final jy0 c() {
        jy0 jy0Var = new jy0();
        jy0Var.q = this.S;
        jy0Var.p = this.w0;
        jy0Var.n = this.W;
        jy0Var.o = this.X;
        jy0Var.r = this.R.getColor();
        jy0Var.a = this.x0;
        ax0 ax0Var = this.E;
        jy0Var.t = ax0Var != null && ax0Var.O;
        jy0Var.D = etb.I.o();
        jy0Var.x = ax0Var != null ? ax0Var.getUrlLoaded() : null;
        jy0Var.e = ax0Var != null && ax0Var.u0;
        jy0Var.f = ax0Var != null ? ax0Var.getTrustedOrigin() : null;
        zw0 zw0Var = this.x;
        jy0Var.j = (zw0Var != null && zw0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        jy0Var.z = this.f0;
        jy0Var.A = this.g0;
        Boolean bool = this.B0;
        jy0Var.B = bool == null ? this.A0 : bool.booleanValue();
        jy0Var.k = zw0Var != null ? zw0Var.getOffsetY() : Float.MAX_VALUE;
        jy0Var.C = this.C0;
        jy0Var.u = this.y0;
        jy0Var.y = this.t0;
        jy0Var.v = this.d0;
        jy0Var.l = zw0Var == null || zw0Var.N;
        jy0Var.w = this.n0.e;
        jy0Var.s = this.T;
        is0 is0Var = this.D0;
        if (is0Var != null) {
            is0Var.b();
        }
        jy0Var.K = this.D0;
        yv0 webView = ax0Var != null ? ax0Var.getWebView() : null;
        if (webView != null) {
            ax0Var.J();
            jy0Var.b = webView;
            jy0Var.d = ax0Var.getBotProxy();
            jy0Var.g = webView.getWidth();
            jy0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        jy0Var.G = z;
        if (z) {
            jy0Var.H = this.Y0;
        }
        jy0Var.L = this.E0;
        this.F0 = jy0Var;
        return jy0Var;
    }

    @Override // py0
    public final qy0 d() {
        return this.f;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != or7.q4) {
            if (i == or7.L3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(etb.v0(etb.d6, this.G), or7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // py0
    public final int e(int i) {
        return yn2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = etb.I.o();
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

    @Override // py0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        hx0 hx0Var = this.f;
        if (hx0Var != null) {
            hx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            bw bwVar = new bw(getContext());
            this.Z0 = bwVar;
            this.x.addView(bwVar, vxe.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new mw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            gl.U3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // py0
    public final boolean k(ey0 ey0Var) {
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
        gl.r(this.v0);
        or7.f(this.I).n(this, or7.z1);
        or7.f(this.I).n(this, or7.L3);
        or7.e().n(this, or7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            uua uuaVar = this.d;
            if (uuaVar != null) {
                uuaVar.m.i = 0.0d;
                uuaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            ex0 ex0Var = this.n0;
            if (ex0Var != null) {
                ex0Var.animate().translationY(ex0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(q53.h).start();
            }
            this.E.f();
            zw0 zw0Var = this.x;
            int height = zw0Var.getHeight() + (ex0Var != null ? ex0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            zw0Var.e(this.f.Q() + height + rect.top + rect.bottom + (p() ? gl.M(200.0f) : 0), true, new hw0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? gl.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        z4d z4dVar = this.x0;
        return z4dVar != null && z4dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            uua uuaVar = new uua(this, c1);
            vua vuaVar = new vua();
            vuaVar.b(1200.0f);
            vuaVar.a(1.0f);
            uuaVar.m = vuaVar;
            this.d = uuaVar;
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
        ex0 ex0Var;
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
        hx0 hx0Var = this.f;
        hx0Var.setFitsSystemWindows(true);
        hx0Var.setSystemUiVisibility(1792);
        hx0Var.setOnApplyWindowInsetsListener(new pw0(this, (byte) 0));
        if (!this.f0 || ((ex0Var = this.n0) != null && ex0Var.getTotalHeight() > 0)) {
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() & (-3));
        } else {
            hx0Var.setSystemUiVisibility(hx0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            gl.j3(this, yn2.h(this.T) >= 0.7210000157356262d);
        }
        or7.e().b(this, or7.q4);
        or7.f(this.I).b(this, or7.L3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        uua uuaVar = this.d;
        if (uuaVar != null) {
            uuaVar.d();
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
        c8d c8dVar = f8d.h(view, windowInsets).a;
        kt5 f = c8dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        kt5 f2 = c8dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = gl.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = gl.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = c8dVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= gl.M(20.0f)) {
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

    @Override // py0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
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
                nv6 d0 = nv6.d0(this.I);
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
                    Collections.sort(d0.m1, new ic6((byte) 5));
                    if (d0.m1.size() > 20) {
                        nf4.w(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new fu6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(or7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            gl.e3(this.v0, max);
            zw0 zw0Var = this.x;
            if (zw0Var != null) {
                zw0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            E(true);
            hx0 hx0Var = this.f;
            hx0Var.setAlpha(0.0f);
            hx0Var.addOnLayoutChangeListener(new uw0(this, (byte) 0));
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = fg7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? pw2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = m;
        hdVar.U = ue6.M0(2131752890, null);
        alertDialog$Builder.j(ue6.M0(2131752889, null), new iw0(this));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        hdVar.show();
        ((TextView) hdVar.c(-1)).setTextColor(etb.v0(etb.q7, this.G));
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
        TLRPC.User X1 = fg7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = nv6.d0(this.I).b.bots;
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
        hx5 hx5Var = this.P0;
        if (hx5Var != null) {
            hx5Var.v();
        }
        hx5 J = hx5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = xp0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            hx5 M = J.M();
            M.b(R.drawable.msg_arrow_back, ue6.M0(2131753741, null), new jo1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                wp0 wp0Var = (wp0) obj;
                String str = wp0Var.c;
                jc jcVar = new jc(b2);
                atb atbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = M.u0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.v0 == null) {
                        a8Var.c(etb.E8, etb.F8);
                        num = M.w0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.h(0.12f, etb.E8);
                        }
                        a8Var.setOnClickListener(new eo1(M, jcVar));
                        i3 = M.d0;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(gl.M(i3));
                            M.r(a8Var, vxe.o(M.d0, -2));
                        } else {
                            M.r(a8Var, vxe.o(-1, -2));
                        }
                    } else {
                        intValue = etb.v0(etb.E8, atbVar);
                    }
                    Integer num3 = M.v0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : etb.v0(etb.F8, atbVar));
                    num = M.w0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new eo1(M, jcVar));
                    i3 = M.d0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(wp0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.d0 = gl.M(180.0f);
            J.b(R.drawable.menu_download_round, ue6.M0(2131753079, null), new m10(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, ue6.M0(2131752885, null), new hw0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, ue6.M0(2131752870, null), new hw0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, ue6.M0(2131752884, null), new cgc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, ue6.M0(2131754383, null), new hw0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, ue6.M0(2131752867, null), new hw0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, ue6.M0(2131752883, null), new hw0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, ue6.M0(2131752888, null), new hw0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != etb.w0(null, etb.d6, false)) {
            int i6 = gl.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = gl.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = etb.p1(0.85f, i7);
            int p12 = etb.p1(0.1f, i7);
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

    public final void x(e eVar, z4d z4dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        fx0 fx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = z4dVar;
        int i = z4dVar.a;
        this.I = i;
        this.K = z4dVar.b;
        this.J = z4dVar.c;
        this.M = z4dVar.h;
        this.N = z4dVar.i;
        String str = z4dVar.e;
        this.O = str;
        boolean z3 = z4dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = fg7.s1(i).X1(Long.valueOf(this.J));
            charSequence = rgc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(20.0f));
            charSequence = yw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        fx0 fx0Var2 = this.Y;
        fx0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : fg7.s1(this.I).Y1(this.J);
        atb atbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            cub.x(fx0Var2.getTitleTextView(), this.N0, etb.Fi, atbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(or7.d4);
            fx0Var2.getTitleTextView().setDrawablePadding(gl.M(2.0f));
            fx0Var2.getTitleTextView().i(new jj5(this, b2));
        }
        jq0 jq0Var = this.o0;
        if (jq0Var != null) {
            String r = z3 ? z4dVar.e : rgc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            jq0Var.U = new upb(r, 13.0f, gl.o());
            if (z4) {
                jq0Var.V = jq0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                jq0Var.W = jq0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                jq0Var.V = null;
                jq0Var.W = null;
            }
        } else {
            b = 2;
        }
        r6 x = fx0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = nv6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        fx0 fx0Var3 = fx0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = x;
                fx0Var = fx0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            r6Var = x;
            fx0Var = fx0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            x = r6Var;
            fx0Var3 = fx0Var;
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
                fg7.s1(this.I).f3(X1, 0, true, new kw0(this, true ? 1 : 0));
            }
            if (z4dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        iq0 iq0Var = new iq0(getContext());
        this.c0 = iq0Var;
        r7 d = r6Var2.d(0, iq0Var);
        this.b0 = d;
        d.setOnClickListener(new mw0(this, (byte) 1));
        fx0Var.setActionBarMenuOnItemClick(new sw0(this, (byte) 0));
        JSONObject u = u(atbVar, false);
        ax0 ax0Var = this.E;
        ax0Var.setBotUser(X1);
        if (!z3) {
            ax0Var.p(this.I, this.J);
            TLRPC.User user2 = z4dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                nv6.d0(this.I);
                if (!nv6.B0(nv6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = fg7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        ud4.H(this.I);
                        if (!ud4.L(user2.photo.photo_small, null, true, true).exists()) {
                            nv6.d0(this.I).n1(iq5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (z4dVar.q != null) {
            s();
            return;
        }
        int i3 = z4dVar.g;
        int i4 = or7.z1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = fg7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = z4dVar.o;
                tL_messages_requestWebView.fullscreen = z4dVar.p;
                String str2 = z4dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    oca.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = fg7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = fg7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new ew0(this, b3));
                or7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (z4dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (z4dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = z4dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = z4dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(z4dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = z4dVar.f;
                }
                if (!TextUtils.isEmpty(z4dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = z4dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new ew0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = fg7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = fg7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = z4dVar.o;
                tL_messages_requestWebView2.fullscreen = z4dVar.p;
                tL_messages_requestWebView2.url = z4dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new ew0(this, b));
                or7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = z4dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = z4dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar;
                    n1 = ov1Var.i() != null ? fg7.n1(ov1Var.i()) : fg7.l1(ov1Var.e);
                } else {
                    n1 = fg7.n1(z4dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = z4dVar.o;
                tL_messages_requestAppWebView.fullscreen = z4dVar.p;
                if (!TextUtils.isEmpty(z4dVar.l)) {
                    tL_messages_requestAppWebView.start_param = z4dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new ew0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = fg7.s1(this.I).o1(z4dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof ov1) {
                    ov1 ov1Var2 = (ov1) eVar;
                    j1 = ov1Var2.i() != null ? fg7.n1(ov1Var2.i()) : fg7.l1(ov1Var2.e);
                } else {
                    j1 = fg7.s1(this.I).j1(z4dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = z4dVar.o;
                tL_messages_requestMainWebView.fullscreen = z4dVar.p;
                if (!TextUtils.isEmpty(z4dVar.l)) {
                    tL_messages_requestMainWebView.start_param = z4dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new ew0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = z4dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new hc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    ax0Var.q(this.I, z4dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        etb.a(0.35f, -0.1f, i);
        final dw0 dw0Var = new dw0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = dw0Var.a;
        atb atbVar = this.G;
        dw0Var.c(sparseIntArray, i3, atbVar);
        this.W = z;
        this.U = yn2.h(i) < 0.7210000157356262d;
        dw0Var.c(dw0Var.b, this.W ? i : 0, atbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q53.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nw0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = yn2.f(floatValue, i2, i);
                    ix0 ix0Var = ix0.this;
                    ix0Var.S = f;
                    ix0Var.i();
                    hx0 hx0Var = ix0Var.f;
                    hx0Var.invalidate();
                    fx0 fx0Var = ix0Var.Y;
                    fx0Var.setBackgroundColor(ix0Var.S);
                    dw0 dw0Var2 = dw0Var;
                    dw0Var2.b(fx0Var, floatValue);
                    ix0Var.a = dw0Var2.a(etb.zj);
                    hx0Var.invalidate();
                }
            });
            duration.addListener(new yw0(this, i2, i, dw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            hx0 hx0Var = this.f;
            hx0Var.invalidate();
            int i4 = this.S;
            fx0 fx0Var = this.Y;
            fx0Var.setBackgroundColor(i4);
            dw0Var.b(fx0Var, 1.0f);
            this.a = dw0Var.a(etb.zj);
            hx0Var.invalidate();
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    @Override // py0
    public final void b(boolean z) {
    }
}
