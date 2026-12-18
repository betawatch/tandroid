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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ty0 extends Dialog implements r18, a01 {
    public static final HashSet e1 = new HashSet();
    public static final q3b f1;
    public static int g1;
    public tkd A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public tt0 G0;
    public final ly0 H;
    public boolean H0;
    public final ry0 I;
    public uz0 I0;
    public final f6c J;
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
    public q6c P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public y56 S0;
    public final Paint T;
    public kr0 T0;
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
    public final qy0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public bx c1;
    public j7b d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final sy0 f;
    public wr0 f0;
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
    public final py0 q0;
    public int r;
    public final xr0 r0;
    public final vz0 s;
    public w41 s0;
    public jr0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final rz0 w;
    public boolean w0;
    public final ky0 x;
    public final me8 x0;
    public final FrameLayout.LayoutParams y;
    public final sx0 y0;
    public int z0;

    static {
        q3b q3bVar = new q3b(new pn0((byte) 10), new pn0((byte) 11));
        q3bVar.c = 100.0f;
        f1 = q3bVar;
        g1 = 0;
    }

    public ty0(Context context, f6c f6cVar) {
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
        this.y0 = new sx0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = f6cVar;
        int v0 = j6c.v0(null, j6c.rj, false);
        this.b = v0;
        this.a = v0;
        ky0 ky0Var = new ky0(b, context, this);
        this.x = ky0Var;
        ky0Var.setAllowFullSizeSwipe(true);
        ky0Var.setShouldWaitWebViewScroll(true);
        int i = j6c.X5;
        ly0 ly0Var = new ly0(this, context, f6cVar, j6c.u0(i, f6cVar), (byte) 0);
        this.H = ly0Var;
        ly0Var.setOnVerifiedAge(this.P0);
        ly0Var.setDelegate(new oy0(this, context, f6cVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(cm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = j6c.u0(i, f6cVar);
        int u0 = j6c.u0(j6c.U6, f6cVar);
        this.W = u0;
        cm.r3(this, u0, false, null);
        sy0 sy0Var = new sy0(this, context);
        this.f = sy0Var;
        sy0Var.setDelegate(new ux0(this, b));
        FrameLayout.LayoutParams e = zdf.e(-1, -1, 49);
        this.y = e;
        sy0Var.addView(ky0Var, e);
        py0 py0Var = new py0(this, getContext(), f6cVar);
        this.q0 = py0Var;
        py0Var.setOnButtonClickListener(new vx0(this, b));
        py0Var.setOnResizeListener(new sx0(this, (byte) 3));
        sy0Var.addView(py0Var, zdf.e(-1, -2, 81));
        xr0 xr0Var = new xr0(getContext());
        this.r0 = xr0Var;
        xr0Var.setAlpha(0.0f);
        byte b3 = 8;
        xr0Var.setVisibility(8);
        boolean z = !ep7.s1(this.L).q4.P1.f && hwa.o() >= 2;
        this.j0 = z;
        xr0Var.setParentRenderNode(z ? ky0Var.getRenderNode() : null);
        sy0Var.addView(xr0Var, zdf.e(-1, -1, v18.D1));
        xr0Var.setOnCloseClickListener(new sx0(this, (byte) 4));
        xr0Var.setOnCollapseClickListener(new sx0(this, (byte) 5));
        xr0Var.setOnMenuClickListener(new sx0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = zdf.e(-1, v18.d3, 55);
        this.v0 = e2;
        sy0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        qy0 qy0Var = new qy0(context, f6cVar);
        this.b0 = qy0Var;
        qy0Var.setBackgroundColor(0);
        qy0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        qy0Var.setActionBarMenuOnItemClick(new dy0(this, b2));
        qy0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = zdf.e(-1, -2, 49);
        this.c0 = e3;
        sy0Var.addView(qy0Var, e3);
        ry0 ry0Var = new ry0(context, f6cVar);
        this.I = ry0Var;
        sy0Var.addView(ry0Var, zdf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ly0Var.setWebViewProgressListener(new fx(this, b2));
        ky0Var.addView(ly0Var, zdf.c(-1.0f, -1));
        ky0Var.setScrollListener(new sx0(this, (byte) 7));
        ky0Var.setScrollEndListener(new sx0(this, b3));
        ky0Var.setDelegate(new tx0(this));
        ky0Var.setIsKeyboardVisible(new tx0(this));
        me8 me8Var = new me8(context);
        this.x0 = me8Var;
        sy0Var.addView(me8Var, zdf.c(-1.0f, -1));
        setContentView(sy0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.L1;
        vz0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            rt0 rt0Var = new rt0(sy0Var, (byte) 4);
            sx0 sx0Var = new sx0(this, (byte) 2);
            O.M.add(rt0Var);
            O.N.add(sx0Var);
            this.w = new rz0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(i).b.bots;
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
        String a0 = on6.a0(null, null, 2131752977, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = on6.M0(2131752976, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(a0);
        alertDialog$Builder.j(on6.M0(2131747437, null), new bg(i, j, tL_attachMenuBot, runnable));
        wz8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public static JSONObject u(f6c f6cVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = j6c.s(-16777216, j6c.u0(j6c.b5, f6cVar));
            zvc zvcVar = new zvc() { // from class: wx0
                @Override // zvc
                public final Object a(Object obj) {
                    int s2 = j6c.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", zvcVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.X5, f6cVar))));
            int i = j6c.U6;
            jSONObject.put("secondary_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(i, f6cVar))));
            jSONObject.put("text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.A6, f6cVar))));
            jSONObject.put("hint_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.B6, f6cVar))));
            jSONObject.put("link_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.D6, f6cVar))));
            jSONObject.put("button_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.xi, f6cVar))));
            jSONObject.put("button_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.Bi, f6cVar))));
            jSONObject.put("header_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.m8, f6cVar))));
            jSONObject.put("accent_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.k6, f6cVar))));
            jSONObject.put("section_header_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.F6, f6cVar))));
            jSONObject.put("subtitle_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.t6, f6cVar))));
            jSONObject.put("destructive_text_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.j7, f6cVar))));
            jSONObject.put("section_separator_color", zvcVar.a(Integer.valueOf(j6c.u0(j6c.X6, f6cVar))));
            jSONObject.put("bottom_bar_bg_color", zvcVar.a(Integer.valueOf(j6c.u0(i, f6cVar))));
            return jSONObject;
        } catch (Exception e) {
            pj4.g(e, true);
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
            duration.setInterpolator(i83.f);
            this.X0.addUpdateListener(new qx0(this, color, i, b));
            this.X0.addListener(new fo(this, i, c == true ? 1 : 0));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        bx bxVar = this.c1;
        if (bxVar != null) {
            bxVar.b(cm.B(paint.getColor()) <= 0.721f, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            ky0 ky0Var = this.x;
            if (ky0Var != null) {
                ky0Var.setFullSize(p());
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
        this.j0 = z3 && !ep7.s1(this.L).q4.P1.f && hwa.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        xr0 xr0Var = this.r0;
        if (xr0Var != null) {
            a00 a00Var = xr0Var.e0;
            cm.r(a00Var);
            xr0Var.Q = z;
            if (!z2) {
                xr0Var.R.f(z, true);
            }
            xr0Var.invalidate();
            if (z) {
                cm.g3(a00Var, 2500L);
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
        if (!cm.R1() || cm.E || cm.Q1()) {
            f = 0.0f;
        } else {
            int i = cm.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -cm.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -cm.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + cm.m) - cm.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
        ky0 ky0Var = this.x;
        j7b j7bVar = ky0Var.w;
        if (j7bVar != null) {
            j7bVar.d();
        }
        j7b j7bVar2 = ky0Var.K;
        if (j7bVar2 != null) {
            j7bVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        ky0 ky0Var2 = this.x;
        if (z) {
            ky0Var2.setTopActionBarOffsetY(-cm.M(24.0f));
        } else {
            ky0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - cm.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.l0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.k0 = f5;
        this.b0.setAlpha(1.0f - f5);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.x.setTranslationY(cm.U1(f3, f4, this.l0));
        this.x.setTranslationX(cm.U1(f2, 0.0f, this.l0));
        this.q0.setTranslationX(cm.U1(f, 0.0f, this.l0));
        this.r0.setAlpha(this.k0);
        this.f.invalidate();
        this.H.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.H.l(false, false);
        this.m0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new gy0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new hy0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(i83.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        py0 py0Var = this.q0;
        Paint paint = py0Var.a;
        py0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new qx0(this, i2, i, b2));
            duration.addListener(new iy0(this, i2, i, b));
            duration.start();
        } else {
            py0Var.d.a(i, true);
            this.W = i;
            h();
        }
        cm.r3(this, this.W, false, null);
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
        this.W0.addUpdateListener(new rx0(this, (byte) 0));
        this.W0.setInterpolator(i83.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = j6c.A6;
            f6c f6cVar = this.J;
            int u0 = j6c.u0(i, f6cVar);
            qy0 qy0Var = this.b0;
            qy0Var.setTitleColor(u0);
            qy0Var.J(j6c.u0(i, f6cVar), false);
            qy0Var.I(j6c.u0(j6c.o8, f6cVar), false);
            qy0Var.K(j6c.u0(j6c.A8, f6cVar), false);
            qy0Var.M(j6c.u0(j6c.y8, f6cVar), false, false);
            qy0Var.M(j6c.u0(j6c.z8, f6cVar), true, false);
            qy0Var.N(j6c.u0(j6c.C5, f6cVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        w41 w41Var;
        boolean z;
        lr0 c = lr0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        kr0 kr0Var = c.f;
        boolean z2 = true;
        if (kr0Var == null) {
            w41 w41Var2 = this.s0;
            if (w41Var2 != null) {
                w41Var2.b();
                this.s0 = null;
            }
        } else if ((!kr0Var.c() || kr0Var.l) && !kr0Var.k) {
            jr0 jr0Var = this.t0;
            if (jr0Var != null) {
                this.T0 = kr0Var;
                if (jr0Var.g(kr0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != kr0Var && (w41Var = this.s0) != null) {
                w41Var.b();
                this.s0 = null;
            }
            w41 w41Var3 = this.s0;
            if (w41Var3 == null || !w41Var3.m) {
                this.T0 = kr0Var;
                jr0 jr0Var2 = new jr0(getContext(), this.J);
                this.t0 = jr0Var2;
                w41 f = w41.f(this.u0, jr0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(kr0Var)) {
                this.s0 = null;
            }
            kr0Var.k = false;
            kr0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            kr0 kr0Var2 = (kr0) entry.getKey();
            c8Var.setText(kr0Var2.c);
            if (kr0Var2.c()) {
                Pair b = kr0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(cm.j0(((Long) obj).longValue(), false, false) + " / " + cm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(cm.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(cm.j0(kr0Var2.g, false, false));
            }
            if (kr0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, cm.M(32.0f), 0);
            } else if (kr0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, kr0Var2, (byte) 25));
        }
        wr0 wr0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((kr0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (wr0Var.e != z) {
            wr0Var.e = z;
            wr0Var.invalidateSelf();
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
            if (((kr0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        jr0 jr0Var = this.t0;
        if (jr0Var == null) {
            return;
        }
        if (this.i0) {
            jr0Var.setArrow(cm.X1(this.k0, cm.M(24.0f), cm.M(26.0f)));
        } else if (this.c > 0.5f) {
            jr0Var.setArrow(cm.M(24.0f));
        } else {
            jr0Var.setArrow(-1);
        }
    }

    public final void I() {
        xr0 xr0Var = this.r0;
        Rect rect = this.n;
        xr0Var.setInsets(rect);
        boolean z = this.i0;
        ly0 ly0Var = this.H;
        sy0 sy0Var = this.f;
        py0 py0Var = this.q0;
        if (z) {
            int i = (py0Var == null || py0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (py0Var != null && py0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = cm.M(46.0f);
            ly0Var.N(rect2, false);
            ly0Var.M(M, false);
            sy0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            ly0Var.N(new Rect(0, 0, 0, 0), false);
            ly0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            vz0 vz0Var = this.s;
            sy0Var.setPadding(i2, 0, i3, Math.max(i4, (vz0Var != null ? vz0Var.L : 0) + rect.bottom));
        }
        this.y.topMargin = cm.M(24.0f);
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
        ky0 ky0Var = this.x;
        if (!z3) {
            ky0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                ky0Var.setTopActionBarOffsetY(-cm.M(24.0f));
            } else {
                ky0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + cm.m) - cm.M(24.0f));
            }
            ky0Var.setSwipeOffsetAnimationDisallowed(false);
            ky0Var.c();
            ky0Var.invalidate();
            ky0Var.requestLayout();
        }
        if (ky0Var != null) {
            ky0Var.setFullSize(p());
        }
        py0Var.requestLayout();
        sy0Var.requestLayout();
        xr0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !cm.R1() && lq2.h(j6c.v0(null, j6c.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            sy0 sy0Var = this.f;
            int systemUiVisibility = sy0Var.getSystemUiVisibility();
            sy0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        ix0 webView;
        ly0 ly0Var = this.H;
        if (ly0Var == null || (webView = ly0Var.getWebView()) == null) {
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
            sy0 sy0Var = this.f;
            if (z) {
                attributes.flags |= i;
                py0 py0Var = this.q0;
                if ((py0Var == null || py0Var.getTotalHeight() <= 0) && !sy0Var.b0) {
                    sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // a01
    public final void a(boolean z) {
        m(false);
    }

    @Override // a01
    public final uz0 c() {
        uz0 uz0Var = new uz0();
        uz0Var.q = this.V;
        uz0Var.p = this.z0;
        uz0Var.n = this.Z;
        uz0Var.o = this.a0;
        uz0Var.r = this.U.getColor();
        uz0Var.a = this.A0;
        ly0 ly0Var = this.H;
        uz0Var.t = ly0Var != null && ly0Var.R;
        uz0Var.D = j6c.I.o();
        uz0Var.x = ly0Var != null ? ly0Var.getUrlLoaded() : null;
        uz0Var.e = ly0Var != null && ly0Var.x0;
        uz0Var.f = ly0Var != null ? ly0Var.getTrustedOrigin() : null;
        ky0 ky0Var = this.x;
        uz0Var.j = (ky0Var != null && ky0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        uz0Var.z = this.i0;
        uz0Var.A = this.j0;
        Boolean bool = this.E0;
        uz0Var.B = bool == null ? this.D0 : bool.booleanValue();
        uz0Var.k = ky0Var != null ? ky0Var.getOffsetY() : Float.MAX_VALUE;
        uz0Var.C = this.F0;
        uz0Var.u = this.B0;
        uz0Var.y = this.w0;
        uz0Var.v = this.g0;
        uz0Var.l = ky0Var == null || ky0Var.Q;
        uz0Var.w = this.q0.e;
        uz0Var.s = this.W;
        tt0 tt0Var = this.G0;
        if (tt0Var != null) {
            tt0Var.b();
        }
        uz0Var.K = this.G0;
        ix0 webView = ly0Var != null ? ly0Var.getWebView() : null;
        if (webView != null) {
            ly0Var.J();
            uz0Var.b = webView;
            uz0Var.d = ly0Var.getBotProxy();
            uz0Var.g = webView.getWidth();
            uz0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        uz0Var.G = z;
        if (z) {
            uz0Var.H = this.b1;
        }
        uz0Var.L = this.H0;
        this.I0 = uz0Var;
        return uz0Var;
    }

    @Override // a01
    public final b01 d() {
        return this.f;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != v18.s4) {
            if (i == v18.N3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(j6c.u0(j6c.X5, this.J), v18.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // a01
    public final int e(int i) {
        return lq2.f(this.V0, i, this.W);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = j6c.I.o();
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
        if (!this.U0 && (launchActivity = LaunchActivity.L1) != null) {
            launchActivity.G(true, true, true);
        }
        sy0 sy0Var = this.f;
        if (sy0Var != null) {
            sy0Var.invalidate();
        }
    }

    @Override // a01
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.c1 == null) {
            bx bxVar = new bx(getContext());
            this.c1 = bxVar;
            this.x.addView(bxVar, zdf.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new xx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            cm.W3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // a01
    public final boolean k(pz0 pz0Var) {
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
        cm.r(this.y0);
        v18.f(this.L).n(this, v18.B1);
        v18.f(this.L).n(this, v18.N3);
        v18.e().n(this, v18.s4);
        if (z && ((launchActivity = LaunchActivity.L1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            j7b j7bVar = this.d;
            if (j7bVar != null) {
                j7bVar.m.i = 0.0d;
                j7bVar.h();
            }
            LaunchActivity.L1.A0.b(this);
        } else {
            py0 py0Var = this.q0;
            if (py0Var != null) {
                py0Var.animate().translationY(py0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(i83.h).start();
            }
            this.H.f();
            ky0 ky0Var = this.x;
            int height = ky0Var.getHeight() + (py0Var != null ? py0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            ky0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? cm.M(200.0f) : 0), true, new sx0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.L1;
        }
        return ownerActivity == null ? cm.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        tkd tkdVar = this.A0;
        return tkdVar != null && tkdVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            j7b j7bVar = new j7b(this, f1);
            k7b k7bVar = new k7b();
            k7bVar.b(1200.0f);
            k7bVar.a(1.0f);
            j7bVar.m = k7bVar;
            this.d = j7bVar;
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
        py0 py0Var;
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
        sy0 sy0Var = this.f;
        sy0Var.setFitsSystemWindows(true);
        sy0Var.setSystemUiVisibility(1792);
        sy0Var.setOnApplyWindowInsetsListener(new ay0(this, (byte) 0));
        if (!this.i0 || ((py0Var = this.q0) != null && py0Var.getTotalHeight() > 0)) {
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() & (-3));
        } else {
            sy0Var.setSystemUiVisibility(sy0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            cm.l3(this, lq2.h(this.W) >= 0.7210000157356262d);
        }
        v18.e().b(this, v18.s4);
        v18.f(this.L).b(this, v18.N3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        j7b j7bVar = this.d;
        if (j7bVar != null) {
            j7bVar.d();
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
        znd zndVar = cod.h(view, windowInsets).a;
        u16 f = zndVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        u16 f2 = zndVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = cm.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = cm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = zndVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= cm.M(20.0f)) {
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

    @Override // a01
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            pj4.g(e, true);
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
                l47 d0 = l47.d0(this.L);
                long j = this.A0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    int max2 = d0.getUserConfig().K != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().K) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= d0.p1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.p1.get(i);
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
                        d0.p1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(max2 / d0.getMessagesController().X2) + tL_topPeer.rating;
                    Collections.sort(d0.p1, new al6((byte) 6));
                    if (d0.p1.size() > 20) {
                        nk4.v(1, d0.p1);
                    }
                    d0.getMessagesStorage().a.b(new c37(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(v18.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            cm.g3(this.y0, max);
            ky0 ky0Var = this.x;
            if (ky0Var != null) {
                ky0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (cm.N1(getContext())) {
            E(true);
            sy0 sy0Var = this.f;
            sy0Var.setAlpha(0.0f);
            sy0Var.addOnLayoutChangeListener(new fy0(this, (byte) 0));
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
            cm.g2(n());
        } else {
            cm.N3(n());
        }
    }

    public final boolean v() {
        if (!this.w0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = ep7.s1(this.L).X1(Long.valueOf(this.M));
        String m = X1 != null ? gz2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = m;
        eeVar.X = on6.M0(2131752892, null);
        alertDialog$Builder.j(on6.M0(2131752891, null), new tx0(this));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        eeVar.show();
        ((TextView) eeVar.d(-1)).setTextColor(j6c.u0(j6c.k7, this.J));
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
        TLRPC.User X1 = ep7.s1(this.L).X1(Long.valueOf(this.M));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = l47.d0(this.L).b.bots;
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
        y56 y56Var = this.S0;
        if (y56Var != null) {
            y56Var.v();
        }
        y56 J = y56.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = lr0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            y56 M = J.M();
            M.b(R.drawable.msg_arrow_back, on6.M0(2131753742, null), new aq1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                kr0 kr0Var = (kr0) obj;
                String str = kr0Var.c;
                vc vcVar = new vc(b2);
                f6c f6cVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(j6c.y8, j6c.z8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, j6c.y8);
                        }
                        c8Var.setOnClickListener(new lp1(M, vcVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(cm.M(i3));
                            M.r(c8Var, zdf.o(M.j0, -2));
                        } else {
                            M.r(c8Var, zdf.o(-1, -2));
                        }
                    } else {
                        intValue = j6c.u0(j6c.y8, f6cVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : j6c.u0(j6c.z8, f6cVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new lp1(M, vcVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(kr0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.j0 = cm.M(180.0f);
            J.b(R.drawable.menu_download_round, on6.M0(2131753081, null), new t20(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, on6.M0(2131752887, null), new sx0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, on6.M0(2131752872, null), new sx0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, on6.M0(2131752886, null), new ytc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, on6.M0(2131754383, null), new sx0(this, (byte) 11), this.P0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, on6.M0(2131752869, null), new sx0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, on6.M0(2131752885, null), new sx0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, on6.M0(2131752890, null), new sx0(this, (byte) 14), this.P0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.V != j6c.v0(null, j6c.X5, false)) {
            int i6 = cm.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = cm.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = j6c.p1(0.85f, i7);
            int p12 = j6c.p1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof c8) {
                    c8 c8Var2 = (c8) z;
                    c8Var2.d(i7, p1);
                    c8Var2.setSelectorColor(p12);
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

    public final void x(e eVar, tkd tkdVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        qy0 qy0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.A0 = tkdVar;
        int i = tkdVar.a;
        this.L = i;
        this.N = tkdVar.b;
        this.M = tkdVar.c;
        this.P = tkdVar.h;
        this.Q = tkdVar.i;
        String str = tkdVar.e;
        this.R = str;
        boolean z3 = tkdVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = ep7.s1(i).X1(Long.valueOf(this.M));
            charSequence = muc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(cm.M(20.0f));
            charSequence = m14.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        qy0 qy0Var2 = this.b0;
        qy0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : ep7.s1(this.L).Y1(this.M);
        f6c f6cVar = this.J;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            m7c.x(qy0Var2.getTitleTextView(), this.Q0, j6c.xi, f6cVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(v18.d4);
            qy0Var2.getTitleTextView().setDrawablePadding(cm.M(2.0f));
            qy0Var2.getTitleTextView().i(new or5(this, b2));
        }
        xr0 xr0Var = this.r0;
        if (xr0Var != null) {
            String r = z3 ? tkdVar.e : muc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            xr0Var.a0 = new y2c(r, 13.0f, cm.o());
            if (z4) {
                xr0Var.b0 = xr0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                xr0Var.c0 = xr0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                xr0Var.b0 = null;
                xr0Var.c0 = null;
            }
        } else {
            b = 2;
        }
        s6 w = qy0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = l47.d0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        qy0 qy0Var3 = qy0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = w;
                qy0Var = qy0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = w;
            qy0Var = qy0Var3;
            if (tL_attachMenuBot.bot_id == this.M) {
                break;
            }
            w = s6Var;
            qy0Var3 = qy0Var;
        }
        if (!this.J0 && !z3) {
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
                ep7.s1(this.L).f3(X1, 0, true, new vx0(this, true ? 1 : 0));
            }
            if (tkdVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        wr0 wr0Var = new wr0(getContext());
        this.f0 = wr0Var;
        t7 c = s6Var2.c(0, wr0Var);
        this.e0 = c;
        c.setOnClickListener(new xx0(this, (byte) 1));
        qy0Var.setActionBarMenuOnItemClick(new dy0(this, (byte) 0));
        JSONObject u = u(f6cVar, false);
        ly0 ly0Var = this.H;
        ly0Var.setBotUser(X1);
        if (!z3) {
            ly0Var.p(this.L, this.M);
            TLRPC.User user2 = tkdVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                l47.d0(this.L);
                if (!l47.B0(l47.i2 ? 1 : 0, this.M)) {
                    if (user2 == null) {
                        user2 = ep7.s1(this.L).X1(Long.valueOf(this.M));
                    }
                    if (user2 != null && user2.photo != null) {
                        kj4.H(this.L);
                        if (!kj4.L(user2.photo.photo_small, null, true, true).exists()) {
                            l47.d0(this.L).n1(qy5.l(this.L, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (tkdVar.q != null) {
            s();
            return;
        }
        int i3 = tkdVar.g;
        int i4 = v18.B1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = ep7.s1(this.L).j1(this.N);
                tL_messages_requestWebView.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = tkdVar.o;
                tL_messages_requestWebView.fullscreen = tkdVar.p;
                String str2 = tkdVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.P != 0) {
                    noa.B(this.L);
                    int i5 = this.P;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.Q != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = ep7.s1(this.L).j1(this.Q);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.Q != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = ep7.s1(this.L).j1(this.Q);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestWebView, new px0(this, b3));
                v18.f(this.L).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (tkdVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (tkdVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = tkdVar.o;
                tL_messages_requestSimpleWebView.fullscreen = tkdVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(tkdVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = tkdVar.f;
                }
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = tkdVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestSimpleWebView, new px0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = ep7.s1(this.L).o1(this.M);
                tL_messages_requestWebView2.peer = ep7.s1(this.L).j1(this.M);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = tkdVar.o;
                tL_messages_requestWebView2.fullscreen = tkdVar.p;
                tL_messages_requestWebView2.url = tkdVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestWebView2, new px0(this, b));
                v18.f(this.L).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = tkdVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = tkdVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof zw1) {
                    zw1 zw1Var = (zw1) eVar;
                    n1 = zw1Var.j() != null ? ep7.n1(zw1Var.j()) : ep7.l1(zw1Var.e);
                } else {
                    n1 = ep7.n1(tkdVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = tkdVar.o;
                tL_messages_requestAppWebView.fullscreen = tkdVar.p;
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestAppWebView.start_param = tkdVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestAppWebView, new px0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = ep7.s1(this.L).o1(tkdVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof zw1) {
                    zw1 zw1Var2 = (zw1) eVar;
                    j1 = zw1Var2.j() != null ? ep7.n1(zw1Var2.j()) : ep7.l1(zw1Var2.e);
                } else {
                    j1 = ep7.s1(this.L).j1(tkdVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = tkdVar.o;
                tL_messages_requestMainWebView.fullscreen = tkdVar.p;
                if (!TextUtils.isEmpty(tkdVar.l)) {
                    tL_messages_requestMainWebView.start_param = tkdVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(tL_messages_requestMainWebView, new px0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = tkdVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(tL_messages_requestChatJoinWebView, new tc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    ly0Var.q(this.L, tkdVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        j6c.a(0.35f, -0.1f, i);
        final ox0 ox0Var = new ox0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = ox0Var.a;
        f6c f6cVar = this.J;
        ox0Var.c(sparseIntArray, i3, f6cVar);
        this.Z = z;
        this.X = lq2.h(i) < 0.7210000157356262d;
        ox0Var.c(ox0Var.b, this.Z ? i : 0, f6cVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(i83.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = lq2.f(floatValue, i2, i);
                    ty0 ty0Var = ty0.this;
                    ty0Var.V = f;
                    ty0Var.h();
                    sy0 sy0Var = ty0Var.f;
                    sy0Var.invalidate();
                    qy0 qy0Var = ty0Var.b0;
                    qy0Var.setBackgroundColor(ty0Var.V);
                    ox0 ox0Var2 = ox0Var;
                    ox0Var2.b(qy0Var, floatValue);
                    ty0Var.a = ox0Var2.a(j6c.rj);
                    sy0Var.invalidate();
                }
            });
            duration.addListener(new jy0(this, i2, i, ox0Var));
            duration.start();
        } else {
            this.V = i;
            h();
            sy0 sy0Var = this.f;
            sy0Var.invalidate();
            int i4 = this.V;
            qy0 qy0Var = this.b0;
            qy0Var.setBackgroundColor(i4);
            ox0Var.b(qy0Var, 1.0f);
            this.a = ox0Var.a(j6c.rj);
            sy0Var.invalidate();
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
            cm.g2(n());
        } else {
            cm.N3(n());
        }
    }

    @Override // a01
    public final void b(boolean z) {
    }
}
