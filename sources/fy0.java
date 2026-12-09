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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fy0 extends Dialog implements zu7, mz0 {
    public static final HashSet b1 = new HashSet();
    public static final nua c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public ft0 D0;
    public final xx0 E;
    public boolean E0;
    public final dy0 F;
    public gz0 F0;
    public final iwb G;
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
    public uwb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public wz5 P0;
    public final Paint Q;
    public tq0 Q0;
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
    public final cy0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public zw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public t7 b0;
    public float c;
    public fr0 c0;
    public fya d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ey0 f;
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
    public final by0 n0;
    public final gr0 o0;
    public e41 p0;
    public sq0 q0;
    public int r;
    public final FrameLayout r0;
    public final hz0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final b78 u0;
    public final ex0 v0;
    public final dz0 w;
    public int w0;
    public final wx0 x;
    public n8d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        nua nuaVar = new nua(new zn0((byte) 8), new zn0((byte) 9));
        nuaVar.c = 100.0f;
        c1 = nuaVar;
        d1 = 0;
    }

    public fy0(Context context, iwb iwbVar) {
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
        this.v0 = new ex0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = iwbVar;
        int x0 = nwb.x0(null, nwb.xj, false);
        this.b = x0;
        this.a = x0;
        wx0 wx0Var = new wx0(b, context, this);
        this.x = wx0Var;
        wx0Var.setAllowFullSizeSwipe(true);
        wx0Var.setShouldWaitWebViewScroll(true);
        int i = nwb.d6;
        xx0 xx0Var = new xx0(this, context, iwbVar, nwb.w0(i, iwbVar), (byte) 0);
        this.E = xx0Var;
        xx0Var.setOnVerifiedAge(this.M0);
        xx0Var.setDelegate(new ay0(this, context, iwbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = nwb.w0(i, iwbVar);
        int w0 = nwb.w0(nwb.a7, iwbVar);
        this.T = w0;
        bm.r3(this, w0, false, null);
        ey0 ey0Var = new ey0(this, context);
        this.f = ey0Var;
        ey0Var.setDelegate(new gx0(this, b));
        FrameLayout.LayoutParams e = k1f.e(-1, -1, 49);
        this.y = e;
        ey0Var.addView(wx0Var, e);
        by0 by0Var = new by0(this, getContext(), iwbVar);
        this.n0 = by0Var;
        by0Var.setOnButtonClickListener(new hx0(this, b));
        by0Var.setOnResizeListener(new ex0(this, (byte) 3));
        ey0Var.addView(by0Var, k1f.e(-1, -2, 81));
        gr0 gr0Var = new gr0(getContext());
        this.o0 = gr0Var;
        gr0Var.setAlpha(0.0f);
        byte b3 = 8;
        gr0Var.setVisibility(8);
        boolean z = !xi7.s1(this.I).n4.Q1.f && bna.o() >= 2;
        this.g0 = z;
        gr0Var.setParentRenderNode(z ? wx0Var.getRenderNode() : null);
        ey0Var.addView(gr0Var, k1f.e(-1, -1, dv7.D1));
        gr0Var.setOnCloseClickListener(new ex0(this, (byte) 4));
        gr0Var.setOnCollapseClickListener(new ex0(this, (byte) 5));
        gr0Var.setOnMenuClickListener(new ex0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = k1f.e(-1, dv7.d3, 55);
        this.s0 = e2;
        ey0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        cy0 cy0Var = new cy0(context, iwbVar);
        this.Y = cy0Var;
        cy0Var.setBackgroundColor(0);
        cy0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        cy0Var.setActionBarMenuOnItemClick(new px0(this, b2));
        cy0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = k1f.e(-1, -2, 49);
        this.Z = e3;
        ey0Var.addView(cy0Var, e3);
        dy0 dy0Var = new dy0(context, iwbVar);
        this.F = dy0Var;
        ey0Var.addView(dy0Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        xx0Var.setWebViewProgressListener(new dx(this, b2));
        wx0Var.addView(xx0Var, k1f.c(-1.0f, -1));
        wx0Var.setScrollListener(new ex0(this, (byte) 7));
        wx0Var.setScrollEndListener(new ex0(this, b3));
        wx0Var.setDelegate(new fx0(this));
        wx0Var.setIsKeyboardVisible(new fx0(this));
        b78 b78Var = new b78(context);
        this.u0 = b78Var;
        ey0Var.addView(b78Var, k1f.c(-1.0f, -1));
        setContentView(ey0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        hz0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            ct0 ct0Var = new ct0(ey0Var, (byte) 6);
            ex0 ex0Var = new ex0(this, (byte) 2);
            O.J.add(ct0Var);
            O.K.add(ex0Var);
            this.w = new dz0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(i).b.bots;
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
        String a0 = kh6.a0(null, null, 2131752976, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = kh6.M0(2131752975, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(a0);
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ag(i, j, tL_attachMenuBot, runnable));
        js8.y(null, 2131752563, alertDialog$Builder, null);
    }

    public static JSONObject u(iwb iwbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = nwb.v(-16777216, nwb.w0(nwb.h5, iwbVar));
            hlc hlcVar = new hlc() { // from class: ix0
                @Override // hlc
                public final Object a(Object obj) {
                    int v2 = nwb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", hlcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.d6, iwbVar))));
            int i = nwb.a7;
            jSONObject.put("secondary_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(i, iwbVar))));
            jSONObject.put("text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.G6, iwbVar))));
            jSONObject.put("hint_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.H6, iwbVar))));
            jSONObject.put("link_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.J6, iwbVar))));
            jSONObject.put("button_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.Di, iwbVar))));
            jSONObject.put("button_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.Hi, iwbVar))));
            jSONObject.put("header_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.s8, iwbVar))));
            jSONObject.put("accent_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.q6, iwbVar))));
            jSONObject.put("section_header_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.L6, iwbVar))));
            jSONObject.put("subtitle_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.z6, iwbVar))));
            jSONObject.put("destructive_text_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.p7, iwbVar))));
            jSONObject.put("section_separator_color", hlcVar.a(Integer.valueOf(nwb.w0(nwb.d7, iwbVar))));
            jSONObject.put("bottom_bar_bg_color", hlcVar.a(Integer.valueOf(nwb.w0(i, iwbVar))));
            return jSONObject;
        } catch (Exception e) {
            mf4.g(e, true);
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
            duration.setInterpolator(t63.f);
            this.U0.addUpdateListener(new cx0(this, color, i, b));
            this.U0.addListener(new co(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        zw zwVar = this.Z0;
        if (zwVar != null) {
            zwVar.b(bm.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            wx0 wx0Var = this.x;
            if (wx0Var != null) {
                wx0Var.setFullSize(p());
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
        this.g0 = z3 && !xi7.s1(this.I).n4.Q1.f && bna.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gr0 gr0Var = this.o0;
        if (gr0Var != null) {
            bz bzVar = gr0Var.b0;
            bm.r(bzVar);
            gr0Var.N = z;
            if (!z2) {
                gr0Var.O.f(z, true);
            }
            gr0Var.invalidate();
            if (z) {
                bm.g3(bzVar, 2500L);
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
        if (!bm.R1() || bm.E || bm.Q1()) {
            f = 0.0f;
        } else {
            int i = bm.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -bm.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -bm.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + bm.m) - bm.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
        wx0 wx0Var = this.x;
        fya fyaVar = wx0Var.w;
        if (fyaVar != null) {
            fyaVar.d();
        }
        fya fyaVar2 = wx0Var.H;
        if (fyaVar2 != null) {
            fyaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        wx0 wx0Var2 = this.x;
        if (z) {
            wx0Var2.setTopActionBarOffsetY(-bm.M(24.0f));
        } else {
            wx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - bm.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(bm.U1(f3, f4, this.i0));
        this.x.setTranslationX(bm.U1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(bm.U1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new sx0(this, z, f3, f4, f6, f));
        this.W0.addListener(new tx0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(t63.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        by0 by0Var = this.n0;
        Paint paint = by0Var.a;
        by0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new cx0(this, i2, i, b2));
            duration.addListener(new ux0(this, i2, i, b));
            duration.start();
        } else {
            by0Var.d.a(i, true);
            this.T = i;
            i();
        }
        bm.r3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new dx0(this, (byte) 0));
        this.T0.setInterpolator(t63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = nwb.G6;
            iwb iwbVar = this.G;
            int w0 = nwb.w0(i, iwbVar);
            cy0 cy0Var = this.Y;
            cy0Var.setTitleColor(w0);
            cy0Var.L(nwb.w0(i, iwbVar), false);
            cy0Var.K(nwb.w0(nwb.u8, iwbVar), false);
            cy0Var.M(nwb.w0(nwb.G8, iwbVar), false);
            cy0Var.N(nwb.w0(nwb.E8, iwbVar), false, false);
            cy0Var.N(nwb.w0(nwb.F8, iwbVar), true, false);
            cy0Var.O(nwb.w0(nwb.I5, iwbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        e41 e41Var;
        boolean z;
        uq0 c = uq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        tq0 tq0Var = c.f;
        boolean z2 = true;
        if (tq0Var == null) {
            e41 e41Var2 = this.p0;
            if (e41Var2 != null) {
                e41Var2.b();
                this.p0 = null;
            }
        } else if ((!tq0Var.c() || tq0Var.l) && !tq0Var.k) {
            sq0 sq0Var = this.q0;
            if (sq0Var != null) {
                this.Q0 = tq0Var;
                if (sq0Var.g(tq0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != tq0Var && (e41Var = this.p0) != null) {
                e41Var.b();
                this.p0 = null;
            }
            e41 e41Var3 = this.p0;
            if (e41Var3 == null || !e41Var3.m) {
                this.Q0 = tq0Var;
                sq0 sq0Var2 = new sq0(getContext(), this.G);
                this.q0 = sq0Var2;
                e41 f = e41.f(this.r0, sq0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(tq0Var)) {
                this.p0 = null;
            }
            tq0Var.k = false;
            tq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            tq0 tq0Var2 = (tq0) entry.getKey();
            c8Var.setText(tq0Var2.c);
            if (tq0Var2.c()) {
                Pair b = tq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false) + " / " + bm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(bm.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(bm.j0(tq0Var2.g, false, false));
            }
            if (tq0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, bm.M(32.0f), 0);
            } else if (tq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new t(this, tq0Var2, (byte) 25));
        }
        fr0 fr0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((tq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (fr0Var.e != z) {
            fr0Var.e = z;
            fr0Var.invalidateSelf();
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
            if (((tq0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        sq0 sq0Var = this.q0;
        if (sq0Var == null) {
            return;
        }
        if (this.f0) {
            sq0Var.setArrow(bm.X1(this.h0, bm.M(24.0f), bm.M(26.0f)));
        } else if (this.c > 0.5f) {
            sq0Var.setArrow(bm.M(24.0f));
        } else {
            sq0Var.setArrow(-1);
        }
    }

    public final void I() {
        gr0 gr0Var = this.o0;
        Rect rect = this.n;
        gr0Var.setInsets(rect);
        boolean z = this.f0;
        xx0 xx0Var = this.E;
        ey0 ey0Var = this.f;
        by0 by0Var = this.n0;
        if (z) {
            int i = (by0Var == null || by0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (by0Var != null && by0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = bm.M(46.0f);
            xx0Var.N(rect2, false);
            xx0Var.M(M, false);
            ey0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            xx0Var.N(new Rect(0, 0, 0, 0), false);
            xx0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            hz0 hz0Var = this.s;
            ey0Var.setPadding(i2, 0, i3, Math.max(i4, (hz0Var != null ? hz0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = bm.M(24.0f);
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
        wx0 wx0Var = this.x;
        if (!z3) {
            wx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                wx0Var.setTopActionBarOffsetY(-bm.M(24.0f));
            } else {
                wx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + bm.m) - bm.M(24.0f));
            }
            wx0Var.setSwipeOffsetAnimationDisallowed(false);
            wx0Var.c();
            wx0Var.invalidate();
            wx0Var.requestLayout();
        }
        if (wx0Var != null) {
            wx0Var.setFullSize(p());
        }
        by0Var.requestLayout();
        ey0Var.requestLayout();
        gr0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !bm.R1() && vo2.h(nwb.x0(null, nwb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            ey0 ey0Var = this.f;
            int systemUiVisibility = ey0Var.getSystemUiVisibility();
            ey0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        vw0 webView;
        xx0 xx0Var = this.E;
        if (xx0Var == null || (webView = xx0Var.getWebView()) == null) {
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
            ey0 ey0Var = this.f;
            if (z) {
                attributes.flags |= i;
                by0 by0Var = this.n0;
                if ((by0Var == null || by0Var.getTotalHeight() <= 0) && !ey0Var.U) {
                    ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // mz0
    public final gz0 c() {
        gz0 gz0Var = new gz0();
        gz0Var.q = this.S;
        gz0Var.p = this.w0;
        gz0Var.n = this.W;
        gz0Var.o = this.X;
        gz0Var.r = this.R.getColor();
        gz0Var.a = this.x0;
        xx0 xx0Var = this.E;
        gz0Var.t = xx0Var != null && xx0Var.O;
        gz0Var.D = nwb.I.o();
        gz0Var.x = xx0Var != null ? xx0Var.getUrlLoaded() : null;
        gz0Var.e = xx0Var != null && xx0Var.u0;
        gz0Var.f = xx0Var != null ? xx0Var.getTrustedOrigin() : null;
        wx0 wx0Var = this.x;
        gz0Var.j = (wx0Var != null && wx0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        gz0Var.z = this.f0;
        gz0Var.A = this.g0;
        Boolean bool = this.B0;
        gz0Var.B = bool == null ? this.A0 : bool.booleanValue();
        gz0Var.k = wx0Var != null ? wx0Var.getOffsetY() : Float.MAX_VALUE;
        gz0Var.C = this.C0;
        gz0Var.u = this.y0;
        gz0Var.y = this.t0;
        gz0Var.v = this.d0;
        gz0Var.l = wx0Var == null || wx0Var.N;
        gz0Var.w = this.n0.e;
        gz0Var.s = this.T;
        ft0 ft0Var = this.D0;
        if (ft0Var != null) {
            ft0Var.b();
        }
        gz0Var.K = this.D0;
        vw0 webView = xx0Var != null ? xx0Var.getWebView() : null;
        if (webView != null) {
            xx0Var.J();
            gz0Var.b = webView;
            gz0Var.d = xx0Var.getBotProxy();
            gz0Var.g = webView.getWidth();
            gz0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        gz0Var.G = z;
        if (z) {
            gz0Var.H = this.Y0;
        }
        gz0Var.L = this.E0;
        this.F0 = gz0Var;
        return gz0Var;
    }

    @Override // mz0
    public final nz0 d() {
        return this.f;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.B1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != dv7.s4) {
            if (i == dv7.N3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(nwb.w0(nwb.d6, this.G), dv7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // mz0
    public final int e(int i) {
        return vo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = nwb.I.o();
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

    @Override // mz0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        ey0 ey0Var = this.f;
        if (ey0Var != null) {
            ey0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            zw zwVar = new zw(getContext());
            this.Z0 = zwVar;
            this.x.addView(zwVar, k1f.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new jx0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            bm.W3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // mz0
    public final boolean k(bz0 bz0Var) {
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
        bm.r(this.v0);
        dv7.f(this.I).n(this, dv7.B1);
        dv7.f(this.I).n(this, dv7.N3);
        dv7.e().n(this, dv7.s4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            fya fyaVar = this.d;
            if (fyaVar != null) {
                fyaVar.m.i = 0.0d;
                fyaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            by0 by0Var = this.n0;
            if (by0Var != null) {
                by0Var.animate().translationY(by0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(t63.h).start();
            }
            this.E.f();
            wx0 wx0Var = this.x;
            int height = wx0Var.getHeight() + (by0Var != null ? by0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            wx0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? bm.M(200.0f) : 0), true, new ex0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? bm.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        n8d n8dVar = this.x0;
        return n8dVar != null && n8dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            fya fyaVar = new fya(this, c1);
            gya gyaVar = new gya();
            gyaVar.b(1200.0f);
            gyaVar.a(1.0f);
            fyaVar.m = gyaVar;
            this.d = fyaVar;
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
        by0 by0Var;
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
        ey0 ey0Var = this.f;
        ey0Var.setFitsSystemWindows(true);
        ey0Var.setSystemUiVisibility(1792);
        ey0Var.setOnApplyWindowInsetsListener(new mx0(this, (byte) 0));
        if (!this.f0 || ((by0Var = this.n0) != null && by0Var.getTotalHeight() > 0)) {
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() & (-3));
        } else {
            ey0Var.setSystemUiVisibility(ey0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            bm.l3(this, vo2.h(this.T) >= 0.7210000157356262d);
        }
        dv7.e().b(this, dv7.s4);
        dv7.f(this.I).b(this, dv7.N3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        fya fyaVar = this.d;
        if (fyaVar != null) {
            fyaVar.d();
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
        pbd pbdVar = sbd.h(view, windowInsets).a;
        yv5 f = pbdVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        yv5 f2 = pbdVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = bm.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = bm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = pbdVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= bm.M(20.0f)) {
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

    @Override // mz0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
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
                dy6 d0 = dy6.d0(this.I);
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
                    Collections.sort(d0.m1, new we6((byte) 6));
                    if (d0.m1.size() > 20) {
                        bh4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new vw6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(dv7.X0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            bm.g3(this.v0, max);
            wx0 wx0Var = this.x;
            if (wx0Var != null) {
                wx0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (bm.N1(getContext())) {
            E(true);
            ey0 ey0Var = this.f;
            ey0Var.setAlpha(0.0f);
            ey0Var.addOnLayoutChangeListener(new rx0(this, (byte) 0));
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
            bm.g2(n());
        } else {
            bm.N3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = xi7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? sx2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        de deVar = alertDialog$Builder.a;
        deVar.S = m;
        deVar.U = kh6.M0(2131752891, null);
        alertDialog$Builder.j(kh6.M0(2131752890, null), new fx0(this));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        deVar.show();
        ((TextView) deVar.d(-1)).setTextColor(nwb.w0(nwb.q7, this.G));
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
        TLRPC.User X1 = xi7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = dy6.d0(this.I).b.bots;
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
        wz5 wz5Var = this.P0;
        if (wz5Var != null) {
            wz5Var.v();
        }
        wz5 J = wz5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = uq0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            wz5 M = J.M();
            M.b(R.drawable.msg_arrow_back, kh6.M0(2131753741, null), new zo1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                tq0 tq0Var = (tq0) obj;
                String str = tq0Var.c;
                vc vcVar = new vc(b2);
                iwb iwbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(nwb.E8, nwb.F8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, nwb.E8);
                        }
                        c8Var.setOnClickListener(new uo1(M, vcVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(bm.M(i3));
                            M.r(c8Var, k1f.o(M.j0, -2));
                        } else {
                            M.r(c8Var, k1f.o(-1, -2));
                        }
                    } else {
                        intValue = nwb.w0(nwb.E8, iwbVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : nwb.w0(nwb.F8, iwbVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new uo1(M, vcVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(tq0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.j0 = bm.M(180.0f);
            J.b(R.drawable.menu_download_round, kh6.M0(2131753080, null), new k20(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, kh6.M0(2131752886, null), new ex0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, kh6.M0(2131752871, null), new ex0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, kh6.M0(2131752885, null), new mjc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, kh6.M0(2131754383, null), new ex0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, kh6.M0(2131752868, null), new ex0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, kh6.M0(2131752884, null), new ex0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, kh6.M0(2131752889, null), new ex0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != nwb.x0(null, nwb.d6, false)) {
            int i6 = bm.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = bm.B(i6) >= 0.721f ? -16777216 : i;
            int r1 = nwb.r1(0.85f, i7);
            int r12 = nwb.r1(0.1f, i7);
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

    public final void x(e eVar, n8d n8dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        s6 s6Var;
        cy0 cy0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        s6 s6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = n8dVar;
        int i = n8dVar.a;
        this.I = i;
        this.K = n8dVar.b;
        this.J = n8dVar.c;
        this.M = n8dVar.h;
        this.N = n8dVar.i;
        String str = n8dVar.e;
        this.O = str;
        boolean z3 = n8dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = xi7.s1(i).X1(Long.valueOf(this.J));
            charSequence = bkc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(bm.M(20.0f));
            charSequence = dy3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        cy0 cy0Var2 = this.Y;
        cy0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : xi7.s1(this.I).Y1(this.J);
        iwb iwbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            lxb.x(cy0Var2.getTitleTextView(), this.N0, nwb.Di, iwbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(dv7.d4);
            cy0Var2.getTitleTextView().setDrawablePadding(bm.M(2.0f));
            cy0Var2.getTitleTextView().i(new xl5(this, b2));
        }
        gr0 gr0Var = this.o0;
        if (gr0Var != null) {
            String r = z3 ? n8dVar.e : bkc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            gr0Var.U = new dtb(r, 13.0f, bm.o());
            if (z4) {
                gr0Var.V = gr0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                gr0Var.W = gr0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                gr0Var.V = null;
                gr0Var.W = null;
            }
        } else {
            b = 2;
        }
        s6 x = cy0Var2.x();
        x.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = dy6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        cy0 cy0Var3 = cy0Var2;
        while (true) {
            if (i2 >= size) {
                s6Var = x;
                cy0Var = cy0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            s6Var = x;
            cy0Var = cy0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            x = s6Var;
            cy0Var3 = cy0Var;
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
                xi7.s1(this.I).f3(X1, 0, true, new hx0(this, true ? 1 : 0));
            }
            if (n8dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            s6Var2 = s6Var;
            s6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            s6Var2 = s6Var;
        }
        fr0 fr0Var = new fr0(getContext());
        this.c0 = fr0Var;
        t7 d = s6Var2.d(0, fr0Var);
        this.b0 = d;
        d.setOnClickListener(new jx0(this, (byte) 1));
        cy0Var.setActionBarMenuOnItemClick(new px0(this, (byte) 0));
        JSONObject u = u(iwbVar, false);
        xx0 xx0Var = this.E;
        xx0Var.setBotUser(X1);
        if (!z3) {
            xx0Var.p(this.I, this.J);
            TLRPC.User user2 = n8dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                dy6.d0(this.I);
                if (!dy6.B0(dy6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = xi7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        hf4.H(this.I);
                        if (!hf4.L(user2.photo.photo_small, null, true, true).exists()) {
                            dy6.d0(this.I).n1(ws5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (n8dVar.q != null) {
            s();
            return;
        }
        int i3 = n8dVar.g;
        int i4 = dv7.B1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = xi7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = n8dVar.o;
                tL_messages_requestWebView.fullscreen = n8dVar.p;
                String str2 = n8dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    qfa.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = xi7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = xi7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new bx0(this, b3));
                dv7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (n8dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (n8dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = n8dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = n8dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(n8dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = n8dVar.f;
                }
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = n8dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new bx0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = xi7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = xi7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = n8dVar.o;
                tL_messages_requestWebView2.fullscreen = n8dVar.p;
                tL_messages_requestWebView2.url = n8dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new bx0(this, b));
                dv7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = n8dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = n8dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof kw1) {
                    kw1 kw1Var = (kw1) eVar;
                    n1 = kw1Var.i() != null ? xi7.n1(kw1Var.i()) : xi7.l1(kw1Var.e);
                } else {
                    n1 = xi7.n1(n8dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = n8dVar.o;
                tL_messages_requestAppWebView.fullscreen = n8dVar.p;
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestAppWebView.start_param = n8dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new bx0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = xi7.s1(this.I).o1(n8dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof kw1) {
                    kw1 kw1Var2 = (kw1) eVar;
                    j1 = kw1Var2.i() != null ? xi7.n1(kw1Var2.i()) : xi7.l1(kw1Var2.e);
                } else {
                    j1 = xi7.s1(this.I).j1(n8dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = n8dVar.o;
                tL_messages_requestMainWebView.fullscreen = n8dVar.p;
                if (!TextUtils.isEmpty(n8dVar.l)) {
                    tL_messages_requestMainWebView.start_param = n8dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new bx0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = n8dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new tc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    xx0Var.q(this.I, n8dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        nwb.a(0.35f, -0.1f, i);
        final ax0 ax0Var = new ax0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = ax0Var.a;
        iwb iwbVar = this.G;
        ax0Var.c(sparseIntArray, i3, iwbVar);
        this.W = z;
        this.U = vo2.h(i) < 0.7210000157356262d;
        ax0Var.c(ax0Var.b, this.W ? i : 0, iwbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = vo2.f(floatValue, i2, i);
                    fy0 fy0Var = fy0.this;
                    fy0Var.S = f;
                    fy0Var.i();
                    ey0 ey0Var = fy0Var.f;
                    ey0Var.invalidate();
                    cy0 cy0Var = fy0Var.Y;
                    cy0Var.setBackgroundColor(fy0Var.S);
                    ax0 ax0Var2 = ax0Var;
                    ax0Var2.b(cy0Var, floatValue);
                    fy0Var.a = ax0Var2.a(nwb.xj);
                    ey0Var.invalidate();
                }
            });
            duration.addListener(new vx0(this, i2, i, ax0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            ey0 ey0Var = this.f;
            ey0Var.invalidate();
            int i4 = this.S;
            cy0 cy0Var = this.Y;
            cy0Var.setBackgroundColor(i4);
            ax0Var.b(cy0Var, 1.0f);
            this.a = ax0Var.a(nwb.xj);
            ey0Var.invalidate();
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
            bm.g2(n());
        } else {
            bm.N3(n());
        }
    }

    @Override // mz0
    public final void b(boolean z) {
    }
}
