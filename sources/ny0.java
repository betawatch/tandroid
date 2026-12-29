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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ny0 extends Dialog implements ax7, uz0 {
    public static final HashSet e1 = new HashSet();
    public static final yva f1;
    public static int g1;
    public t0g A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public qt0 G0;
    public final fy0 H;
    public boolean H0;
    public final ly0 I;
    public nz0 I0;
    public final ule J;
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
    public fme P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public h16 S0;
    public final Paint T;
    public hr0 T0;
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
    public final ky0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public lx c1;
    public sza d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public r7 e0;
    public final my0 f;
    public tr0 f0;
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
    public final jy0 q0;
    public int r;
    public final ur0 r0;
    public final oz0 s;
    public o41 s0;
    public gr0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final kz0 w;
    public boolean w0;
    public final ey0 x;
    public final r98 x0;
    public final FrameLayout.LayoutParams y;
    public final mx0 y0;
    public int z0;

    static {
        yva yvaVar = new yva(new pn0((byte) 10), new pn0((byte) 11));
        yvaVar.c = 100.0f;
        f1 = yvaVar;
        g1 = 0;
    }

    public ny0(Context context, ule uleVar) {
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
        this.y0 = new mx0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = uleVar;
        int v0 = yle.v0(null, yle.rj, false);
        this.b = v0;
        this.a = v0;
        ey0 ey0Var = new ey0(b, context, this);
        this.x = ey0Var;
        ey0Var.setAllowFullSizeSwipe(true);
        ey0Var.setShouldWaitWebViewScroll(true);
        int i = yle.X5;
        fy0 fy0Var = new fy0(this, context, uleVar, yle.u0(i, uleVar), (byte) 0);
        this.H = fy0Var;
        fy0Var.setOnVerifiedAge(this.P0);
        fy0Var.setDelegate(new iy0(this, context, uleVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(nm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = yle.u0(i, uleVar);
        int u0 = yle.u0(yle.U6, uleVar);
        this.W = u0;
        nm.t3(this, u0, false, null);
        my0 my0Var = new my0(this, context);
        this.f = my0Var;
        my0Var.setDelegate(new ox0(this, b));
        FrameLayout.LayoutParams e = euh.e(-1, -1, 49);
        this.y = e;
        my0Var.addView(ey0Var, e);
        jy0 jy0Var = new jy0(this, getContext(), uleVar);
        this.q0 = jy0Var;
        jy0Var.setOnButtonClickListener(new px0(this, b));
        jy0Var.setOnResizeListener(new mx0(this, (byte) 3));
        my0Var.addView(jy0Var, euh.e(-1, -2, 81));
        ur0 ur0Var = new ur0(getContext());
        this.r0 = ur0Var;
        ur0Var.setAlpha(0.0f);
        byte b3 = 8;
        ur0Var.setVisibility(8);
        boolean z = !mk7.w1(this.L).r4.X1.f && apa.o() >= 2;
        this.j0 = z;
        ur0Var.setParentRenderNode(z ? ey0Var.getRenderNode() : null);
        my0Var.addView(ur0Var, euh.e(-1, -1, ex7.D1));
        ur0Var.setOnCloseClickListener(new mx0(this, (byte) 4));
        ur0Var.setOnCollapseClickListener(new mx0(this, (byte) 5));
        ur0Var.setOnMenuClickListener(new mx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = euh.e(-1, ex7.d3, 55);
        this.v0 = e2;
        my0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        ky0 ky0Var = new ky0(context, uleVar);
        this.b0 = ky0Var;
        ky0Var.setBackgroundColor(0);
        ky0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        ky0Var.setActionBarMenuOnItemClick(new xx0(this, b2));
        ky0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = euh.e(-1, -2, 49);
        this.c0 = e3;
        my0Var.addView(ky0Var, e3);
        ly0 ly0Var = new ly0(context, uleVar);
        this.I = ly0Var;
        my0Var.addView(ly0Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        fy0Var.setWebViewProgressListener(new px(this, b2));
        ey0Var.addView(fy0Var, euh.c(-1.0f, -1));
        ey0Var.setScrollListener(new mx0(this, (byte) 7));
        ey0Var.setScrollEndListener(new mx0(this, b3));
        ey0Var.setDelegate(new nx0(this));
        ey0Var.setIsKeyboardVisible(new nx0(this));
        r98 r98Var = new r98(context);
        this.x0 = r98Var;
        my0Var.addView(r98Var, euh.c(-1.0f, -1));
        setContentView(my0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        oz0 P = launchActivity != null ? launchActivity.P() : null;
        this.s = P;
        if (P != null) {
            nt0 nt0Var = new nt0(my0Var, (byte) 6);
            mx0 mx0Var = new mx0(this, (byte) 2);
            P.M.add(nt0Var);
            P.N.add(mx0Var);
            this.w = new kz0(P);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        wrb wrbVar;
        ArrayList<wrb> arrayList = zz6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                wrbVar = null;
                break;
            }
            wrb wrbVar2 = arrayList.get(i2);
            i2++;
            wrb wrbVar3 = wrbVar2;
            if (wrbVar3.bot_id == j) {
                wrbVar = wrbVar3;
                break;
            }
        }
        if (wrbVar == null) {
            return;
        }
        String a0 = fj6.a0(null, null, 2131752945, wrbVar.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = fj6.M0(2131752944, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(a0);
        alertDialog$Builder.j(fj6.M0(2131747363, null), new xg(i, j, wrbVar, runnable));
        nu8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(ule uleVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = yle.s(-16777216, yle.u0(yle.b5, uleVar));
            vbf vbfVar = new vbf() { // from class: qx0
                @Override // vbf
                public final Object a(Object obj) {
                    int s2 = yle.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", vbfVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", vbfVar.a(Integer.valueOf(yle.u0(yle.X5, uleVar))));
            int i = yle.U6;
            jSONObject.put("secondary_bg_color", vbfVar.a(Integer.valueOf(yle.u0(i, uleVar))));
            jSONObject.put("text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.A6, uleVar))));
            jSONObject.put("hint_color", vbfVar.a(Integer.valueOf(yle.u0(yle.B6, uleVar))));
            jSONObject.put("link_color", vbfVar.a(Integer.valueOf(yle.u0(yle.D6, uleVar))));
            jSONObject.put("button_color", vbfVar.a(Integer.valueOf(yle.u0(yle.xi, uleVar))));
            jSONObject.put("button_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.Bi, uleVar))));
            jSONObject.put("header_bg_color", vbfVar.a(Integer.valueOf(yle.u0(yle.m8, uleVar))));
            jSONObject.put("accent_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.k6, uleVar))));
            jSONObject.put("section_header_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.F6, uleVar))));
            jSONObject.put("subtitle_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.t6, uleVar))));
            jSONObject.put("destructive_text_color", vbfVar.a(Integer.valueOf(yle.u0(yle.j7, uleVar))));
            jSONObject.put("section_separator_color", vbfVar.a(Integer.valueOf(yle.u0(yle.X6, uleVar))));
            jSONObject.put("bottom_bar_bg_color", vbfVar.a(Integer.valueOf(yle.u0(i, uleVar))));
            return jSONObject;
        } catch (Exception e) {
            ug4.g(e, true);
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
            duration.setInterpolator(i63.f);
            this.X0.addUpdateListener(new kx0(this, color, i, b));
            this.X0.addListener(new qo(this, i, c == true ? 1 : 0));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        lx lxVar = this.c1;
        if (lxVar != null) {
            lxVar.b(nm.B(paint.getColor()) <= 0.721f, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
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
        this.j0 = z3 && !mk7.w1(this.L).r4.X1.f && apa.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            qz qzVar = ur0Var.e0;
            nm.r(qzVar);
            ur0Var.Q = z;
            if (!z2) {
                ur0Var.R.g(z, true);
            }
            ur0Var.invalidate();
            if (z) {
                nm.i3(qzVar, 2500L);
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
        if (!nm.S1() || nm.E || nm.R1()) {
            f = 0.0f;
        } else {
            int i = nm.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -nm.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -nm.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
        ey0 ey0Var = this.x;
        sza szaVar = ey0Var.w;
        if (szaVar != null) {
            szaVar.d();
        }
        sza szaVar2 = ey0Var.K;
        if (szaVar2 != null) {
            szaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        ey0 ey0Var2 = this.x;
        if (z) {
            ey0Var2.setTopActionBarOffsetY(-nm.M(24.0f));
        } else {
            ey0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - nm.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.l0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.k0 = f5;
        this.b0.setAlpha(1.0f - f5);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.x.setTranslationY(nm.V1(f3, f4, this.l0));
        this.x.setTranslationX(nm.V1(f2, 0.0f, this.l0));
        this.q0.setTranslationX(nm.V1(f, 0.0f, this.l0));
        this.r0.setAlpha(this.k0);
        this.f.invalidate();
        this.H.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.H.l(false, false);
        this.m0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new ay0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new by0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(i63.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        jy0 jy0Var = this.q0;
        Paint paint = jy0Var.a;
        jy0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new kx0(this, i2, i, b2));
            duration.addListener(new cy0(this, i2, i, b));
            duration.start();
        } else {
            jy0Var.d.a(i, true);
            this.W = i;
            h();
        }
        nm.t3(this, this.W, false, null);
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
        ofFloat.addListener(new y7((Object) this, z, (byte) 7));
        this.W0.addUpdateListener(new lx0(this, (byte) 0));
        this.W0.setInterpolator(i63.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = yle.A6;
            ule uleVar = this.J;
            int u0 = yle.u0(i, uleVar);
            ky0 ky0Var = this.b0;
            ky0Var.setTitleColor(u0);
            ky0Var.M(yle.u0(i, uleVar), false);
            ky0Var.L(yle.u0(yle.o8, uleVar), false);
            ky0Var.N(yle.u0(yle.A8, uleVar), false);
            ky0Var.O(yle.u0(yle.y8, uleVar), false, false);
            ky0Var.O(yle.u0(yle.z8, uleVar), true, false);
            ky0Var.P(yle.u0(yle.C5, uleVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        o41 o41Var;
        boolean z;
        ir0 c = ir0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        hr0 hr0Var = c.f;
        boolean z2 = true;
        if (hr0Var == null) {
            o41 o41Var2 = this.s0;
            if (o41Var2 != null) {
                o41Var2.b();
                this.s0 = null;
            }
        } else if ((!hr0Var.c() || hr0Var.l) && !hr0Var.k) {
            gr0 gr0Var = this.t0;
            if (gr0Var != null) {
                this.T0 = hr0Var;
                if (gr0Var.g(hr0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != hr0Var && (o41Var = this.s0) != null) {
                o41Var.b();
                this.s0 = null;
            }
            o41 o41Var3 = this.s0;
            if (o41Var3 == null || !o41Var3.m) {
                this.T0 = hr0Var;
                gr0 gr0Var2 = new gr0(getContext(), this.J);
                this.t0 = gr0Var2;
                o41 f = o41.f(this.u0, gr0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(hr0Var)) {
                this.s0 = null;
            }
            hr0Var.k = false;
            hr0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            hr0 hr0Var2 = (hr0) entry.getKey();
            a8Var.setText(hr0Var2.c);
            if (hr0Var2.c()) {
                Pair b = hr0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false) + " / " + nm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(nm.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(nm.j0(hr0Var2.g, false, false));
            }
            if (hr0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, nm.M(32.0f), 0);
            } else if (hr0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new s(this, hr0Var2, (byte) 25));
        }
        tr0 tr0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((hr0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (tr0Var.e != z) {
            tr0Var.e = z;
            tr0Var.invalidateSelf();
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
            if (((hr0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        gr0 gr0Var = this.t0;
        if (gr0Var == null) {
            return;
        }
        if (this.i0) {
            gr0Var.setArrow(nm.Y1(this.k0, nm.M(24.0f), nm.M(26.0f)));
        } else if (this.c > 0.5f) {
            gr0Var.setArrow(nm.M(24.0f));
        } else {
            gr0Var.setArrow(-1);
        }
    }

    public final void I() {
        ur0 ur0Var = this.r0;
        Rect rect = this.n;
        ur0Var.setInsets(rect);
        boolean z = this.i0;
        fy0 fy0Var = this.H;
        my0 my0Var = this.f;
        jy0 jy0Var = this.q0;
        if (z) {
            int i = (jy0Var == null || jy0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (jy0Var != null && jy0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = nm.M(46.0f);
            fy0Var.N(rect2, false);
            fy0Var.M(M, false);
            my0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            fy0Var.N(new Rect(0, 0, 0, 0), false);
            fy0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            oz0 oz0Var = this.s;
            my0Var.setPadding(i2, 0, i3, Math.max(i4, (oz0Var != null ? oz0Var.L : 0) + rect.bottom));
        }
        this.y.topMargin = nm.M(24.0f);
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
        ey0 ey0Var = this.x;
        if (!z3) {
            ey0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ey0Var.setTopActionBarOffsetY(-nm.M(24.0f));
            } else {
                ey0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + nm.m) - nm.M(24.0f));
            }
            ey0Var.setSwipeOffsetAnimationDisallowed(false);
            ey0Var.c();
            ey0Var.invalidate();
            ey0Var.requestLayout();
        }
        if (ey0Var != null) {
            ey0Var.setFullSize(p());
        }
        jy0Var.requestLayout();
        my0Var.requestLayout();
        ur0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !nm.S1() && so2.h(yle.v0(null, yle.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            my0 my0Var = this.f;
            int systemUiVisibility = my0Var.getSystemUiVisibility();
            my0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        dx0 webView;
        fy0 fy0Var = this.H;
        if (fy0Var == null || (webView = fy0Var.getWebView()) == null) {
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
            my0 my0Var = this.f;
            if (z) {
                attributes.flags |= i;
                jy0 jy0Var = this.q0;
                if ((jy0Var == null || jy0Var.getTotalHeight() <= 0) && !my0Var.b0) {
                    my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // uz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // uz0
    public final nz0 c() {
        nz0 nz0Var = new nz0();
        nz0Var.q = this.V;
        nz0Var.p = this.z0;
        nz0Var.n = this.Z;
        nz0Var.o = this.a0;
        nz0Var.r = this.U.getColor();
        nz0Var.a = this.A0;
        fy0 fy0Var = this.H;
        nz0Var.t = fy0Var != null && fy0Var.R;
        nz0Var.D = yle.I.o();
        nz0Var.x = fy0Var != null ? fy0Var.getUrlLoaded() : null;
        nz0Var.e = fy0Var != null && fy0Var.x0;
        nz0Var.f = fy0Var != null ? fy0Var.getTrustedOrigin() : null;
        ey0 ey0Var = this.x;
        nz0Var.j = (ey0Var != null && ey0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        nz0Var.z = this.i0;
        nz0Var.A = this.j0;
        Boolean bool = this.E0;
        nz0Var.B = bool == null ? this.D0 : bool.booleanValue();
        nz0Var.k = ey0Var != null ? ey0Var.getOffsetY() : Float.MAX_VALUE;
        nz0Var.C = this.F0;
        nz0Var.u = this.B0;
        nz0Var.y = this.w0;
        nz0Var.v = this.g0;
        nz0Var.l = ey0Var == null || ey0Var.Q;
        nz0Var.w = this.q0.e;
        nz0Var.s = this.W;
        qt0 qt0Var = this.G0;
        if (qt0Var != null) {
            qt0Var.b();
        }
        nz0Var.K = this.G0;
        dx0 webView = fy0Var != null ? fy0Var.getWebView() : null;
        if (webView != null) {
            fy0Var.J();
            nz0Var.b = webView;
            nz0Var.d = fy0Var.getBotProxy();
            nz0Var.g = webView.getWidth();
            nz0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        nz0Var.G = z;
        if (z) {
            nz0Var.H = this.b1;
        }
        nz0Var.L = this.H0;
        this.I0 = nz0Var;
        return nz0Var;
    }

    @Override // uz0
    public final vz0 d() {
        return this.f;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != ex7.w4) {
            if (i == ex7.Q3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(yle.u0(yle.X5, this.J), ex7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // uz0
    public final int e(int i) {
        return so2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = yle.I.o();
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
        my0 my0Var = this.f;
        if (my0Var != null) {
            my0Var.invalidate();
        }
    }

    public final void i() {
        if (this.c1 == null) {
            lx lxVar = new lx(getContext());
            this.c1 = lxVar;
            this.x.addView(lxVar, euh.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new rx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            nm.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // uz0
    public final boolean j() {
        return false;
    }

    @Override // uz0
    public final boolean k(iz0 iz0Var) {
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
        nm.r(this.y0);
        ex7.f(this.L).n(this, ex7.B1);
        ex7.f(this.L).n(this, ex7.Q3);
        ex7.e().n(this, ex7.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            sza szaVar = this.d;
            if (szaVar != null) {
                szaVar.m.i = 0.0d;
                szaVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            jy0 jy0Var = this.q0;
            if (jy0Var != null) {
                jy0Var.animate().translationY(jy0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(i63.h).start();
            }
            this.H.f();
            ey0 ey0Var = this.x;
            int height = ey0Var.getHeight() + (jy0Var != null ? jy0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            ey0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? nm.M(200.0f) : 0), true, new mx0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        return ownerActivity == null ? nm.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        t0g t0gVar = this.A0;
        return t0gVar != null && t0gVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            sza szaVar = new sza(this, f1);
            tza tzaVar = new tza();
            tzaVar.b(1200.0f);
            tzaVar.a(1.0f);
            szaVar.m = tzaVar;
            this.d = szaVar;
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
        jy0 jy0Var;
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
        my0 my0Var = this.f;
        my0Var.setFitsSystemWindows(true);
        my0Var.setSystemUiVisibility(1792);
        my0Var.setOnApplyWindowInsetsListener(new ux0(this, (byte) 0));
        if (!this.i0 || ((jy0Var = this.q0) != null && jy0Var.getTotalHeight() > 0)) {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() & (-3));
        } else {
            my0Var.setSystemUiVisibility(my0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            nm.n3(this, so2.h(this.W) >= 0.7210000157356262d);
        }
        ex7.e().b(this, ex7.w4);
        ex7.f(this.L).b(this, ex7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        sza szaVar = this.d;
        if (szaVar != null) {
            szaVar.d();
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
        y3g y3gVar = b4g.h(view, windowInsets).a;
        ex5 f = y3gVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        ex5 f2 = y3gVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = nm.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = nm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = y3gVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= nm.M(20.0f)) {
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

    @Override // uz0
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            mvc mvcVar = null;
            this.E0 = null;
            TLObject tLObject = this.A0.q;
            if (tLObject instanceof m5d) {
                m5d m5dVar = (m5d) tLObject;
                this.O = m5dVar.query_id;
                str = m5dVar.url;
                z = m5dVar.same_origin;
                this.E0 = Boolean.valueOf(m5dVar.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(m5dVar.fullscreen, !z2, this.j0);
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
                zz6 e0 = zz6.e0(this.L);
                long j = this.A0.c;
                k2d b2 = e0.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null && b2.bot) {
                    int max2 = e0.getUserConfig().K != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().K) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= e0.p1.size()) {
                            break;
                        }
                        mvc mvcVar2 = (mvc) e0.p1.get(i);
                        if (mvcVar2.peer.user_id == j) {
                            mvcVar = mvcVar2;
                            break;
                        }
                        i++;
                    }
                    if (mvcVar == null) {
                        mvcVar = new mvc();
                        llc llcVar = new llc();
                        mvcVar.peer = llcVar;
                        llcVar.user_id = j;
                        e0.p1.add(mvcVar);
                    }
                    mvcVar.rating = Math.exp(max2 / e0.getMessagesController().X2) + mvcVar.rating;
                    Collections.sort(e0.p1, new wf6((byte) 11));
                    if (e0.p1.size() > 20) {
                        sh4.v(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new py6(e0, j, 2, mvcVar.rating));
                    e0.getNotificationCenter().k(ex7.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            nm.i3(this.y0, max);
            ey0 ey0Var = this.x;
            if (ey0Var != null) {
                ey0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (nm.O1(getContext())) {
            E(true);
            my0 my0Var = this.f;
            my0Var.setAlpha(0.0f);
            my0Var.addOnLayoutChangeListener(new zx0(this, (byte) 0));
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
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    public final boolean v() {
        if (!this.w0) {
            m(false);
            return true;
        }
        k2d b2 = mk7.w1(this.L).b2(Long.valueOf(this.M));
        String m = b2 != null ? jx2.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = m;
        zeVar.X = fj6.M0(2131752860, null);
        alertDialog$Builder.j(fj6.M0(2131752859, null), new nx0(this));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        zeVar.show();
        ((TextView) zeVar.d(-1)).setTextColor(yle.u0(yle.k7, this.J));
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
        wrb wrbVar;
        int i;
        ArrayList arrayList;
        int i2;
        int intValue;
        Integer num;
        int i3;
        boolean o = o();
        k2d b2 = mk7.w1(this.L).b2(Long.valueOf(this.M));
        ArrayList<wrb> arrayList2 = zz6.e0(this.L).b.bots;
        int size = arrayList2.size();
        byte b = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                wrbVar = null;
                break;
            }
            wrb wrbVar2 = arrayList2.get(i4);
            i4++;
            wrbVar = wrbVar2;
            if (wrbVar.bot_id == this.M) {
                break;
            }
        }
        h16 h16Var = this.S0;
        if (h16Var != null) {
            h16Var.v();
        }
        h16 J = h16.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = ir0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b3 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            h16 M = J.M();
            M.b(R.drawable.msg_arrow_back, fj6.M0(2131753710, null), new hp1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                hr0 hr0Var = (hr0) obj;
                String str = hr0Var.c;
                sd sdVar = new sd(b3);
                ule uleVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        a8Var.c(yle.y8, yle.z8);
                        num = M.E0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.i(0.12f, yle.y8);
                        }
                        a8Var.setOnClickListener(new vo1(M, sdVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(nm.M(i3));
                            M.r(a8Var, euh.o(M.j0, -2));
                        } else {
                            M.r(a8Var, euh.o(-1, -2));
                        }
                    } else {
                        intValue = yle.u0(yle.y8, uleVar);
                    }
                    Integer num3 = M.D0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(yle.z8, uleVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new vo1(M, sdVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(hr0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b3 = 10;
            }
            i = -1;
            G();
            M.j0 = nm.M(180.0f);
            J.b(R.drawable.menu_download_round, fj6.M0(2131753049, null), new d30(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, fj6.M0(2131752855, null), new mx0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, fj6.M0(2131752840, null), new mx0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, fj6.M0(2131752854, null), new s9f(this, o, (byte) 5), false);
        J.l(R.drawable.msg_home, fj6.M0(2131754383, null), new mx0(this, (byte) 11), this.P0 == null && b2 != null && b2.bot_has_main_app);
        J.l(R.drawable.menu_intro, fj6.M0(2131752837, null), new mx0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, fj6.M0(2131752853, null), new mx0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, fj6.M0(2131752858, null), new mx0(this, (byte) 14), this.P0 == null && wrbVar != null && (wrbVar.show_in_side_menu || wrbVar.show_in_attach_menu));
        if (this.V != yle.v0(null, yle.X5, false)) {
            int i6 = nm.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = nm.B(i6) >= 0.721f ? -16777216 : i;
            int q1 = yle.q1(0.85f, i7);
            int q12 = yle.q1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof a8) {
                    a8 a8Var2 = (a8) z;
                    a8Var2.d(i7, q1);
                    a8Var2.setSelectorColor(q12);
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

    public final void x(e eVar, t0g t0gVar) {
        k2d b2;
        CharSequence charSequence;
        k2d k2dVar;
        r6 r6Var;
        ky0 ky0Var;
        wrb wrbVar;
        r6 r6Var2;
        g8c q1;
        g8c n1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.A0 = t0gVar;
        int i = t0gVar.a;
        this.L = i;
        this.N = t0gVar.b;
        this.M = t0gVar.c;
        this.P = t0gVar.h;
        this.Q = t0gVar.i;
        String str = t0gVar.e;
        this.R = str;
        boolean z3 = t0gVar.g == 6;
        if (z3) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = mk7.w1(i).b2(Long.valueOf(this.M));
            charSequence = faf.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(nm.M(20.0f));
            charSequence = oz3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        ky0 ky0Var2 = this.b0;
        ky0Var2.setTitle(charSequence);
        l2d c2 = z3 ? null : mk7.w1(this.L).c2(this.M);
        byte b = 2;
        ule uleVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (k2dVar = c2.user) != null && k2dVar.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            ane.x(ky0Var2.getTitleTextView(), this.Q0, yle.xi, uleVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(ex7.d4);
            ky0Var2.getTitleTextView().setDrawablePadding(nm.M(2.0f));
            ky0Var2.getTitleTextView().i(new zm5(this, b));
        }
        ur0 ur0Var = this.r0;
        if (ur0Var != null) {
            String r = z3 ? t0gVar.e : faf.r(b2);
            boolean z4 = b2 != null && b2.verified;
            ur0Var.a0 = new mie(r, 13.0f, nm.o());
            if (z4) {
                ur0Var.b0 = ur0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                ur0Var.c0 = ur0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                ur0Var.b0 = null;
                ur0Var.c0 = null;
            }
        }
        r6 y = ky0Var2.y();
        y.removeAllViews();
        ArrayList<wrb> arrayList = zz6.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        ky0 ky0Var3 = ky0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = y;
                ky0Var = ky0Var3;
                wrbVar = null;
                break;
            }
            wrb wrbVar2 = arrayList.get(i2);
            i2++;
            wrbVar = wrbVar2;
            r6Var = y;
            ky0Var = ky0Var3;
            if (wrbVar.bot_id == this.M) {
                break;
            }
            y = r6Var;
            ky0Var3 = ky0Var;
        }
        if (!this.J0 && !z3) {
            if (c2 != null) {
                wsb wsbVar = c2.bot_info;
                if (wsbVar == null || (botappsettings = wsbVar.app_settings) == null) {
                    z = false;
                } else {
                    z = false;
                    g(botappsettings, false);
                }
                z2 = true;
            } else {
                z = false;
                z2 = true;
                mk7.w1(this.L).i3(b2, 0, true, new px0(this, true ? 1 : 0));
            }
            if (t0gVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        tr0 tr0Var = new tr0(getContext());
        this.f0 = tr0Var;
        r7 c = r6Var2.c(0, tr0Var);
        this.e0 = c;
        c.setOnClickListener(new rx0(this, (byte) 1));
        ky0Var.setActionBarMenuOnItemClick(new xx0(this, (byte) 0));
        JSONObject u = u(uleVar, false);
        fy0 fy0Var = this.H;
        fy0Var.setBotUser(b2);
        if (!z3) {
            fy0Var.p(this.L, this.M);
            k2d k2dVar2 = t0gVar.m;
            if (wrbVar != null && wrbVar.show_in_side_menu) {
                zz6.e0(this.L);
                if (!zz6.C0(zz6.i2 ? 1 : 0, this.M)) {
                    if (k2dVar2 == null) {
                        k2dVar2 = mk7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (k2dVar2 != null && k2dVar2.photo != null) {
                        pg4.I(this.L);
                        if (!pg4.M(k2dVar2.photo.photo_small, null, true, true).exists()) {
                            zz6.e0(this.L).o1(au5.l(this.L, 1, k2dVar2), 0);
                        }
                    }
                }
            }
        }
        if (t0gVar.q != null) {
            s();
            return;
        }
        int i3 = t0gVar.g;
        int i4 = ex7.B1;
        switch (i3) {
            case 0:
                f5e f5eVar = new f5e();
                f5eVar.peer = mk7.w1(this.L).n1(this.N);
                f5eVar.bot = mk7.w1(this.L).s1(this.M);
                f5eVar.platform = "android";
                f5eVar.compact = t0gVar.o;
                f5eVar.fullscreen = t0gVar.p;
                String str2 = t0gVar.f;
                if (str2 != null) {
                    f5eVar.url = str2;
                }
                if (this.P != 0) {
                    oha.B(this.L);
                    int i5 = this.P;
                    m9c m9cVar = new m9c();
                    m9cVar.reply_to_msg_id = i5;
                    f5eVar.reply_to = m9cVar;
                    if (this.Q != 0) {
                        m9cVar.monoforum_peer_id = mk7.w1(this.L).n1(this.Q);
                        f5eVar.reply_to.flags |= 32;
                    }
                } else if (this.Q != 0) {
                    s9c s9cVar = new s9c();
                    f5eVar.reply_to = s9cVar;
                    s9cVar.monoforum_peer_id = mk7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    d0c d0cVar = new d0c();
                    f5eVar.theme_params = d0cVar;
                    d0cVar.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(f5eVar, new jx0(this, (byte) 4));
                ex7.f(this.L).b(this, i4);
                break;
            case 1:
                d5e d5eVar = new d5e();
                d5eVar.from_switch_webview = (t0gVar.n & 1) != 0;
                d5eVar.bot = mk7.w1(this.L).s1(this.M);
                d5eVar.platform = "android";
                d5eVar.from_side_menu = (t0gVar.n & 2) != 0;
                d5eVar.compact = t0gVar.o;
                d5eVar.fullscreen = t0gVar.p;
                if (u != null) {
                    d0c d0cVar2 = new d0c();
                    d5eVar.theme_params = d0cVar2;
                    d0cVar2.data = u.toString();
                }
                if (!TextUtils.isEmpty(t0gVar.f)) {
                    d5eVar.url = t0gVar.f;
                }
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    d5eVar.start_param = t0gVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(d5eVar, new jx0(this, (byte) 3));
                break;
            case 2:
                f5e f5eVar2 = new f5e();
                f5eVar2.bot = mk7.w1(this.L).s1(this.M);
                f5eVar2.peer = mk7.w1(this.L).n1(this.M);
                f5eVar2.platform = "android";
                f5eVar2.compact = t0gVar.o;
                f5eVar2.fullscreen = t0gVar.p;
                f5eVar2.url = t0gVar.f;
                if (u != null) {
                    d0c d0cVar3 = new d0c();
                    f5eVar2.theme_params = d0cVar3;
                    d0cVar3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(f5eVar2, new jx0(this, (byte) 2));
                ex7.f(this.L).b(this, i4);
                break;
            case 3:
                z4e z4eVar = new z4e();
                p4c p4cVar = new p4c();
                qsb qsbVar = t0gVar.j;
                p4cVar.id = qsbVar.id;
                p4cVar.access_hash = qsbVar.access_hash;
                z4eVar.app = p4cVar;
                z4eVar.write_allowed = t0gVar.k;
                z4eVar.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    q1 = yv1Var.i() != null ? mk7.q1(yv1Var.i()) : mk7.o1(yv1Var.e);
                } else {
                    q1 = mk7.q1(t0gVar.m);
                }
                z4eVar.peer = q1;
                z4eVar.compact = t0gVar.o;
                z4eVar.fullscreen = t0gVar.p;
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    z4eVar.start_param = t0gVar.l;
                }
                if (u != null) {
                    d0c d0cVar4 = new d0c();
                    z4eVar.theme_params = d0cVar4;
                    d0cVar4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(z4eVar, new jx0(this, (byte) 5), 66);
                break;
            case 4:
                c5e c5eVar = new c5e();
                c5eVar.bot = mk7.w1(this.L).s1(t0gVar.c);
                c5eVar.platform = "android";
                if (eVar instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar;
                    n1 = yv1Var2.i() != null ? mk7.q1(yv1Var2.i()) : mk7.o1(yv1Var2.e);
                } else {
                    n1 = mk7.w1(this.L).n1(t0gVar.b);
                }
                c5eVar.peer = n1;
                c5eVar.compact = t0gVar.o;
                c5eVar.fullscreen = t0gVar.p;
                if (!TextUtils.isEmpty(t0gVar.l)) {
                    c5eVar.start_param = t0gVar.l;
                }
                if (u != null) {
                    d0c d0cVar5 = new d0c();
                    c5eVar.theme_params = d0cVar5;
                    d0cVar5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(c5eVar, new jx0(this, (byte) 0), 66);
                break;
            case 5:
                a5e a5eVar = new a5e();
                a5eVar.platform = "android";
                a5eVar.query_id = t0gVar.d;
                if (u != null) {
                    d0c d0cVar6 = new d0c();
                    a5eVar.theme_params = d0cVar6;
                    d0cVar6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(a5eVar, new lc((byte) 0), new d(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    fy0Var.q(this.L, t0gVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        yle.a(0.35f, -0.1f, i);
        final ix0 ix0Var = new ix0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = (SparseIntArray) ix0Var.b;
        ule uleVar = this.J;
        ix0Var.m(sparseIntArray, i3, uleVar);
        this.Z = z;
        this.X = so2.h(i) < 0.7210000157356262d;
        ix0Var.m((SparseIntArray) ix0Var.c, this.Z ? i : 0, uleVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = so2.f(floatValue, i2, i);
                    ny0 ny0Var = ny0.this;
                    ny0Var.V = f;
                    ny0Var.h();
                    my0 my0Var = ny0Var.f;
                    my0Var.invalidate();
                    ky0 ky0Var = ny0Var.b0;
                    ky0Var.setBackgroundColor(ny0Var.V);
                    ix0 ix0Var2 = ix0Var;
                    ix0Var2.j(ky0Var, floatValue);
                    ny0Var.a = ix0Var2.c(yle.rj);
                    my0Var.invalidate();
                }
            });
            duration.addListener(new dy0(this, i2, i, ix0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            my0 my0Var = this.f;
            my0Var.invalidate();
            int i4 = this.V;
            ky0 ky0Var = this.b0;
            ky0Var.setBackgroundColor(i4);
            ix0Var.j(ky0Var, 1.0f);
            this.a = ix0Var.c(yle.rj);
            my0Var.invalidate();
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
            nm.h2(n());
        } else {
            nm.P3(n());
        }
    }

    @Override // uz0
    public final void b(boolean z) {
    }
}
