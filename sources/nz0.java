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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nz0 extends Dialog implements m28, u01 {
    public static final HashSet e1 = new HashSet();
    public static final g4b f1;
    public static int g1;
    public z4f A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public ou0 G0;
    public final fz0 H;
    public boolean H0;
    public final lz0 I;
    public o01 I0;
    public final bqd J;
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
    public mqd P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public w66 S0;
    public final Paint T;
    public fs0 T0;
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
    public final kz0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public zx c1;
    public a8b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final mz0 f;
    public rs0 f0;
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
    public final jz0 q0;
    public int r;
    public final ss0 r0;
    public final p01 s;
    public p51 s0;
    public es0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final l01 w;
    public boolean w0;
    public final ez0 x;
    public final ve8 x0;
    public final FrameLayout.LayoutParams y;
    public final my0 y0;
    public int z0;

    static {
        g4b g4bVar = new g4b(new lo0((byte) 10), new lo0((byte) 11));
        g4bVar.c = 100.0f;
        f1 = g4bVar;
        g1 = 0;
    }

    public nz0(Context context, bqd bqdVar) {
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
        this.y0 = new my0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = bqdVar;
        int v0 = fqd.v0(null, fqd.rj, false);
        this.b = v0;
        this.a = v0;
        ez0 ez0Var = new ez0(b, context, this);
        this.x = ez0Var;
        ez0Var.setAllowFullSizeSwipe(true);
        ez0Var.setShouldWaitWebViewScroll(true);
        int i = fqd.X5;
        fz0 fz0Var = new fz0(this, context, bqdVar, fqd.u0(i, bqdVar), (byte) 0);
        this.H = fz0Var;
        fz0Var.setOnVerifiedAge(this.P0);
        fz0Var.setDelegate(new iz0(this, context, bqdVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(an.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = fqd.u0(i, bqdVar);
        int u0 = fqd.u0(fqd.U6, bqdVar);
        this.W = u0;
        an.t3(this, u0, false, null);
        mz0 mz0Var = new mz0(this, context);
        this.f = mz0Var;
        mz0Var.setDelegate(new oy0(this, b));
        FrameLayout.LayoutParams e = hyg.e(-1, -1, 49);
        this.y = e;
        mz0Var.addView(ez0Var, e);
        jz0 jz0Var = new jz0(this, getContext(), bqdVar);
        this.q0 = jz0Var;
        jz0Var.setOnButtonClickListener(new py0(this, b));
        jz0Var.setOnResizeListener(new my0(this, (byte) 3));
        mz0Var.addView(jz0Var, hyg.e(-1, -2, 81));
        ss0 ss0Var = new ss0(getContext());
        this.r0 = ss0Var;
        ss0Var.setAlpha(0.0f);
        byte b3 = 8;
        ss0Var.setVisibility(8);
        boolean z = !wp7.w1(this.L).r4.V1.f && pwa.o() >= 2;
        this.j0 = z;
        ss0Var.setParentRenderNode(z ? ez0Var.getRenderNode() : null);
        mz0Var.addView(ss0Var, hyg.e(-1, -1, q28.D1));
        ss0Var.setOnCloseClickListener(new my0(this, (byte) 4));
        ss0Var.setOnCollapseClickListener(new my0(this, (byte) 5));
        ss0Var.setOnMenuClickListener(new my0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = hyg.e(-1, q28.d3, 55);
        this.v0 = e2;
        mz0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        kz0 kz0Var = new kz0(context, bqdVar);
        this.b0 = kz0Var;
        kz0Var.setBackgroundColor(0);
        kz0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        kz0Var.setActionBarMenuOnItemClick(new xy0(this, b2));
        kz0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = hyg.e(-1, -2, 49);
        this.c0 = e3;
        mz0Var.addView(kz0Var, e3);
        lz0 lz0Var = new lz0(context, bqdVar);
        this.I = lz0Var;
        mz0Var.addView(lz0Var, hyg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        fz0Var.setWebViewProgressListener(new ey(this, b2));
        ez0Var.addView(fz0Var, hyg.c(-1.0f, -1));
        ez0Var.setScrollListener(new my0(this, (byte) 7));
        ez0Var.setScrollEndListener(new my0(this, b3));
        ez0Var.setDelegate(new ny0(this));
        ez0Var.setIsKeyboardVisible(new ny0(this));
        ve8 ve8Var = new ve8(context);
        this.x0 = ve8Var;
        mz0Var.addView(ve8Var, hyg.c(-1.0f, -1));
        setContentView(mz0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        p01 P = launchActivity != null ? launchActivity.P() : null;
        this.s = P;
        if (P != null) {
            lu0 lu0Var = new lu0(mz0Var, (byte) 6);
            my0 my0Var = new my0(this, (byte) 2);
            P.M.add(lu0Var);
            P.N.add(my0Var);
            this.w = new l01(P);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = c57.e0(i).b.bots;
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
        String a0 = oo6.a0(null, null, 2131752945, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = oo6.M0(2131752944, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(a0);
        alertDialog$Builder.j(oo6.M0(2131747396, null), new ah(i, j, tL_attachMenuBot, runnable));
        g09.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(bqd bqdVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = fqd.s(-16777216, fqd.u0(fqd.b5, bqdVar));
            fge fgeVar = new fge() { // from class: qy0
                @Override // fge
                public final Object a(Object obj) {
                    int s2 = fqd.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", fgeVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.X5, bqdVar))));
            int i = fqd.U6;
            jSONObject.put("secondary_bg_color", fgeVar.a(Integer.valueOf(fqd.u0(i, bqdVar))));
            jSONObject.put("text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.A6, bqdVar))));
            jSONObject.put("hint_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.B6, bqdVar))));
            jSONObject.put("link_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.D6, bqdVar))));
            jSONObject.put("button_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.xi, bqdVar))));
            jSONObject.put("button_text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.Bi, bqdVar))));
            jSONObject.put("header_bg_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.m8, bqdVar))));
            jSONObject.put("accent_text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.k6, bqdVar))));
            jSONObject.put("section_header_text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.F6, bqdVar))));
            jSONObject.put("subtitle_text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.t6, bqdVar))));
            jSONObject.put("destructive_text_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.j7, bqdVar))));
            jSONObject.put("section_separator_color", fgeVar.a(Integer.valueOf(fqd.u0(fqd.X6, bqdVar))));
            jSONObject.put("bottom_bar_bg_color", fgeVar.a(Integer.valueOf(fqd.u0(i, bqdVar))));
            return jSONObject;
        } catch (Exception e) {
            lk4.g(e, true);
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
            duration.setInterpolator(c93.f);
            this.X0.addUpdateListener(new ky0(this, color, i, b));
            this.X0.addListener(new dp(this, i, c == true ? 1 : 0));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        zx zxVar = this.c1;
        if (zxVar != null) {
            zxVar.b(an.B(paint.getColor()) <= 0.721f, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ez0 ez0Var = this.x;
            if (ez0Var != null) {
                ez0Var.setFullSize(p());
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
        this.j0 = z3 && !wp7.w1(this.L).r4.V1.f && pwa.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ss0 ss0Var = this.r0;
        if (ss0Var != null) {
            f00 f00Var = ss0Var.e0;
            an.r(f00Var);
            ss0Var.Q = z;
            if (!z2) {
                ss0Var.R.g(z, true);
            }
            ss0Var.invalidate();
            if (z) {
                an.i3(f00Var, 2500L);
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
        if (!an.S1() || an.E || an.R1()) {
            f = 0.0f;
        } else {
            int i = an.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -an.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -an.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + an.m) - an.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + an.m;
        ez0 ez0Var = this.x;
        a8b a8bVar = ez0Var.w;
        if (a8bVar != null) {
            a8bVar.d();
        }
        a8b a8bVar2 = ez0Var.K;
        if (a8bVar2 != null) {
            a8bVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        ez0 ez0Var2 = this.x;
        if (z) {
            ez0Var2.setTopActionBarOffsetY(-an.M(24.0f));
        } else {
            ez0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - an.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.l0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.k0 = f5;
        this.b0.setAlpha(1.0f - f5);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.x.setTranslationY(an.V1(f3, f4, this.l0));
        this.x.setTranslationX(an.V1(f2, 0.0f, this.l0));
        this.q0.setTranslationX(an.V1(f, 0.0f, this.l0));
        this.r0.setAlpha(this.k0);
        this.f.invalidate();
        this.H.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.H.l(false, false);
        this.m0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new az0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new bz0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(c93.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        jz0 jz0Var = this.q0;
        Paint paint = jz0Var.a;
        jz0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(c93.f);
            duration.addUpdateListener(new ky0(this, i2, i, b2));
            duration.addListener(new cz0(this, i2, i, b));
            duration.start();
        } else {
            jz0Var.d.a(i, true);
            this.W = i;
            h();
        }
        an.t3(this, this.W, false, null);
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
        this.W0.addUpdateListener(new ly0(this, (byte) 0));
        this.W0.setInterpolator(c93.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = fqd.A6;
            bqd bqdVar = this.J;
            int u0 = fqd.u0(i, bqdVar);
            kz0 kz0Var = this.b0;
            kz0Var.setTitleColor(u0);
            kz0Var.L(fqd.u0(i, bqdVar), false);
            kz0Var.K(fqd.u0(fqd.o8, bqdVar), false);
            kz0Var.M(fqd.u0(fqd.A8, bqdVar), false);
            kz0Var.N(fqd.u0(fqd.y8, bqdVar), false, false);
            kz0Var.N(fqd.u0(fqd.z8, bqdVar), true, false);
            kz0Var.O(fqd.u0(fqd.C5, bqdVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        p51 p51Var;
        boolean z;
        gs0 c = gs0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        fs0 fs0Var = c.f;
        boolean z2 = true;
        if (fs0Var == null) {
            p51 p51Var2 = this.s0;
            if (p51Var2 != null) {
                p51Var2.b();
                this.s0 = null;
            }
        } else if ((!fs0Var.c() || fs0Var.l) && !fs0Var.k) {
            es0 es0Var = this.t0;
            if (es0Var != null) {
                this.T0 = fs0Var;
                if (es0Var.g(fs0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != fs0Var && (p51Var = this.s0) != null) {
                p51Var.b();
                this.s0 = null;
            }
            p51 p51Var3 = this.s0;
            if (p51Var3 == null || !p51Var3.m) {
                this.T0 = fs0Var;
                es0 es0Var2 = new es0(getContext(), this.J);
                this.t0 = es0Var2;
                p51 f = p51.f(this.u0, es0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(fs0Var)) {
                this.s0 = null;
            }
            fs0Var.k = false;
            fs0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            fs0 fs0Var2 = (fs0) entry.getKey();
            c8Var.setText(fs0Var2.c);
            if (fs0Var2.c()) {
                Pair b = fs0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(an.j0(((Long) obj).longValue(), false, false) + " / " + an.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(an.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(an.j0(fs0Var2.g, false, false));
            }
            if (fs0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, an.M(32.0f), 0);
            } else if (fs0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, fs0Var2, (byte) 25));
        }
        rs0 rs0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((fs0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (rs0Var.e != z) {
            rs0Var.e = z;
            rs0Var.invalidateSelf();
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
            if (((fs0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        es0 es0Var = this.t0;
        if (es0Var == null) {
            return;
        }
        if (this.i0) {
            es0Var.setArrow(an.Y1(this.k0, an.M(24.0f), an.M(26.0f)));
        } else if (this.c > 0.5f) {
            es0Var.setArrow(an.M(24.0f));
        } else {
            es0Var.setArrow(-1);
        }
    }

    public final void I() {
        ss0 ss0Var = this.r0;
        Rect rect = this.n;
        ss0Var.setInsets(rect);
        boolean z = this.i0;
        fz0 fz0Var = this.H;
        mz0 mz0Var = this.f;
        jz0 jz0Var = this.q0;
        if (z) {
            int i = (jz0Var == null || jz0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (jz0Var != null && jz0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = an.M(46.0f);
            fz0Var.N(rect2, false);
            fz0Var.M(M, false);
            mz0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            fz0Var.N(new Rect(0, 0, 0, 0), false);
            fz0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            p01 p01Var = this.s;
            mz0Var.setPadding(i2, 0, i3, Math.max(i4, (p01Var != null ? p01Var.L : 0) + rect.bottom));
        }
        this.y.topMargin = an.M(24.0f);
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
        ez0 ez0Var = this.x;
        if (!z3) {
            ez0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ez0Var.setTopActionBarOffsetY(-an.M(24.0f));
            } else {
                ez0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + an.m) - an.M(24.0f));
            }
            ez0Var.setSwipeOffsetAnimationDisallowed(false);
            ez0Var.c();
            ez0Var.invalidate();
            ez0Var.requestLayout();
        }
        if (ez0Var != null) {
            ez0Var.setFullSize(p());
        }
        jz0Var.requestLayout();
        mz0Var.requestLayout();
        ss0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !an.S1() && fr2.h(fqd.v0(null, fqd.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            mz0 mz0Var = this.f;
            int systemUiVisibility = mz0Var.getSystemUiVisibility();
            mz0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        cy0 webView;
        fz0 fz0Var = this.H;
        if (fz0Var == null || (webView = fz0Var.getWebView()) == null) {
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
            mz0 mz0Var = this.f;
            if (z) {
                attributes.flags |= i;
                jz0 jz0Var = this.q0;
                if ((jz0Var == null || jz0Var.getTotalHeight() <= 0) && !mz0Var.b0) {
                    mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // u01
    public final void a(boolean z) {
        m(false);
    }

    @Override // u01
    public final o01 c() {
        o01 o01Var = new o01();
        o01Var.q = this.V;
        o01Var.p = this.z0;
        o01Var.n = this.Z;
        o01Var.o = this.a0;
        o01Var.r = this.U.getColor();
        o01Var.a = this.A0;
        fz0 fz0Var = this.H;
        o01Var.t = fz0Var != null && fz0Var.R;
        o01Var.D = fqd.I.o();
        o01Var.x = fz0Var != null ? fz0Var.getUrlLoaded() : null;
        o01Var.e = fz0Var != null && fz0Var.x0;
        o01Var.f = fz0Var != null ? fz0Var.getTrustedOrigin() : null;
        ez0 ez0Var = this.x;
        o01Var.j = (ez0Var != null && ez0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        o01Var.z = this.i0;
        o01Var.A = this.j0;
        Boolean bool = this.E0;
        o01Var.B = bool == null ? this.D0 : bool.booleanValue();
        o01Var.k = ez0Var != null ? ez0Var.getOffsetY() : Float.MAX_VALUE;
        o01Var.C = this.F0;
        o01Var.u = this.B0;
        o01Var.y = this.w0;
        o01Var.v = this.g0;
        o01Var.l = ez0Var == null || ez0Var.Q;
        o01Var.w = this.q0.e;
        o01Var.s = this.W;
        ou0 ou0Var = this.G0;
        if (ou0Var != null) {
            ou0Var.b();
        }
        o01Var.K = this.G0;
        cy0 webView = fz0Var != null ? fz0Var.getWebView() : null;
        if (webView != null) {
            fz0Var.J();
            o01Var.b = webView;
            o01Var.d = fz0Var.getBotProxy();
            o01Var.g = webView.getWidth();
            o01Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        o01Var.G = z;
        if (z) {
            o01Var.H = this.b1;
        }
        o01Var.L = this.H0;
        this.I0 = o01Var;
        return o01Var;
    }

    @Override // u01
    public final v01 d() {
        return this.f;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != q28.w4) {
            if (i == q28.Q3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(fqd.u0(fqd.X5, this.J), q28.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // u01
    public final int e(int i) {
        return fr2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = fqd.I.o();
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
        mz0 mz0Var = this.f;
        if (mz0Var != null) {
            mz0Var.invalidate();
        }
    }

    @Override // u01
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            zx zxVar = new zx(getContext());
            this.c1 = zxVar;
            this.x.addView(zxVar, hyg.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new ry0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            an.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // u01
    public final boolean k(i01 i01Var) {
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
        an.r(this.y0);
        q28.f(this.L).n(this, q28.B1);
        q28.f(this.L).n(this, q28.Q3);
        q28.e().n(this, q28.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            a8b a8bVar = this.d;
            if (a8bVar != null) {
                a8bVar.m.i = 0.0d;
                a8bVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            jz0 jz0Var = this.q0;
            if (jz0Var != null) {
                jz0Var.animate().translationY(jz0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(c93.h).start();
            }
            this.H.f();
            ez0 ez0Var = this.x;
            int height = ez0Var.getHeight() + (jz0Var != null ? jz0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            ez0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? an.M(200.0f) : 0), true, new my0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        return ownerActivity == null ? an.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        z4f z4fVar = this.A0;
        return z4fVar != null && z4fVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            a8b a8bVar = new a8b(this, f1);
            b8b b8bVar = new b8b();
            b8bVar.b(1200.0f);
            b8bVar.a(1.0f);
            a8bVar.m = b8bVar;
            this.d = a8bVar;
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
        jz0 jz0Var;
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
        mz0 mz0Var = this.f;
        mz0Var.setFitsSystemWindows(true);
        mz0Var.setSystemUiVisibility(1792);
        mz0Var.setOnApplyWindowInsetsListener(new uy0(this, (byte) 0));
        if (!this.i0 || ((jz0Var = this.q0) != null && jz0Var.getTotalHeight() > 0)) {
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() & (-3));
        } else {
            mz0Var.setSystemUiVisibility(mz0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            an.n3(this, fr2.h(this.W) >= 0.7210000157356262d);
        }
        q28.e().b(this, q28.w4);
        q28.f(this.L).b(this, q28.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        a8b a8bVar = this.d;
        if (a8bVar != null) {
            a8bVar.d();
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
        e8f e8fVar = h8f.h(view, windowInsets).a;
        r26 f = e8fVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        r26 f2 = e8fVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = an.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = an.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = e8fVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= an.M(20.0f)) {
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

    @Override // u01
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            l8c l8cVar = null;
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
                c57 e0 = c57.e0(this.L);
                long j = this.A0.c;
                TLRPC.User b2 = e0.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null && b2.bot) {
                    int max2 = e0.getUserConfig().K != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().K) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= e0.p1.size()) {
                            break;
                        }
                        l8c l8cVar2 = (l8c) e0.p1.get(i);
                        if (l8cVar2.peer.user_id == j) {
                            l8cVar = l8cVar2;
                            break;
                        }
                        i++;
                    }
                    if (l8cVar == null) {
                        l8cVar = new l8c();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        l8cVar.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        e0.p1.add(l8cVar);
                    }
                    l8cVar.rating = Math.exp(max2 / e0.getMessagesController().X2) + l8cVar.rating;
                    Collections.sort(e0.p1, new am6((byte) 6));
                    if (e0.p1.size() > 20) {
                        jl4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new q37(e0, j, 2, l8cVar.rating));
                    e0.getNotificationCenter().k(q28.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            an.i3(this.y0, max);
            ez0 ez0Var = this.x;
            if (ez0Var != null) {
                ez0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (an.O1(getContext())) {
            E(true);
            mz0 mz0Var = this.f;
            mz0Var.setAlpha(0.0f);
            mz0Var.addOnLayoutChangeListener(new zy0(this, (byte) 0));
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
            an.h2(n());
        } else {
            an.P3(n());
        }
    }

    public final boolean v() {
        if (!this.w0) {
            m(false);
            return true;
        }
        TLRPC.User b2 = wp7.w1(this.L).b2(Long.valueOf(this.M));
        String m = b2 != null ? a03.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        df dfVar = alertDialog$Builder.a;
        dfVar.V = m;
        dfVar.X = oo6.M0(2131752860, null);
        alertDialog$Builder.j(oo6.M0(2131752859, null), new ny0(this));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        dfVar.show();
        ((TextView) dfVar.d(-1)).setTextColor(fqd.u0(fqd.k7, this.J));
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
        TLRPC.User b2 = wp7.w1(this.L).b2(Long.valueOf(this.M));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = c57.e0(this.L).b.bots;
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
        w66 w66Var = this.S0;
        if (w66Var != null) {
            w66Var.v();
        }
        w66 J = w66.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = gs0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b3 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            w66 M = J.M();
            M.b(R.drawable.msg_arrow_back, oo6.M0(2131753710, null), new rq1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                fs0 fs0Var = (fs0) obj;
                String str = fs0Var.c;
                wd wdVar = new wd(b3);
                bqd bqdVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(fqd.y8, fqd.z8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, fqd.y8);
                        }
                        c8Var.setOnClickListener(new cq1(M, wdVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(an.M(i3));
                            M.r(c8Var, hyg.o(M.j0, -2));
                        } else {
                            M.r(c8Var, hyg.o(-1, -2));
                        }
                    } else {
                        intValue = fqd.u0(fqd.y8, bqdVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : fqd.u0(fqd.z8, bqdVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new cq1(M, wdVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(fs0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b3 = 10;
            }
            i = -1;
            G();
            M.j0 = an.M(180.0f);
            J.b(R.drawable.menu_download_round, oo6.M0(2131753049, null), new s30(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, oo6.M0(2131752855, null), new my0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, oo6.M0(2131752840, null), new my0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, oo6.M0(2131752854, null), new zde((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, oo6.M0(2131754383, null), new my0(this, (byte) 11), this.P0 == null && b2 != null && b2.bot_has_main_app);
        J.l(R.drawable.menu_intro, oo6.M0(2131752837, null), new my0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, oo6.M0(2131752853, null), new my0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, oo6.M0(2131752858, null), new my0(this, (byte) 14), this.P0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.V != fqd.v0(null, fqd.X5, false)) {
            int i6 = an.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = an.B(i6) >= 0.721f ? -16777216 : i;
            int q1 = fqd.q1(0.85f, i7);
            int q12 = fqd.q1(0.1f, i7);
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

    public final void x(e eVar, z4f z4fVar) {
        TLRPC.User b2;
        CharSequence charSequence;
        TLRPC.User user;
        s6 s6Var;
        kz0 kz0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer r1;
        TLRPC.InputPeer n1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.A0 = z4fVar;
        int i = z4fVar.a;
        this.L = i;
        this.N = z4fVar.b;
        this.M = z4fVar.c;
        this.P = z4fVar.h;
        this.Q = z4fVar.i;
        String str = z4fVar.e;
        this.R = str;
        boolean z3 = z4fVar.g == 6;
        if (z3) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = wp7.w1(i).b2(Long.valueOf(this.M));
            charSequence = nee.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(an.M(20.0f));
            charSequence = o24.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        kz0 kz0Var2 = this.b0;
        kz0Var2.setTitle(charSequence);
        TLRPC.UserFull c2 = z3 ? null : wp7.w1(this.L).c2(this.M);
        byte b = 2;
        bqd bqdVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (user = c2.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            hrd.x(kz0Var2.getTitleTextView(), this.Q0, fqd.xi, bqdVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(q28.d4);
            kz0Var2.getTitleTextView().setDrawablePadding(an.M(2.0f));
            kz0Var2.getTitleTextView().i(new ks5(this, b));
        }
        ss0 ss0Var = this.r0;
        if (ss0Var != null) {
            String r = z3 ? z4fVar.e : nee.r(b2);
            boolean z4 = b2 != null && b2.verified;
            ss0Var.a0 = new vmd(r, 13.0f, an.o());
            if (z4) {
                ss0Var.b0 = ss0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                ss0Var.c0 = ss0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                ss0Var.b0 = null;
                ss0Var.c0 = null;
            }
        }
        s6 y = kz0Var2.y();
        y.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = c57.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        kz0 kz0Var3 = kz0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = y;
                kz0Var = kz0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = y;
            kz0Var = kz0Var3;
            if (tL_attachMenuBot.bot_id == this.M) {
                break;
            }
            y = s6Var;
            kz0Var3 = kz0Var;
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
                wp7.w1(this.L).k3(b2, 0, true, new py0(this, true ? 1 : 0));
            }
            if (z4fVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        rs0 rs0Var = new rs0(getContext());
        this.f0 = rs0Var;
        t7 c = s6Var2.c(0, rs0Var);
        this.e0 = c;
        c.setOnClickListener(new ry0(this, (byte) 1));
        kz0Var.setActionBarMenuOnItemClick(new xy0(this, (byte) 0));
        JSONObject u = u(bqdVar, false);
        fz0 fz0Var = this.H;
        fz0Var.setBotUser(b2);
        if (!z3) {
            fz0Var.p(this.L, this.M);
            TLRPC.User user2 = z4fVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                c57.e0(this.L);
                if (!c57.C0(c57.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = wp7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        gk4.I(this.L);
                        if (!gk4.M(user2.photo.photo_small, null, true, true).exists()) {
                            c57.e0(this.L).o1(mz5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (z4fVar.q != null) {
            s();
            return;
        }
        int i3 = z4fVar.g;
        int i4 = q28.B1;
        switch (i3) {
            case 0:
                a9d a9dVar = new a9d();
                a9dVar.peer = wp7.w1(this.L).n1(this.N);
                a9dVar.bot = wp7.w1(this.L).s1(this.M);
                a9dVar.platform = "android";
                a9dVar.compact = z4fVar.o;
                a9dVar.fullscreen = z4fVar.p;
                String str2 = z4fVar.f;
                if (str2 != null) {
                    a9dVar.url = str2;
                }
                if (this.P != 0) {
                    xoa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    a9dVar.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = wp7.w1(this.L).n1(this.Q);
                        a9dVar.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    a9dVar.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = wp7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    e1c e1cVar = new e1c();
                    a9dVar.theme_params = e1cVar;
                    e1cVar.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(a9dVar, new jy0(this, (byte) 4));
                q28.f(this.L).b(this, i4);
                break;
            case 1:
                y8d y8dVar = new y8d();
                y8dVar.from_switch_webview = (z4fVar.n & 1) != 0;
                y8dVar.bot = wp7.w1(this.L).s1(this.M);
                y8dVar.platform = "android";
                y8dVar.from_side_menu = (z4fVar.n & 2) != 0;
                y8dVar.compact = z4fVar.o;
                y8dVar.fullscreen = z4fVar.p;
                if (u != null) {
                    e1c e1cVar2 = new e1c();
                    y8dVar.theme_params = e1cVar2;
                    e1cVar2.data = u.toString();
                }
                if (!TextUtils.isEmpty(z4fVar.f)) {
                    y8dVar.url = z4fVar.f;
                }
                if (!TextUtils.isEmpty(z4fVar.l)) {
                    y8dVar.start_param = z4fVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(y8dVar, new jy0(this, (byte) 3));
                break;
            case 2:
                a9d a9dVar2 = new a9d();
                a9dVar2.bot = wp7.w1(this.L).s1(this.M);
                a9dVar2.peer = wp7.w1(this.L).n1(this.M);
                a9dVar2.platform = "android";
                a9dVar2.compact = z4fVar.o;
                a9dVar2.fullscreen = z4fVar.p;
                a9dVar2.url = z4fVar.f;
                if (u != null) {
                    e1c e1cVar3 = new e1c();
                    a9dVar2.theme_params = e1cVar3;
                    e1cVar3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(a9dVar2, new jy0(this, (byte) 2));
                q28.f(this.L).b(this, i4);
                break;
            case 3:
                u8d u8dVar = new u8d();
                m2c m2cVar = new m2c();
                TLRPC.BotApp botApp = z4fVar.j;
                m2cVar.id = botApp.id;
                m2cVar.access_hash = botApp.access_hash;
                u8dVar.app = m2cVar;
                u8dVar.write_allowed = z4fVar.k;
                u8dVar.platform = "android";
                if (eVar instanceof qx1) {
                    qx1 qx1Var = (qx1) eVar;
                    r1 = qx1Var.j() != null ? wp7.r1(qx1Var.j()) : wp7.p1(qx1Var.e);
                } else {
                    r1 = wp7.r1(z4fVar.m);
                }
                u8dVar.peer = r1;
                u8dVar.compact = z4fVar.o;
                u8dVar.fullscreen = z4fVar.p;
                if (!TextUtils.isEmpty(z4fVar.l)) {
                    u8dVar.start_param = z4fVar.l;
                }
                if (u != null) {
                    e1c e1cVar4 = new e1c();
                    u8dVar.theme_params = e1cVar4;
                    e1cVar4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(u8dVar, new jy0(this, (byte) 5), 66);
                break;
            case 4:
                x8d x8dVar = new x8d();
                x8dVar.bot = wp7.w1(this.L).s1(z4fVar.c);
                x8dVar.platform = "android";
                if (eVar instanceof qx1) {
                    qx1 qx1Var2 = (qx1) eVar;
                    n1 = qx1Var2.j() != null ? wp7.r1(qx1Var2.j()) : wp7.p1(qx1Var2.e);
                } else {
                    n1 = wp7.w1(this.L).n1(z4fVar.b);
                }
                x8dVar.peer = n1;
                x8dVar.compact = z4fVar.o;
                x8dVar.fullscreen = z4fVar.p;
                if (!TextUtils.isEmpty(z4fVar.l)) {
                    x8dVar.start_param = z4fVar.l;
                }
                if (u != null) {
                    e1c e1cVar5 = new e1c();
                    x8dVar.theme_params = e1cVar5;
                    e1cVar5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(x8dVar, new jy0(this, (byte) 0), 66);
                break;
            case 5:
                v8d v8dVar = new v8d();
                v8dVar.platform = "android";
                v8dVar.query_id = z4fVar.d;
                if (u != null) {
                    e1c e1cVar6 = new e1c();
                    v8dVar.theme_params = e1cVar6;
                    e1cVar6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(v8dVar, new oc((byte) 0), new d(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    fz0Var.q(this.L, z4fVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        fqd.a(0.35f, -0.1f, i);
        final iy0 iy0Var = new iy0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = iy0Var.a;
        bqd bqdVar = this.J;
        iy0Var.c(sparseIntArray, i3, bqdVar);
        this.Z = z;
        this.X = fr2.h(i) < 0.7210000157356262d;
        iy0Var.c(iy0Var.b, this.Z ? i : 0, bqdVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(c93.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sy0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = fr2.f(floatValue, i2, i);
                    nz0 nz0Var = nz0.this;
                    nz0Var.V = f;
                    nz0Var.h();
                    mz0 mz0Var = nz0Var.f;
                    mz0Var.invalidate();
                    kz0 kz0Var = nz0Var.b0;
                    kz0Var.setBackgroundColor(nz0Var.V);
                    iy0 iy0Var2 = iy0Var;
                    iy0Var2.b(kz0Var, floatValue);
                    nz0Var.a = iy0Var2.a(fqd.rj);
                    mz0Var.invalidate();
                }
            });
            duration.addListener(new dz0(this, i2, i, iy0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            mz0 mz0Var = this.f;
            mz0Var.invalidate();
            int i4 = this.V;
            kz0 kz0Var = this.b0;
            kz0Var.setBackgroundColor(i4);
            iy0Var.b(kz0Var, 1.0f);
            this.a = iy0Var.a(fqd.rj);
            mz0Var.invalidate();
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
            an.h2(n());
        } else {
            an.P3(n());
        }
    }

    @Override // u01
    public final void b(boolean z) {
    }
}
