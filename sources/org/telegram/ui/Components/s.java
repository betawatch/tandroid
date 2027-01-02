package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s extends us5 {
    public static final OvershootInterpolator T2 = new OvershootInterpolator(1.1f);
    public long A0;
    public float A1;
    public final int[] A2;
    public float B0;
    public float B1;
    public float B2;
    public float C0;
    public float C1;
    public final ya3 C2;
    public float D0;
    public float D1;
    public float D2;
    public float E0;
    public final RectF E1;
    public ValueAnimator E2;
    public int F0;
    public final RectF F1;
    public GradientDrawable F2;
    public int G0;
    public final Matrix G1;
    public is5 G2;
    public final do9 H;
    public boolean H0;
    public final Paint H1;
    public boolean H2;
    public final ks5 I;
    public boolean I0;
    public boolean I1;
    public float I2;
    public final js5 J;
    public float J0;
    public boolean J1;
    public float J2;
    public final ls5 K;
    public int K0;
    public int K1;
    public float K2;
    public final rve L;
    public long L0;
    private final Path L1;
    public float L2;
    public final bl4 M;
    public boolean M0;
    public float M1;
    public int M2;
    public final bl4 N;
    public boolean N0;
    public float N1;
    public final Paint N2;
    public final ImageView O;
    public final cs5 O0;
    public float O1;
    public ValueAnimator O2;
    public final int[] P;
    public boolean P0;
    public boolean P1;
    public final View P2;
    public final Matrix Q;
    public boolean Q0;
    public long Q1;
    public zm0 Q2;
    public final float[] R;
    public boolean R0;
    public long R1;
    public ValueAnimator R2;
    public final Paint S;
    public boolean S0;
    public final nnf S1;
    public int S2;
    public final int[] T;
    public boolean T0;
    public float T1;
    public final knf U;
    public boolean U0;
    public int U1;
    public final knf V;
    public boolean V0;
    public final float[] V1;
    public bp9 W;
    public final Rect W0;
    public final float[] W1;
    public int X0;
    public boolean X1;
    public final d51 Y0;
    public boolean Y1;
    public final gnf Z0;
    public volatile float[] Z1;
    public zo9 a0;
    public boolean a1;
    private final Path a2;
    public ap9 b0;
    public boolean b1;
    public long b2;
    public uo9 c0;
    public byte c1;
    public final gs5 c2;
    public jre d0;
    public float d1;
    public final tnf d2;
    public bmf e0;
    public float e1;
    public float e2;
    public final qs5 f;
    public ns5 f0;
    public float f1;
    public ValueAnimator f2;
    public boolean g0;
    public float g1;
    public final int[] g2;
    public final ave h;
    public boolean h0;
    public float h1;
    public final jnf h2;
    public AnimatorSet i0;
    public float i1;
    public final RectF i2;
    public ValueAnimator j0;
    public float j1;
    public final RectF j2;
    public ValueAnimator k0;
    public boolean k1;
    public boolean k2;
    public boolean l0;
    public boolean l1;
    public boolean l2;
    public boolean m0;
    public float m1;
    public boolean m2;
    public final int n;
    public boolean n0;
    public float n1;
    public boolean n2;
    public boolean o0;
    public float o1;
    public float o2;
    public boolean p0;
    public float p1;
    public Bitmap p2;
    public int q0;
    public long q1;
    public long q2;
    public final int r;
    public int r0;
    public VelocityTracker r1;
    public float r2;
    public final boolean s;
    public boolean s0;
    public boolean s1;
    public os5 s2;
    public boolean t0;
    public final gs5 t1;
    public float t2;
    public boolean u0;
    public long u1;
    public int u2;
    public boolean v0;
    public float v1;
    public ValueAnimator v2;
    public boolean w;
    public boolean w0;
    public Bitmap w1;
    public ValueAnimator w2;
    public final View x;
    public long x0;
    public long x1;
    public boolean x2;
    public final ms5 y;
    public int y0;
    public float y1;
    public boolean y2;
    public Bitmap z0;
    public float z1;
    public float z2;

    public s(Context context, qs5 qs5Var, ave aveVar, boolean z) {
        super(context);
        int i = yhf.w0;
        this.n = i;
        this.P = new int[2];
        this.Q = new Matrix();
        byte b = 9;
        this.R = new float[9];
        this.S = new Paint(3);
        this.T = new int[2];
        this.F0 = -1;
        this.G0 = -1;
        this.J0 = Float.NaN;
        final byte b2 = 1;
        this.O0 = new cs5(this, b2);
        this.W0 = new Rect();
        this.f1 = 0.71f;
        this.g1 = 0.29f;
        this.t1 = new gs5(this, b2);
        this.E1 = new RectF();
        this.F1 = new RectF();
        this.G1 = new Matrix();
        this.H1 = new Paint(3);
        this.L1 = new Path();
        this.V1 = new float[512];
        this.W1 = new float[512];
        this.a2 = new Path();
        final byte b3 = 0;
        this.c2 = new gs5(this, b3);
        this.e2 = 1.0f;
        this.g2 = new int[2];
        this.i2 = new RectF();
        this.j2 = new RectF();
        this.o2 = Float.NaN;
        this.r2 = Float.NaN;
        this.x2 = true;
        this.z2 = 1.0f;
        this.A2 = new int[2];
        this.B2 = 1.0f;
        this.C2 = new ya3((Object) this, (byte) 17);
        this.I2 = rd7.g1().getFloat("vm_flash_level", 1.0f);
        this.M2 = -1;
        this.N2 = new Paint(1);
        this.S2 = -1;
        this.f = qs5Var;
        this.h = aveVar;
        this.r = qs5Var.getClassGuid();
        boolean B = qs5Var.B();
        this.s = B;
        this.w = B || !rd7.w1(i).r4.N0.f;
        this.x = qs5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.P2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, f2i.e(-1, -1, jq7.D1));
        ms5 ms5Var = new ms5(this, context);
        this.y = ms5Var;
        do9 do9Var = new do9(context);
        this.H = do9Var;
        ks5 ks5Var = new ks5(b3, context, this);
        this.I = ks5Var;
        js5 js5Var = new js5(b3, context, this);
        js5Var.setOpaque(false);
        js5Var.setClickable(true);
        js5Var.setCameraDistance(pm.M(8000.0f));
        this.J = js5Var;
        ks5Var.addView(js5Var, f2i.e(-1, -1, jq7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ls5 ls5Var = new ls5(this, context, paint, b3);
        this.K = ls5Var;
        ls5Var.setOutlineProvider(new tm0(this, (byte) 6));
        ls5Var.setClipToOutline(true);
        ks5Var.addView(ls5Var, f2i.e(-1, -1, jq7.D1));
        tnf tnfVar = new tnf(context);
        this.d2 = tnfVar;
        tnfVar.setListener(new ds5(this));
        ks5Var.addView(tnfVar, f2i.e(-1, -1, jq7.D1));
        do9Var.addView(ks5Var, f2i.d(-1, -1.0f, jq7.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        do9Var.setArcInset(pm.M(32.0f));
        do9Var.setDayTheme(aveVar == null || !aveVar.a());
        ms5Var.addView(do9Var, f2i.e(-1, -1, jq7.D1));
        int i2 = pm.v;
        addView(ms5Var, new FrameLayout.LayoutParams(i2, i2, 49));
        jnf jnfVar = new jnf(context);
        this.h2 = jnfVar;
        jnfVar.a = new ju3(this, qs5Var, (byte) 12);
        addView(jnfVar, f2i.e(-1, -1, jq7.D1));
        rve rveVar = new rve(b, context, this);
        this.L = rveVar;
        rveVar.setOrientation(0);
        rveVar.setClipChildren(false);
        rveVar.setClipToPadding(false);
        addView(rveVar, f2i.e(-2, 50, 51));
        bl4 bl4Var = new bl4(context);
        this.M = bl4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        bl4Var.setScaleType(scaleType);
        bl4Var.setContentDescription(md6.M0(2131754747, null));
        bl4Var.setOnClickListener(new View.OnClickListener(this) { // from class: as5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ap9 ap9Var;
                int i3;
                ap9 ap9Var2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.W != null && (ap9Var = sVar.b0) != null && ap9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                js5 js5Var2 = sVar.J;
                                int width = js5Var2.getWidth();
                                int height = js5Var2.getHeight();
                                if (width > 0 && height > 0 && js5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = js5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ks5 ks5Var2 = sVar.I;
                                                if (ks5Var2 != null) {
                                                    ks5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            gnf gnfVar = sVar.Z0;
                            if (gnfVar != null) {
                                gnfVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (ap9Var2 = sVar.b0) != null && sVar.c0 != null && ap9Var2.a() && !sVar.t0) {
                            vo9 vo9Var = sVar.c0.a;
                            vo9 vo9Var2 = vo9.a;
                            if (vo9Var == vo9Var2) {
                                vo9Var2 = vo9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                knf knfVar = sVar.U;
                                knfVar.o = knfVar.n;
                                knfVar.p += 180.0f;
                                knfVar.q = SystemClock.uptimeMillis();
                                knfVar.invalidateSelf();
                                break;
                            } else {
                                rn9 rn9Var = sVar.W.l.v;
                                if (rn9Var != null) {
                                    rn9Var.O0 = true;
                                    rn9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                bp9 bp9Var = sVar.W;
                                bp9Var.getClass();
                                bp9.E();
                                if (!bp9Var.r()) {
                                    if (bp9Var.u != vo9Var2) {
                                        bp9Var.o.b("camera facing requested: " + bp9Var.u + " -> " + vo9Var2 + ", state=" + s98.A(bp9Var.l0));
                                        bp9Var.u = vo9Var2;
                                        int i7 = bp9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = bp9Var.z;
                                            bp9Var.h();
                                            bp9Var.A = z4 && bp9Var.l0 == 3;
                                            cn9 cn9Var = bp9Var.l;
                                            cn9Var.E = vo9Var2;
                                            Handler handler = cn9Var.n;
                                            if (cn9Var.V && handler != null) {
                                                handler.post(new hf9(cn9Var, vo9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            bp9Var.D = z2;
                                        }
                                        bp9Var.u();
                                        bp9Var.v();
                                    }
                                    knf knfVar2 = sVar.U;
                                    knfVar2.o = knfVar2.n;
                                    knfVar2.p += 180.0f;
                                    knfVar2.q = SystemClock.uptimeMillis();
                                    knfVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        bl4 bl4Var2 = new bl4(context);
        this.N = bl4Var2;
        bl4Var2.setScaleType(scaleType);
        final byte b4 = 2;
        bl4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: as5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ap9 ap9Var;
                int i3;
                ap9 ap9Var2;
                byte b42 = b4;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.W != null && (ap9Var = sVar.b0) != null && ap9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                js5 js5Var2 = sVar.J;
                                int width = js5Var2.getWidth();
                                int height = js5Var2.getHeight();
                                if (width > 0 && height > 0 && js5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = js5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ks5 ks5Var2 = sVar.I;
                                                if (ks5Var2 != null) {
                                                    ks5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            gnf gnfVar = sVar.Z0;
                            if (gnfVar != null) {
                                gnfVar.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (ap9Var2 = sVar.b0) != null && sVar.c0 != null && ap9Var2.a() && !sVar.t0) {
                            vo9 vo9Var = sVar.c0.a;
                            vo9 vo9Var2 = vo9.a;
                            if (vo9Var == vo9Var2) {
                                vo9Var2 = vo9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                knf knfVar = sVar.U;
                                knfVar.o = knfVar.n;
                                knfVar.p += 180.0f;
                                knfVar.q = SystemClock.uptimeMillis();
                                knfVar.invalidateSelf();
                                break;
                            } else {
                                rn9 rn9Var = sVar.W.l.v;
                                if (rn9Var != null) {
                                    rn9Var.O0 = true;
                                    rn9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                bp9 bp9Var = sVar.W;
                                bp9Var.getClass();
                                bp9.E();
                                if (!bp9Var.r()) {
                                    if (bp9Var.u != vo9Var2) {
                                        bp9Var.o.b("camera facing requested: " + bp9Var.u + " -> " + vo9Var2 + ", state=" + s98.A(bp9Var.l0));
                                        bp9Var.u = vo9Var2;
                                        int i7 = bp9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = bp9Var.z;
                                            bp9Var.h();
                                            bp9Var.A = z4 && bp9Var.l0 == 3;
                                            cn9 cn9Var = bp9Var.l;
                                            cn9Var.E = vo9Var2;
                                            Handler handler = cn9Var.n;
                                            if (cn9Var.V && handler != null) {
                                                handler.post(new hf9(cn9Var, vo9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            bp9Var.D = z2;
                                        }
                                        bp9Var.u();
                                        bp9Var.v();
                                    }
                                    knf knfVar2 = sVar.U;
                                    knfVar2.o = knfVar2.n;
                                    knfVar2.p += 180.0f;
                                    knfVar2.q = SystemClock.uptimeMillis();
                                    knfVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        bl4Var2.setOnLongClickListener(new lu(this, (byte) 5));
        bl4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: bs5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:193:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x025e  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02b8  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                float f;
                boolean z2;
                float f2;
                m64 m64Var;
                VelocityTracker velocityTracker;
                byte b5 = b2;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        tnf tnfVar2 = sVar.d2;
                        if (sVar.W == null || sVar.b0 == null) {
                            return false;
                        }
                        if (sVar.a1 && sVar.d1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.l1) {
                                            VelocityTracker velocityTracker2 = sVar.r1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.k1 && Math.hypot((x - sVar.m1) * width, (y - sVar.n1) * height) > pm.M(8.0f)) {
                                                sVar.k1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.k1) {
                                                float f3 = x + sVar.o1;
                                                float f4 = y + sVar.p1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.f1 = J;
                                                sVar.g1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.l1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.l1) {
                                    sVar.l1 = false;
                                    VelocityTracker velocityTracker3 = sVar.r1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.r1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.k1) {
                                        VelocityTracker velocityTracker4 = sVar.r1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.r1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.f1;
                                        float f6 = (0.12f * yVelocity) + sVar.g1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.i1 = yVelocity;
                                        sVar.k1 = false;
                                        if (b6 != sVar.c1) {
                                            sVar.c1 = b6;
                                            gnf gnfVar = sVar.Z0;
                                            if (gnfVar != null) {
                                                gnfVar.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.r1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.r1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.r1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.f1, y - sVar.g1)) <= 0.22500001f) {
                                    sVar.l1 = true;
                                    sVar.k1 = false;
                                    sVar.m1 = x;
                                    sVar.n1 = y;
                                    sVar.o1 = sVar.f1 - x;
                                    sVar.p1 = sVar.g1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.r1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.r1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.H0 || sVar.a1 || !sVar.b0.a() || !tnfVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.j0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.H0 = false;
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = -1;
                                    int i3 = sVar.b0.a;
                                    if (i3 == 5) {
                                        ImageView imageView = sVar.O;
                                        bp9 bp9Var = sVar.W;
                                        if (bp9Var != null && i3 == 5) {
                                            boolean z5 = sVar.n0;
                                            sVar.n0 = !z5;
                                            bp9.E();
                                            if (bp9Var.l0 == 5 && (m64Var = bp9Var.e0) != null) {
                                                m64Var.R(!z5 ? 0.0f : f);
                                            }
                                            bmf bmfVar = sVar.e0;
                                            if (bmfVar != null) {
                                                bmfVar.u = sVar.n0;
                                            }
                                            imageView.animate().cancel();
                                            qm8.t(imageView.animate(), sVar.n0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.b0.a()) {
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.D0 = hypot2;
                                    sVar.H0 = hypot2 > 0.0f;
                                    sVar.E0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.H0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.F0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.G0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.D0;
                                        uo9 uo9Var = sVar.c0;
                                        float f7 = uo9Var == null ? f : uo9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.E0 = r4;
                                        sVar.W.G(r4);
                                        if (!sVar.a1) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.E0) + f2;
                                            tnfVar2.removeCallbacks(tnfVar2.N);
                                            tnfVar2.n = max2;
                                            if (!tnfVar2.w) {
                                                tnfVar2.setShown(true);
                                            }
                                            tnfVar2.x = true;
                                            tnfVar2.removeCallbacks(tnfVar2.M);
                                            tnfVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.H0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.F0 || pointerId == sVar.G0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.H0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.l1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.K2 = motionEvent.getRawY();
                            sVar.L2 = sVar.I2;
                            return false;
                        }
                        if (!sVar.H2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i4 = Utilities.i(((sVar.K2 - motionEvent.getRawY()) / pm.M(138.0f)) + sVar.L2, 1.0f, 0.1f);
                            sVar.I2 = i4;
                            int round = Math.round(10.0f * i4);
                            if (round != sVar.M2) {
                                sVar.M2 = round;
                                try {
                                    sVar.N.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.J0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i4);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            is5 is5Var = sVar.G2;
                            if (is5Var != null) {
                                is5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.H2 = false;
                            rd7.g1().edit().putFloat("vm_flash_level", sVar.I2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        rveVar.addView(bl4Var2, f2i.o(50, 50));
        rveVar.addView(bl4Var, f2i.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        bai.b(bl4Var2, 0.08f, 1.4f);
        bai.b(bl4Var, 0.08f, 1.4f);
        gnf gnfVar = new gnf();
        this.Z0 = gnfVar;
        gnfVar.s = pm.M(22.0f);
        if (aveVar != null && aveVar.a()) {
            gnfVar.i = -3092272;
            gnfVar.j = -13853712;
            gnfVar.invalidateSelf();
        }
        d51 d51Var = new d51(context, (byte) 3);
        this.Y0 = d51Var;
        d51Var.setScaleType(scaleType);
        d51Var.setImageDrawable(gnfVar);
        d51Var.setContentDescription("Dual camera");
        L(false, false);
        d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: as5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ap9 ap9Var;
                int i3;
                ap9 ap9Var2;
                byte b42 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.W != null && (ap9Var = sVar.b0) != null && ap9Var.a()) {
                            boolean z3 = sVar.a1;
                            sVar.a1 = !z3;
                            if (z3 && !sVar.b1 && sVar.d1 > 0.95f && sVar.j1 < 0.001f) {
                                js5 js5Var2 = sVar.J;
                                int width = js5Var2.getWidth();
                                int height = js5Var2.getHeight();
                                if (width > 0 && height > 0 && js5Var2.isAvailable()) {
                                    try {
                                        int i4 = width / 2;
                                        int i5 = height / 2;
                                        Bitmap bitmap = js5Var2.getBitmap(i4, i5);
                                        if (bitmap != null) {
                                            float f = i4;
                                            int max = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f));
                                            float f2 = i5;
                                            int max2 = Math.max(0, Math.round((sVar.g1 - 0.22320001f) * f2));
                                            int min = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f));
                                            int min2 = Math.min(i5, Math.round((sVar.g1 + 0.22320001f) * f2));
                                            int i6 = min - max;
                                            if (i6 < 4 || (i3 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.w1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.w1 = Bitmap.createBitmap(bitmap, max, max2, i6, i3);
                                                bitmap.recycle();
                                                sVar.E1.set(0.0f, 0.0f, sVar.w1.getWidth(), sVar.w1.getHeight());
                                                sVar.y1 = ((max + min) / 2.0f) / f;
                                                sVar.z1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.A1 = (i6 / 2.0f) / f;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                sVar.D1 = sVar.O1;
                                                Paint paint2 = sVar.H1;
                                                Bitmap bitmap3 = sVar.w1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.x1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.e1 = 0.0f;
                                                sVar.d1 = 0.0f;
                                                sVar.I();
                                                ks5 ks5Var2 = sVar.I;
                                                if (ks5Var2 != null) {
                                                    ks5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.w1 = null;
                                    }
                                }
                            }
                            if (!sVar.a1 && sVar.b1) {
                                sVar.U();
                            }
                            sVar.W();
                            gnf gnfVar2 = sVar.Z0;
                            if (gnfVar2 != null) {
                                gnfVar2.a(sVar.a1);
                            }
                            try {
                                sVar.Y0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.W != null && (ap9Var2 = sVar.b0) != null && sVar.c0 != null && ap9Var2.a() && !sVar.t0) {
                            vo9 vo9Var = sVar.c0.a;
                            vo9 vo9Var2 = vo9.a;
                            if (vo9Var == vo9Var2) {
                                vo9Var2 = vo9.b;
                            }
                            if (sVar.a1 && sVar.d1 > 0.95f) {
                                sVar.U();
                                knf knfVar = sVar.U;
                                knfVar.o = knfVar.n;
                                knfVar.p += 180.0f;
                                knfVar.q = SystemClock.uptimeMillis();
                                knfVar.invalidateSelf();
                                break;
                            } else {
                                rn9 rn9Var = sVar.W.l.v;
                                if (rn9Var != null) {
                                    rn9Var.O0 = true;
                                    rn9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                bp9 bp9Var = sVar.W;
                                bp9Var.getClass();
                                bp9.E();
                                if (!bp9Var.r()) {
                                    if (bp9Var.u != vo9Var2) {
                                        bp9Var.o.b("camera facing requested: " + bp9Var.u + " -> " + vo9Var2 + ", state=" + s98.A(bp9Var.l0));
                                        bp9Var.u = vo9Var2;
                                        int i7 = bp9Var.l0;
                                        if (i7 == 3 || i7 == 2) {
                                            boolean z4 = bp9Var.z;
                                            bp9Var.h();
                                            bp9Var.A = z4 && bp9Var.l0 == 3;
                                            cn9 cn9Var = bp9Var.l;
                                            cn9Var.E = vo9Var2;
                                            Handler handler = cn9Var.n;
                                            if (cn9Var.V && handler != null) {
                                                handler.post(new hf9(cn9Var, vo9Var2, (byte) 13));
                                                z2 = true;
                                            }
                                            bp9Var.D = z2;
                                        }
                                        bp9Var.u();
                                        bp9Var.v();
                                    }
                                    knf knfVar2 = sVar.U;
                                    knfVar2.o = knfVar2.n;
                                    knfVar2.p += 180.0f;
                                    knfVar2.q = SystemClock.uptimeMillis();
                                    knfVar2.invalidateSelf();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        sVar.Y();
                        break;
                }
            }
        });
        rveVar.addView(d51Var, f2i.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        bai.b(d51Var, 0.08f, 1.4f);
        nnf nnfVar = new nnf(context);
        this.S1 = nnfVar;
        if (aveVar != null && aveVar.a()) {
            nnfVar.w = -3092272;
            nnfVar.x = -855310;
        }
        int i3 = rd7.g1().getInt("vm_last_shape", 0);
        this.U1 = i3;
        nnfVar.setSelected(i3);
        nnfVar.setListener(new o53((Object) this, (byte) 21));
        addView(nnfVar, f2i.e(jq7.v2, 50, 51));
        knf knfVar = new knf(1);
        this.U = knfVar;
        knfVar.t = true;
        bl4Var.setImageDrawable(knfVar);
        knf knfVar2 = new knf(0);
        this.V = knfVar2;
        knfVar2.a(true, false);
        bl4Var2.setImageDrawable(knfVar2);
        c0();
        if (z && aveVar != null && !aveVar.a()) {
            bl4Var.setInvert(0.75f);
            bl4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, f2i.e(48, 48, 17));
        js5Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: bs5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:193:0x01e9  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x025e  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02b8  */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                float f;
                boolean z2;
                float f2;
                m64 m64Var;
                VelocityTracker velocityTracker;
                byte b5 = b3;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        tnf tnfVar2 = sVar.d2;
                        if (sVar.W == null || sVar.b0 == null) {
                            return false;
                        }
                        if (sVar.a1 && sVar.d1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.l1) {
                                            VelocityTracker velocityTracker2 = sVar.r1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.k1 && Math.hypot((x - sVar.m1) * width, (y - sVar.n1) * height) > pm.M(8.0f)) {
                                                sVar.k1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.k1) {
                                                float f3 = x + sVar.o1;
                                                float f4 = y + sVar.p1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.f1 = J;
                                                sVar.g1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.l1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.l1) {
                                    sVar.l1 = false;
                                    VelocityTracker velocityTracker3 = sVar.r1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.r1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.k1) {
                                        VelocityTracker velocityTracker4 = sVar.r1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.r1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.f1;
                                        float f6 = (0.12f * yVelocity) + sVar.g1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.i1 = yVelocity;
                                        sVar.k1 = false;
                                        if (b6 != sVar.c1) {
                                            sVar.c1 = b6;
                                            gnf gnfVar2 = sVar.Z0;
                                            if (gnfVar2 != null) {
                                                gnfVar2.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.r1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.r1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.r1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.f1, y - sVar.g1)) <= 0.22500001f) {
                                    sVar.l1 = true;
                                    sVar.k1 = false;
                                    sVar.m1 = x;
                                    sVar.n1 = y;
                                    sVar.o1 = sVar.f1 - x;
                                    sVar.p1 = sVar.g1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.r1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.r1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.H0 || sVar.a1 || !sVar.b0.a() || !tnfVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.j0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.H0 = false;
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = -1;
                                    int i32 = sVar.b0.a;
                                    if (i32 == 5) {
                                        ImageView imageView2 = sVar.O;
                                        bp9 bp9Var = sVar.W;
                                        if (bp9Var != null && i32 == 5) {
                                            boolean z5 = sVar.n0;
                                            sVar.n0 = !z5;
                                            bp9.E();
                                            if (bp9Var.l0 == 5 && (m64Var = bp9Var.e0) != null) {
                                                m64Var.R(!z5 ? 0.0f : f);
                                            }
                                            bmf bmfVar = sVar.e0;
                                            if (bmfVar != null) {
                                                bmfVar.u = sVar.n0;
                                            }
                                            imageView2.animate().cancel();
                                            qm8.t(imageView2.animate(), sVar.n0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.b0.a()) {
                                    sVar.F0 = motionEvent.getPointerId(0);
                                    sVar.G0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.D0 = hypot2;
                                    sVar.H0 = hypot2 > 0.0f;
                                    sVar.E0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.H0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.F0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.G0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.D0;
                                        uo9 uo9Var = sVar.c0;
                                        float f7 = uo9Var == null ? f : uo9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.E0 = r4;
                                        sVar.W.G(r4);
                                        if (!sVar.a1) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.E0) + f2;
                                            tnfVar2.removeCallbacks(tnfVar2.N);
                                            tnfVar2.n = max2;
                                            if (!tnfVar2.w) {
                                                tnfVar2.setShown(true);
                                            }
                                            tnfVar2.x = true;
                                            tnfVar2.removeCallbacks(tnfVar2.M);
                                            tnfVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.H0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.F0 || pointerId == sVar.G0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.H0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.l1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.K2 = motionEvent.getRawY();
                            sVar.L2 = sVar.I2;
                            return false;
                        }
                        if (!sVar.H2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i4 = Utilities.i(((sVar.K2 - motionEvent.getRawY()) / pm.M(138.0f)) + sVar.L2, 1.0f, 0.1f);
                            sVar.I2 = i4;
                            int round = Math.round(10.0f * i4);
                            if (round != sVar.M2) {
                                sVar.M2 = round;
                                try {
                                    sVar.N.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.J0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i4);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            is5 is5Var = sVar.G2;
                            if (is5Var != null) {
                                is5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.H2 = false;
                            rd7.g1().edit().putFloat("vm_flash_level", sVar.I2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        super.setVisibility(4);
    }

    public static float J(float f, float f2, float f3) {
        float f4 = f3 - 0.02f;
        if (f > f4) {
            return (((float) Math.tanh((f - f4) / 0.02f)) * 0.02f) + f4;
        }
        float f5 = f2 + 0.02f;
        return f < f5 ? f5 - (((float) Math.tanh((f5 - f) / 0.02f)) * 0.02f) : f;
    }

    public static float[] P(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = (float) (6.283185307179586d / f4);
        float f8 = ((((f3 - f) * (f7 * f7)) - (((f5 * 2.0f) * f7) * f2)) * f6) + f2;
        return new float[]{(f6 * f8) + f, f8};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCameraFlipElapsedMs() {
        if (this.x0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.x0);
    }

    private long getCurrentDurationMs() {
        ap9 ap9Var;
        bp9 bp9Var = this.W;
        if (bp9Var == null || (ap9Var = this.b0) == null) {
            return 0L;
        }
        return ap9Var.a == 3 ? bp9Var.o() : ap9Var.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = pm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.r2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.r2 = attributes.preferredRefreshRate;
                }
                if (attributes.preferredRefreshRate == 60.0f) {
                    return;
                } else {
                    attributes.preferredRefreshRate = 60.0f;
                }
            } else {
                if (Float.isNaN(f)) {
                    return;
                }
                attributes.preferredRefreshRate = this.r2;
                this.r2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.M0) {
            return;
        }
        this.M0 = z;
        this.L0 = 0L;
        cs5 cs5Var = this.O0;
        if (z) {
            wg2.e().a(30, cs5Var);
        } else {
            wg2.e().h(cs5Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = pm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.J0;
            if (!z) {
                if (Float.isNaN(f)) {
                    return;
                }
                float f2 = this.J0;
                this.J0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f2);
                return;
            }
            if (Float.isNaN(f)) {
                this.J0 = attributes.screenBrightness;
            }
            float f3 = attributes.screenBrightness;
            if (f3 < 0.0f) {
                f3 = 0.5f;
            }
            t(1.0f, f3, Math.max(0.1f, this.I2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShapeMorphByView(boolean z) {
        ks5 ks5Var = this.I;
        if (this.P1 != z) {
            this.P1 = z;
            if (z) {
                bp9 bp9Var = this.W;
                if (bp9Var != null) {
                    cn9 cn9Var = bp9Var.l;
                    cn9Var.u1 = true;
                    rn9 rn9Var = cn9Var.v;
                    if (rn9Var != null) {
                        rn9Var.a2 = true;
                    }
                }
            } else {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                bp9 bp9Var2 = this.W;
                if (bp9Var2 != null) {
                    cn9 cn9Var2 = bp9Var2.l;
                    cn9Var2.u1 = false;
                    rn9 rn9Var2 = cn9Var2.v;
                    if (rn9Var2 != null) {
                        rn9Var2.a2 = false;
                    }
                }
                if (ks5Var != null) {
                    ks5Var.postInvalidateDelayed(166L);
                }
            }
            if (ks5Var != null) {
                ks5Var.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        ls5 ls5Var;
        boolean z = (this.Z1 == null) != (fArr == null);
        this.Z1 = fArr;
        if (z && (ls5Var = this.K) != null) {
            ls5Var.invalidateOutline();
        }
        ks5 ks5Var = this.I;
        if (ks5Var != null) {
            ks5Var.invalidate();
        }
        jnf jnfVar = this.h2;
        if (jnfVar != null) {
            jnfVar.setShape(fArr);
        }
        do9 do9Var = this.H;
        if (do9Var != null) {
            do9Var.setShapeRadii(fArr);
        }
        tnf tnfVar = this.d2;
        if (tnfVar != null) {
            tnfVar.setShape(fArr);
        }
    }

    public final boolean A() {
        bp9 bp9Var;
        if (this.f0 == null || !this.g0 || (bp9Var = this.W) == null) {
            return false;
        }
        bp9.E();
        int i = bp9Var.l0;
        new ap9(i, bp9Var.N, bp9Var.O, bp9Var.t, bp9Var.E, bp9Var.D, bp9Var.z);
        return i == 7;
    }

    public final void B() {
        if (this.t0 && this.w0 && this.u0 && this.v0) {
            this.t0 = false;
            xc4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = pm.M(24.0f) + pm.m;
        int M2 = i2 - pm.M(250.0f);
        qs5 qs5Var = this.f;
        int[] iArr = this.T;
        boolean U = qs5Var.U(iArr);
        int i4 = 0;
        if (U) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (pm.M(44.0f) * 1.5f))) - pm.M(20.0f);
            int M4 = (i6 - iArr[1]) - (pm.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (pm.M(44.0f) / 2);
            i4 = M4;
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M5 = M2 - pm.M(16.0f);
        int max = Math.max(pm.M(160.0f), Math.min(pm.M(370.0f), Math.min(i - pm.M(32.0f), M5 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M5 - max));
        if (U) {
            int M6 = (i4 - pm.M(16.0f)) - M;
            int min2 = Math.min(b50.z(32.0f, i, pm.M(370.0f)), Math.min(((i3 - pm.M(16.0f)) << 1) - i, M6));
            if (min2 > max) {
                min = qm8.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.X0 = min;
        return max;
    }

    public final void D(boolean z) {
        ap9 ap9Var;
        if (this.R0 || (ap9Var = this.b0) == null || ap9Var.a != 5) {
            return;
        }
        if (z) {
            this.S0 = true;
        } else {
            this.T0 = true;
        }
        if (this.S0 && this.T0) {
            this.R0 = true;
            this.I.invalidate();
        }
    }

    public final void E() {
        ap9 ap9Var;
        bp9 bp9Var = this.W;
        if (bp9Var == null || (ap9Var = this.b0) == null) {
            return;
        }
        int i = ap9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.P0 && (i == 2 || i == 6)) {
            if (bp9Var.y()) {
                H(2);
            }
        } else if (ap9Var.e) {
            bp9Var.w();
        }
    }

    public final void F() {
        ap9 ap9Var;
        if (this.W == null || (ap9Var = this.b0) == null || ap9Var.a != 3) {
            return;
        }
        H(2);
        this.W.x();
    }

    public final void G() {
        qs5 qs5Var = this.f;
        int[] iArr = this.T;
        boolean U = qs5Var.U(iArr);
        nnf nnfVar = this.S1;
        rve rveVar = this.L;
        if (!U) {
            rveVar.setTranslationX(pm.M(16.0f) - pm.M(3.0f));
            rveVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - pm.M(87.0f));
            nnfVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - pm.M(25.0f);
        int M2 = pm.M(16.0f);
        float M3 = M2 - pm.M(3.0f);
        this.T1 = M3;
        rveVar.setTranslationX(M3 + (nnfVar.h ? -(pm.M(160.0f) - pm.M(44.0f)) : 0));
        rveVar.setTranslationY(M);
        int M4 = (i - iArr[0]) - pm.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < rveVar.getChildCount(); i4++) {
            if (rveVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(pm.M(12.0f), ((M4 - M2) - (pm.M(44.0f) * i5)) / Math.max(1, i5));
        nnfVar.setTranslationX(pm.M(3.0f) + ((M4 - max) - nnfVar.getLayoutParams().width));
        nnfVar.setTranslationY(rveVar.getTranslationY());
        for (int i6 = 1; i6 < rveVar.getChildCount(); i6++) {
            View childAt = rveVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - pm.M(6.0f)) {
                layoutParams.leftMargin = max - pm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.m0 && i == 2) {
            return;
        }
        this.m0 = true;
        jq7.f(this.n).k(jq7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        if (this.W != null) {
            float max = Math.max(0.0f, this.d1);
            byte b = this.c1;
            float b2 = o8i.b(0.3f, b);
            float c = o8i.c(0.3f, b);
            float A = vd4.A(this.f1, b2, max, b2);
            float A2 = vd4.A(this.g1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z = max > 0.001f || this.j1 > 0.001f;
            if (z && !this.I1) {
                this.R1 = SystemClock.uptimeMillis() + 150;
                ks5 ks5Var = this.I;
                if (ks5Var != null) {
                    ks5Var.postInvalidateDelayed(166L);
                }
            }
            this.I1 = z;
            bp9 bp9Var = this.W;
            float f2 = this.j1;
            rn9 rn9Var = bp9Var.l.v;
            if (rn9Var != null) {
                rn9Var.m0 = A;
                rn9Var.n0 = A2;
                rn9Var.o0 = f;
                rn9Var.p0 = 1.0f;
                rn9Var.q0 = f2;
                rn9Var.l0 = z;
                if (z && (A != rn9Var.V1 || A2 != rn9Var.W1 || f != rn9Var.X1)) {
                    rn9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                rn9Var.V1 = A;
                rn9Var.W1 = A2;
                rn9Var.X1 = f;
                Handler handler = rn9Var.E;
                if (handler != null && z && (((f2 > 0.001f && f2 < 0.999f) || rn9Var.Y1 > SystemClock.uptimeMillis()) && !rn9Var.D1)) {
                    rn9Var.D1 = true;
                    handler.post(rn9Var.K1);
                }
            }
            bp9 bp9Var2 = this.W;
            bp9Var2.m.b = (this.a1 ? 1 : 0) | (this.b1 ? 2 : 0);
            this.W.m.c = this.c1;
            bp9 bp9Var3 = this.W;
            boolean z2 = this.k1;
            float f3 = this.f1;
            float f4 = this.g1;
            bp9Var3.m.e = f3;
            bp9Var3.m.f = f4;
            bp9Var3.m.d = z2;
            this.M1 = A;
            this.N1 = A2;
            this.O1 = f;
            ks5 ks5Var2 = this.I;
            if (ks5Var2 != null) {
                ks5Var2.invalidate();
            }
        }
    }

    public final void K(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.W == null || this.b0 == null) {
            return;
        }
        if (i == 3) {
            F();
            return;
        }
        if ((i == 1 || i == 4) && this.f0 == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                jq7.f(this.n).k(jq7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.b0.a == 3) {
                H(5);
            }
            this.f0 = new ns5(i2, i3, j, j2, z);
            this.y2 = true;
            this.x2 = false;
            this.d2.setShown(false);
            rve rveVar = this.L;
            rveVar.animate().cancel();
            for (int i4 = 0; i4 < rveVar.getChildCount(); i4++) {
                View childAt = rveVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(q33.h).start();
            }
            nnf nnfVar = this.S1;
            nnfVar.setOpen(false);
            nnfVar.animate().cancel();
            ViewPropertyAnimator duration = nnfVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(q33Var);
            ofFloat.start();
            r();
        }
    }

    public final void L(boolean z, boolean z2) {
        boolean z3 = false;
        int i = (this.w || y()) ? 8 : 0;
        d51 d51Var = this.Y0;
        d51Var.setVisibility(i);
        d51Var.setEnabled(z);
        d51Var.setClickable(z);
        d51Var.animate().cancel();
        if (this.x2 && this.B2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            d51Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(q33.g).start();
            return;
        }
        d51Var.setAlpha(f);
        d51Var.setScaleX(f2);
        d51Var.setScaleY(f2);
    }

    public final void M(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.B2 != f) {
            this.B2 = f;
            if (this.x2) {
                rve rveVar = this.L;
                int childCount = rveVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = rveVar.getChildAt(i);
                    childAt.animate().cancel();
                    d51 d51Var = this.Y0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != d51Var || d51Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? T2 : q33.h).start();
                    } else {
                        childAt.setAlpha(((childAt != d51Var || d51Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                nnf nnfVar = this.S1;
                if (nnfVar.getVisibility() == 0) {
                    nnfVar.animate().cancel();
                    if (z2) {
                        nnfVar.animate().alpha(rveVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? q33.g : q33.h).start();
                    } else {
                        nnfVar.setAlpha(rveVar.getAlpha() * f);
                    }
                }
            }
        }
    }

    public final boolean N() {
        return !this.a1 && this.d1 <= 0.001f;
    }

    public final void O() {
        setDisplayRate(true);
        g0(true);
        if (this.W != null) {
            if (!this.J1) {
                return;
            }
            this.K1++;
            jnf jnfVar = this.h2;
            if (jnfVar != null) {
                jnfVar.Q = false;
                jnfVar.S = null;
                jnfVar.W = null;
                jnfVar.a0 = null;
                jnfVar.b();
                jnfVar.setVisibility(8);
            }
            AnimatorSet animatorSet = this.i0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.i0.cancel();
            }
            v();
            if (this.W != null) {
                return;
            }
        }
        this.J1 = false;
        this.q0 = 0;
        this.l2 = false;
        this.o2 = Float.NaN;
        setVisibility(0);
        this.H.getPaint().setAlpha(jq7.d4);
        this.o0 = false;
        this.n0 = false;
        this.f0 = null;
        this.g0 = false;
        this.l0 = false;
        this.m0 = false;
        this.A0 = 0L;
        this.H.setProgress(0.0f);
        ls5 ls5Var = this.K;
        if (!this.s0) {
            if (this.z0 == null) {
                try {
                    this.z0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.z0;
            if (bitmap != null) {
                ls5Var.setImageBitmap(bitmap);
            } else {
                ls5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.s0 = true;
            ls5Var.animate().cancel();
            ls5Var.setAlpha(1.0f);
            ls5Var.invalidate();
        }
        this.w = this.s || !rd7.w1(this.n).r4.N0.f;
        this.d0 = new jre(this.n, this.s);
        this.a0 = (zo9) oqg.b.a();
        to9 to9Var = new to9(getContext(), this.J);
        to9Var.c = sc4.B(4);
        to9Var.d = (vo9) oqg.g.a();
        to9Var.e = this.a0;
        to9Var.h = oqg.e.a();
        to9Var.f = (wo9) oqg.c.a();
        to9Var.g = (xo9) oqg.d.a();
        to9Var.i = oqg.f.a();
        to9Var.j = this.s;
        to9Var.k = !this.w;
        ya3 ya3Var = this.C2;
        to9Var.l = ya3Var;
        jre jreVar = this.d0;
        to9Var.m = jreVar;
        to9Var.n = new ds5(this);
        if (to9Var.d == null) {
            fce.b("Initial camera is required");
            return;
        }
        if (to9Var.e == null) {
            fce.b("Output resolution is required");
            return;
        }
        if (to9Var.h <= 0) {
            fce.b("Video bitrate is required");
            return;
        }
        if (to9Var.f == null) {
            fce.b("Camera resolution is required");
            return;
        }
        if (to9Var.g == null) {
            fce.b("Frame rate is required");
            return;
        }
        if (ya3Var == null) {
            fce.b("Session listener is required");
            return;
        }
        if (jreVar == null) {
            fce.b("Output listener is required");
            return;
        }
        this.W = new bp9(to9Var);
        MediaController.x().W(true);
        bp9 bp9Var = this.W;
        bp9Var.getClass();
        bp9.E();
        qt4 qt4Var = bp9.n0;
        if (qt4Var != null) {
            qt4Var.run();
        }
        if (bp9Var.l0 == 1) {
            try {
                bp9Var.o.b("start requested");
                bp9Var.e(true);
                bp9Var.F(2);
                bp9Var.l.a0(bp9Var.c0, 0L, bp9Var.u);
            } catch (Exception e) {
                bp9Var.l(e);
            }
        }
        this.y.setRotation(0.0f);
        this.y.setTranslationZ(0.0f);
        this.y.setTranslationX(0.0f);
        this.y.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        gnf gnfVar = this.Z0;
        this.a1 = false;
        this.b1 = false;
        this.j1 = 0.0f;
        this.e1 = 0.0f;
        this.d1 = 0.0f;
        this.u1 = 0L;
        Bitmap bitmap2 = this.w1;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.w1 = null;
            this.H1.setShader(null);
        }
        this.S2 = -1;
        this.c1 = (byte) 0;
        this.f1 = o8i.b(0.44f, 0);
        this.g1 = o8i.c(0.44f, 0);
        this.i1 = 0.0f;
        this.h1 = 0.0f;
        this.l1 = false;
        this.k1 = false;
        if (gnfVar != null) {
            gnfVar.a(false);
            gnfVar.b(0);
        }
        if (this.Y0 != null) {
            L(false, false);
        }
        this.e2 = 1.0f;
        this.d2.setShown(false);
        this.d2.setRatio(1.0f);
        if (this.w) {
            this.U1 = 0;
        }
        this.W.m.a = this.U1;
        this.S1.setVisibility(this.w ? 8 : 0);
        this.S1.setOpen(false);
        this.S1.setSelected(this.U1);
        this.S1.animate().cancel();
        this.S1.setAlpha(1.0f);
        this.S1.setScaleX(1.0f);
        this.S1.setScaleY(1.0f);
        this.P1 = false;
        this.Q1 = 0L;
        int i = this.U1;
        if (i != 0) {
            float[] fArr = ep9.c[i];
            float[] fArr2 = this.V1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.W1, 0.0f);
            this.Y1 = true;
            bp9 bp9Var2 = this.W;
            float[] fArr3 = (float[]) fArr.clone();
            cn9 cn9Var = bp9Var2.l;
            cn9Var.t1 = fArr3;
            rn9 rn9Var = cn9Var.v;
            if (rn9Var != null) {
                rn9Var.j0 = fArr3;
            }
            setShownShape((float[]) fArr.clone());
            setShapeMorphByView(N());
        } else {
            setShownShape(null);
            Arrays.fill(this.V1, 1.0f);
            Arrays.fill(this.W1, 0.0f);
            this.Y1 = true;
        }
        G();
        this.x2 = true;
        this.y2 = false;
        for (int i2 = 0; i2 < this.L.getChildCount(); i2++) {
            View childAt = this.L.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            childAt.setTranslationX(0.0f);
            childAt.setTranslationY(0.0f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(jq7.d4);
            }
        }
        this.B2 = 1.0f;
        M(false, false);
        Q(true);
    }

    public final void Q(boolean z) {
        float f;
        float f2;
        byte b = 1;
        byte b2 = 0;
        if (z || !this.m2) {
            ps5 ps5Var = this.a;
            if (ps5Var != null) {
                ((ql1) ps5Var).b.Md.a(z, true);
            }
        } else {
            postDelayed(new fs5(this, this.K1, b2), 260L);
        }
        AnimatorSet animatorSet = this.i0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.i0.cancel();
        }
        MediaController.x().n0(z);
        if (R(z)) {
            return;
        }
        ms5 ms5Var = this.y;
        if (z && !this.p0) {
            ms5Var.setTranslationX(0.0f);
            this.C0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.p0 = z;
        View view = this.x;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.A0) <= 300) ? 0.0f : pm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new es5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        rve rveVar = this.L;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, fArr), ObjectAnimator.ofFloat(ms5Var, (Property<ms5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ms5Var, (Property<ms5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ms5Var, (Property<ms5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ms5Var, (Property<ms5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.O, (Property<ImageView, Float>) property, (this.n0 && z) ? 1.0f : 0.0f), ofFloat);
        this.i0.setDuration(180L);
        this.i0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator valueAnimator2 = this.w2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.z2 = 1.0f;
            do9 do9Var = this.H;
            do9Var.setArcFade(1.0f);
            do9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.v2 = ofFloat2;
            ofFloat2.addUpdateListener(new es5(this, b2));
            this.v2.setStartDelay(140L);
            this.v2.setDuration(380L);
            this.v2.setInterpolator(q33.h);
            this.v2.start();
            setTranslationX(0.0f);
        } else {
            this.i0.addListener(new hs5(this, b));
        }
        this.i0.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0 A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #3 {all -> 0x00e5, blocks: (B:33:0x00ad, B:35:0x00b7, B:38:0x00c0), top: B:32:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(boolean z) {
        char c;
        boolean z2;
        View view;
        jnf jnfVar;
        int i;
        char c2;
        jnf jnfVar2;
        Bitmap bitmap;
        boolean z3;
        View view2;
        int i2;
        int i3;
        Bitmap bitmap2;
        jnf jnfVar3;
        View rootView;
        boolean z4;
        rve rveVar = this.L;
        ms5 ms5Var = this.y;
        if (z && (getMeasuredWidth() == 0 || this.K0 == 0 || (!this.l2 && getMeasuredWidth() != 0 && (C(getMeasuredWidth(), getMeasuredHeight()) != this.K0 || this.X0 - pm.M(32.0f) != ((FrameLayout.LayoutParams) ms5Var.getLayoutParams()).topMargin)))) {
            this.l2 = true;
            this.k2 = true;
            ms5Var.setAlpha(0.0f);
            rveVar.setAlpha(0.0f);
            this.p0 = true;
            requestLayout();
            return true;
        }
        this.k2 = false;
        if (getMeasuredWidth() == 0 || this.K0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.K0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) ms5Var.getLayoutParams()).topMargin + pm.M(32.0f) + this.B0;
        float f = this.K0;
        RectF rectF = this.i2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.z0;
        ImageView imageView = this.O;
        View view3 = this.x;
        jnf jnfVar4 = this.h2;
        qs5 qs5Var = this.f;
        int[] iArr = this.T;
        if (z) {
            c = 1;
            z2 = 0;
            view = view3;
            jnfVar = jnfVar4;
        } else {
            try {
                bitmap = this.p2;
                this.p2 = null;
            } catch (Throwable unused) {
                jnfVar2 = jnfVar4;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                jnfVar2 = jnfVar4;
            } else {
                jnfVar2 = jnfVar4;
                try {
                    if (SystemClock.uptimeMillis() - this.q2 > 150) {
                        bitmap.recycle();
                    }
                    if (bitmap == null) {
                        bitmap = this.J.getBitmap(Math.min(this.K0, pm.M(240.0f)), Math.min(this.K0, pm.M(240.0f)));
                    }
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    try {
                        bitmap3 = p(bitmap);
                    } catch (Throwable unused3) {
                    }
                    boolean z5 = this.n2;
                    this.n2 = false;
                    if (!this.m2 || z5) {
                        if (bitmap3 != null) {
                            int[] iArr2 = this.A2;
                            if (qs5Var.C(iArr2)) {
                                this.m2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (qs5Var.O()) {
                                    RectF rectF2 = new RectF();
                                    if (!X() && this.a1 && this.d1 > 0.95f && bitmap != null) {
                                        if (!bitmap3.isMutable()) {
                                            try {
                                                bitmap3 = bitmap3.copy(Bitmap.Config.ARGB_8888, true);
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        float f2 = this.M1;
                                        float f3 = this.N1;
                                        float f4 = this.O1;
                                        if (bitmap3 != null && bitmap3.isMutable() && rectF.width() > 0.0f) {
                                            try {
                                                float width = bitmap3.getWidth();
                                                float f5 = f4 * width * 1.03f;
                                                float f6 = f2 * width;
                                                float height = f3 * bitmap3.getHeight();
                                                view2 = view3;
                                                try {
                                                    int max = Math.max(2, Math.round(f5 * 2.0f));
                                                    Bitmap createBitmap = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
                                                    i2 = i5;
                                                    try {
                                                        Canvas canvas = new Canvas(createBitmap);
                                                        Path path = new Path();
                                                        float f7 = max / 2.0f;
                                                        i3 = i4;
                                                        try {
                                                            path.addCircle(f7, f7, f7, Path.Direction.CW);
                                                            canvas.clipPath(path);
                                                            canvas.drawBitmap(bitmap, f7 - f6, f7 - height, (Paint) null);
                                                            Paint paint = new Paint(1);
                                                            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                                            new Canvas(bitmap3).drawCircle(f6, height, f5, paint);
                                                            float width2 = rectF.width() / width;
                                                            float f8 = rectF.left;
                                                            float f9 = rectF.top;
                                                            rectF2.set(((f6 - f5) * width2) + f8, ((height - f5) * width2) + f9, ((f6 + f5) * width2) + f8, ((height + f5) * width2) + f9);
                                                            bitmap2 = createBitmap;
                                                        } catch (Throwable unused5) {
                                                        }
                                                    } catch (Throwable unused6) {
                                                    }
                                                } catch (Throwable unused7) {
                                                }
                                            } catch (Throwable unused8) {
                                            }
                                            byte b = 1;
                                            hnf hnfVar = new hnf(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            fs5 fs5Var = new fs5(this, this.K1, b);
                                            jnfVar3 = jnfVar2;
                                            jnfVar3.Q = false;
                                            jnfVar3.b();
                                            jnfVar3.W = hnfVar;
                                            jnfVar3.a0 = fs5Var;
                                            rootView = jnfVar3.getRootView();
                                            if (rootView != null || rootView == jnfVar3) {
                                                z4 = false;
                                                jnfVar3.setVisibility(0);
                                                jnfVar3.invalidate();
                                            } else {
                                                jnfVar3.c0 = rootView;
                                                ub1 ub1Var = new ub1(jnfVar3, rootView, (byte) 5);
                                                jnfVar3.b0 = ub1Var;
                                                z4 = false;
                                                ub1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(jnfVar3.b0);
                                                jnfVar3.setVisibility(8);
                                                jnfVar3.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                jnfVar3.f0 = bitmap2;
                                                jnfVar3.g0.set(rectF2);
                                                jnfVar3.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.p0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            ms5Var.animate().cancel();
                                            ms5Var.setAlpha(0.0f);
                                            rveVar.animate().alpha(0.0f).setDuration(160L).start();
                                            this.S1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                            imageView.setAlpha(0.0f);
                                            return true;
                                        }
                                    }
                                    view2 = view3;
                                    i2 = i5;
                                    i3 = i4;
                                    bitmap2 = null;
                                    byte b2 = 1;
                                    hnf hnfVar2 = new hnf(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    fs5 fs5Var2 = new fs5(this, this.K1, b2);
                                    jnfVar3 = jnfVar2;
                                    jnfVar3.Q = false;
                                    jnfVar3.b();
                                    jnfVar3.W = hnfVar2;
                                    jnfVar3.a0 = fs5Var2;
                                    rootView = jnfVar3.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    jnfVar3.setVisibility(0);
                                    jnfVar3.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.p0 = z4;
                                    if (view2 != null) {
                                    }
                                    ms5Var.animate().cancel();
                                    ms5Var.setAlpha(0.0f);
                                    rveVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.S1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                jnfVar = jnfVar2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        jnfVar = jnfVar2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        jnfVar = jnfVar2;
                    }
                    this.m2 = z3;
                    z2 = z3;
                }
                bitmap = null;
                boolean z52 = this.n2;
                this.n2 = false;
                if (this.m2) {
                }
                if (bitmap3 != null) {
                }
                c = 1;
                view = view3;
                jnfVar = jnfVar2;
                z3 = false;
                this.m2 = z3;
                z2 = z3;
            }
            bitmap = null;
            if (bitmap == null) {
            }
            if (bitmap != null) {
            }
            bitmap = null;
            boolean z522 = this.n2;
            this.n2 = false;
            if (this.m2) {
            }
            if (bitmap3 != null) {
            }
            c = 1;
            view = view3;
            jnfVar = jnfVar2;
            z3 = false;
            this.m2 = z3;
            z2 = z3;
        }
        if (!qs5Var.U(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M2 = pm.M(12.0f) + (i6 - iArr[z2]);
        float M3 = pm.M(97.0f) + (i7 - iArr[c]);
        float M4 = pm.M(20.0f);
        float f10 = M2 - M4;
        float f11 = M3 - M4;
        float f12 = M2 + M4;
        float f13 = M3 + M4;
        RectF rectF3 = this.j2;
        rectF3.set(f10, f11, f12, f13);
        this.p0 = z;
        if (view != null) {
            view.invalidate();
        }
        ms5Var.animate().cancel();
        ms5Var.setScaleX(1.0f);
        ms5Var.setScaleY(1.0f);
        ms5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        ms5Var.setAlpha(0.0f);
        int i8 = this.K1;
        float f14 = (z && this.s0) ? 0.15686275f : 0.0f;
        ri riVar = new ri((Object) this, i8, (byte) 9);
        RectF rectF4 = jnfVar.r;
        RectF rectF5 = jnfVar.s;
        if (z || !jnfVar.Q || !jnfVar.P || jnfVar.O == null) {
            jnfVar.x = false;
            jnfVar.w = z ? 0.5f : 0.32f;
            jnfVar.K = z ? 0.0f : 1.0f;
            jnfVar.L = z ? 1.0f : 0.0f;
            jnfVar.M = 0.0f;
            jnfVar.N = 0.0f;
            jnfVar.P = z;
            jnfVar.S = riVar;
            jnfVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = jnfVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = jnfVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = jnfVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                jnfVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            jnfVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(jnfVar.O);
            float f15 = max2;
            float f16 = (f15 - 4.0f) / f15;
            float f17 = f15 / 2.0f;
            canvas2.scale(f16, f16, f17, f17);
            Paint paint3 = new Paint(3);
            if (bitmap3 == null || bitmap3.isRecycled()) {
                paint3.setColor(-12959930);
            } else {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                Matrix matrix = new Matrix();
                float max3 = Math.max(f15 / bitmap3.getWidth(), f15 / bitmap3.getHeight());
                matrix.setScale(max3, max3);
                matrix.postTranslate(b50.c(bitmap3.getWidth(), max3, f15, 2.0f), b50.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = jnfVar.b;
            if (fArr != null) {
                ep9.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (jnfVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (jnfVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = jnfVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            jnfVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            jnfVar.R = SystemClock.uptimeMillis();
            i = 1;
            jnfVar.Q = true;
            c2 = 0;
            jnfVar.setVisibility(0);
            jnfVar.invalidate();
        } else {
            jnfVar.P = false;
            jnfVar.S = riVar;
            jnfVar.x = true;
            jnfVar.y = jnfVar.K;
            jnfVar.H = jnfVar.L;
            jnfVar.I = jnfVar.M;
            jnfVar.J = Math.max(jnfVar.N, 0.0f);
            jnfVar.w = ((jnf.a(jnfVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            jnfVar.R = SystemClock.uptimeMillis() - 8;
            jnfVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.i0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(rveVar, (Property<rve, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.n0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.i0.setStartDelay(z ? 120L : 0L);
        this.i0.setDuration(z ? 260L : 180L);
        this.i0.setInterpolator(q33.h);
        this.i0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < rveVar.getChildCount(); i9++) {
            View childAt = rveVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((rveVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(q33.k).start();
        }
        ValueAnimator valueAnimator = this.w2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.z2 = 1.0f;
        do9 do9Var = this.H;
        do9Var.setArcFade(1.0f);
        do9Var.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.v2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v2 = ofFloat3;
        ofFloat3.addUpdateListener(new es5(this, (byte) 4));
        this.v2.setStartDelay(420L);
        this.v2.setDuration(380L);
        this.v2.setInterpolator(q33.h);
        this.v2.start();
        return true;
    }

    public final void S() {
        if (this.I0) {
            this.I0 = false;
            jq7.e().k(jq7.m1, 512);
        }
    }

    public final void T() {
        this.q1 = 0L;
        if (this.s1) {
            return;
        }
        this.s1 = true;
        postOnAnimation(this.t1);
    }

    public final void U() {
        boolean z = this.b1;
        this.b1 = !z;
        bp9 bp9Var = this.W;
        if (bp9Var != null) {
            uo9 uo9Var = this.c0;
            vo9 vo9Var = null;
            vo9 vo9Var2 = uo9Var != null ? uo9Var.b : null;
            if (!z && vo9Var2 != null && vo9Var2 == (vo9Var = vo9.a)) {
                vo9Var = vo9.b;
            }
            bp9.E();
            if (bp9Var.B != vo9Var) {
                bp9Var.B = vo9Var;
                if (bp9Var.v != null) {
                    bp9Var.I();
                    bp9Var.u();
                    if (bp9Var.z && bp9Var.l0 == 3 && !bp9Var.D) {
                        if (bp9Var.m0 == 1) {
                            bp9Var.z = false;
                        }
                        bp9Var.a();
                        bp9Var.v();
                    }
                }
            }
        }
        this.v1 = this.j1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.u1 = currentAnimationTimeMillis;
        bp9 bp9Var2 = this.W;
        if (bp9Var2 != null) {
            float f = this.v1;
            float f2 = this.b1 ? 1.0f : 0.0f;
            rn9 rn9Var = bp9Var2.l.v;
            if (rn9Var != null) {
                rn9Var.N1 = f;
                rn9Var.O1 = f2;
                rn9Var.M1 = currentAnimationTimeMillis;
                Handler handler = rn9Var.E;
                if (handler != null && !rn9Var.D1) {
                    rn9Var.D1 = true;
                    handler.post(rn9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        ks5 ks5Var = this.I;
        if (ks5Var != null) {
            bp9 bp9Var = this.W;
            int i = ((bp9Var == null || !bp9Var.q()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.S2) {
                this.S2 = i;
                ks5Var.invalidate();
            }
        }
    }

    public final void W() {
        if (this.X1) {
            return;
        }
        setShapeMorphByView(this.Z1 != null && N());
    }

    public final boolean X() {
        ap9 ap9Var = this.b0;
        if (ap9Var == null) {
            return false;
        }
        int i = ap9Var.a;
        if (i == 5 && this.R0) {
            return true;
        }
        if (this.P0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void Y() {
        ap9 ap9Var;
        bp9 bp9Var = this.W;
        if (bp9Var == null || (ap9Var = this.b0) == null || this.c0 == null) {
            return;
        }
        boolean z = !ap9Var.g;
        bp9.E();
        if (bp9Var.l0 != 3 || bp9Var.D || bp9Var.m0 == 1) {
            return;
        }
        bp9Var.z = z;
        bp9Var.a();
        bp9Var.v();
        c0();
    }

    public final void Z() {
        ap9 ap9Var;
        int min;
        Bitmap bitmap;
        bp9 bp9Var;
        pr1 pr1Var;
        bp9 bp9Var2 = this.W;
        if (bp9Var2 == null || (ap9Var = this.b0) == null) {
            return;
        }
        int i = ap9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.P0 && (i == 2 || i == 6)) {
            if (bp9Var2.y()) {
                H(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.J.isAvailable()) {
                try {
                    min = Math.min(this.J.getWidth(), pm.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.J.getBitmap(min, min);
                    bp9Var = this.W;
                    bp9Var.getClass();
                    bp9.E();
                    if (bp9Var.l0 == 5 || bp9Var.T - bp9Var.S >= bp9Var.t) {
                    }
                    bp9Var.Y++;
                    bp9Var.I = false;
                    bp9Var.o.b("resume requested: trim=" + bp9Var.S + ".." + bp9Var.T + ", sourceDurationMs=" + bp9Var.N);
                    bp9Var.B();
                    bp9Var.F(6);
                    bp9Var.j.execute(new fb7((Object) bp9Var, bp9Var.s(), (Object) bp9Var.c0, (Object) bp9Var.b0, (Object) bp9Var.d0, (byte) 18));
                    if (bitmap != null) {
                        this.K.animate().cancel();
                        this.K.setImageBitmap(bitmap);
                        this.K.setAlpha(1.0f);
                        this.Q0 = true;
                    }
                    this.e0 = null;
                    this.m0 = false;
                    this.P0 = true;
                    jq7.f(this.n).k(jq7.r2, new Object[0]);
                    a(true);
                    long j = this.b0.b;
                    ss5 ss5Var = this.c;
                    if (ss5Var == null || (pr1Var = ((sq1) ss5Var).a.e0) == null || !pr1Var.b2) {
                        return;
                    }
                    pr1Var.a2 = j;
                    ry1 ry1Var = pr1Var.c1;
                    if (ry1Var != null && ry1Var.r) {
                        ry1Var.h = j;
                        ry1Var.invalidate();
                    }
                    ny1 ny1Var = pr1Var.d2;
                    if (ny1Var != null && ny1Var.f) {
                        if (!ny1Var.e) {
                            long j2 = ny1Var.h;
                            if (j2 >= 0) {
                                if (!ny1Var.c) {
                                    ny1Var.a = ny1.a(Math.max(0L, j - j2));
                                }
                                ny1Var.invalidate();
                            }
                        }
                        ny1Var.h = j;
                        ny1Var.a = 1.0f;
                        ny1Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = pr1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = pr1Var.U7;
                    if (nVar == null || !nVar.d) {
                        return;
                    }
                    nVar.invalidate();
                    return;
                }
            }
            bitmap = null;
            bp9Var = this.W;
            bp9Var.getClass();
            bp9.E();
            if (bp9Var.l0 == 5) {
            }
        }
    }

    public final void a0() {
        uo9 uo9Var;
        ap9 ap9Var = this.b0;
        boolean z = false;
        boolean z2 = (ap9Var == null || !ap9Var.a() || this.t0) ? false : true;
        this.M.setEnabled(z2);
        if (z2 && (uo9Var = this.c0) != null && uo9Var.c != 1) {
            z = true;
        }
        this.N.setEnabled(z);
        c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        bp9 bp9Var;
        boolean z;
        if (this.Y0 == null || (bp9Var = this.W) == null) {
            return;
        }
        if (!this.w) {
            cn9 cn9Var = bp9Var.l;
            if (cn9Var.n0 && !cn9Var.m0) {
                cn9 cn9Var2 = bp9Var.l;
                if (cn9Var2.s1 > cn9Var2.e) {
                    z = true;
                    if (z != this.Y0.isEnabled()) {
                        if (!z && this.Y0.getVisibility() == 0 && y()) {
                            L(false, false);
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        this.a1 = false;
                        gnf gnfVar = this.Z0;
                        if (gnfVar != null) {
                            gnfVar.a(false);
                        }
                        W();
                        T();
                    }
                    L(z, true);
                    return;
                }
            }
        }
        z = false;
        if (z != this.Y0.isEnabled()) {
        }
    }

    public final void c0() {
        ap9 ap9Var = this.b0;
        boolean z = ap9Var != null && ap9Var.g;
        boolean z2 = this.D2 > 0.5f;
        bl4 bl4Var = this.N;
        if (z2 != z) {
            if (this.F2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.F2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.F2.setColor(-419441142);
                bl4Var.setForeground(new sd(this));
            }
            ValueAnimator valueAnimator = this.E2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D2, z ? 1.0f : 0.0f);
            this.E2 = ofFloat;
            ofFloat.addUpdateListener(new es5(this, (byte) 2));
            this.E2.setDuration(220L);
            this.E2.setInterpolator(q33.h);
            this.E2.start();
        }
        knf knfVar = this.V;
        knfVar.a(!z, true);
        if (bl4Var.getDrawable() != knfVar) {
            bl4Var.setImageDrawable(knfVar);
        }
    }

    public final void d0() {
        pr1 pr1Var;
        ap9 ap9Var = this.b0;
        if (ap9Var != null) {
            long j = ap9Var.d;
            if (ap9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + ap9Var.b) - ap9Var.c);
                this.A0 = min;
                this.H.setProgress(min / j);
                if (this.B2 < 1.0f && this.f.z()) {
                    M(true, true);
                }
                ss5 ss5Var = this.c;
                if (ss5Var == null || (pr1Var = ((sq1) ss5Var).a.e0) == null || !pr1Var.b2) {
                    return;
                }
                pr1Var.a2 = min;
                ry1 ry1Var = pr1Var.c1;
                if (ry1Var != null && ry1Var.r) {
                    ry1Var.h = min;
                    ry1Var.invalidate();
                }
                ny1 ny1Var = pr1Var.d2;
                if (ny1Var != null && ny1Var.f) {
                    if (!ny1Var.e) {
                        long j2 = ny1Var.h;
                        if (j2 >= 0) {
                            if (!ny1Var.c) {
                                ny1Var.a = ny1.a(Math.max(0L, min - j2));
                            }
                            ny1Var.invalidate();
                        }
                    }
                    ny1Var.h = min;
                    ny1Var.a = 1.0f;
                    ny1Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = pr1Var.c2;
                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                    slideTextView.invalidate();
                }
                n nVar = pr1Var.U7;
                if (nVar == null || !nVar.d) {
                    return;
                }
                nVar.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            nnf nnfVar = this.S1;
            if (nnfVar.h) {
                Rect rect = this.W0;
                nnfVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (nnfVar.getParent() == this ? 0 : ((View) nnfVar.getParent()).getLeft())), (int) (motionEvent.getY() - (nnfVar.getParent() == this ? 0 : ((View) nnfVar.getParent()).getTop())))) {
                    nnfVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    rve rveVar = this.L;
                    if (rveVar != null && rveVar.getVisibility() == 0 && rveVar.getAlpha() > 0.01f) {
                        float left = (x - rveVar.getLeft()) - rveVar.getTranslationX();
                        float top = (y - rveVar.getTop()) - rveVar.getTranslationY();
                        for (int i = 0; i < rveVar.getChildCount(); i++) {
                            View childAt = rveVar.getChildAt(i);
                            if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.01f) {
                                if (left < childAt.getTranslationX() + childAt.getLeft()) {
                                    continue;
                                } else if (left >= childAt.getTranslationX() + childAt.getRight()) {
                                    continue;
                                } else if (top < childAt.getTranslationY() + childAt.getTop()) {
                                    continue;
                                } else if (top >= childAt.getTranslationY() + childAt.getBottom()) {
                                }
                            }
                        }
                    }
                    this.V0 = true;
                    return true;
                }
            }
        }
        if (!this.V0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.V0 = false;
        return true;
    }

    public final void e0(int i) {
        rve rveVar;
        bp9 bp9Var;
        Bitmap bitmap;
        boolean z = i == 1 || i == 2 || i == 3;
        if (this.y2 || z == this.x2) {
            return;
        }
        this.x2 = z;
        if (!z) {
            this.d2.setShown(false);
        }
        ValueAnimator valueAnimator = this.w2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.v2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        float f = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z2, z ? 1.0f : 0.0f);
        this.w2 = ofFloat;
        ofFloat.addUpdateListener(new es5(this, (byte) 5));
        this.w2.setDuration(z ? 320L : 240L);
        this.w2.setInterpolator(q33.h);
        this.w2.start();
        qs5 qs5Var = this.f;
        if (!z && (bitmap = this.z0) != null && !bitmap.isRecycled()) {
            try {
                qs5Var.u(Bitmap.createScaledBitmap(this.z0, pm.M(64.0f), pm.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (bp9Var = this.W) != null) {
            ArrayList n = bp9Var.n(Math.max(1L, getCurrentDurationMs()));
            if (!n.isEmpty()) {
                qs5Var.a0(n);
            }
        }
        float f2 = z ? this.B2 : 0.0f;
        int i2 = 0;
        while (true) {
            rveVar = this.L;
            long j = 200;
            if (i2 >= rveVar.getChildCount()) {
                break;
            }
            View childAt = rveVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(jq7.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            d51 d51Var = this.Y0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != d51Var || d51Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(q33.h).start();
            i2++;
            f = 0.0f;
        }
        nnf nnfVar = this.S1;
        if (nnfVar.getVisibility() == 0) {
            nnfVar.setOpen(false);
            nnfVar.animate().cancel();
            nnfVar.animate().alpha(z ? rveVar.getAlpha() * this.B2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(q33.h).start();
        }
    }

    public final void f0() {
        this.y.setTranslationY(this.C0 + this.B0);
    }

    public final void g0(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            if (z != (this.s2 != null)) {
                Activity parentActivity = this.f.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = pm.X(getContext());
                }
                if (parentActivity != null) {
                    if (!z) {
                        dj0.A(parentActivity.getWindow(), this.s2);
                        this.s2 = null;
                    } else {
                        this.t2 = 0.0f;
                        this.u2 = 0;
                        this.s2 = dj0.C(parentActivity.getWindow(), new ik3(this, (byte) 21));
                    }
                }
            }
        }
    }

    @Override // us5
    public View getButtonsLayout() {
        return this.L;
    }

    @Override // us5
    public rs5 getCameraContainer() {
        return this.y;
    }

    @Override // us5
    public RectF getCameraRect() {
        js5 js5Var = this.J;
        int[] iArr = this.P;
        js5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], js5Var.getWidth() + r2, js5Var.getHeight() + iArr[1]);
    }

    @Override // us5
    public View getMuteImageView() {
        return this.O;
    }

    @Override // us5
    public Paint getPaint() {
        return this.H.getPaint();
    }

    @Override // us5
    public TextureView getTextureView() {
        return this.J;
    }

    public final void i(float f) {
        ValueAnimator valueAnimator = this.O2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J2, f);
        this.O2 = ofFloat;
        ofFloat.addUpdateListener(new es5(this, (byte) 1));
        this.O2.setDuration(f > 0.0f ? 380L : 300L);
        this.O2.setInterpolator(f > 0.0f ? q33.k : q33.h);
        this.O2.start();
    }

    public final void j() {
        ap9 ap9Var;
        bmf bmfVar;
        if (this.W == null || (ap9Var = this.b0) == null || (bmfVar = this.e0) == null) {
            return;
        }
        long j = ap9Var.b;
        long max = Math.max(0L, bmfVar.a);
        long j2 = this.e0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        bp9 bp9Var = this.W;
        bp9Var.getClass();
        bp9.E();
        if (bp9Var.l0 == 5) {
            long max2 = Math.max(0L, Math.min(bp9Var.N, max));
            long max3 = Math.max(max2, Math.min(bp9Var.N, j));
            if (max3 - max2 >= Math.min(800L, bp9Var.N)) {
                bp9Var.S = max2;
                bp9Var.T = max3;
                m64 m64Var = bp9Var.e0;
                if (m64Var != null) {
                    m64Var.l1(max2);
                }
                bp9Var.d.getClass();
                bp9Var.v();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        js5 js5Var = this.J;
        if (js5Var.getWidth() > 0 && js5Var.getHeight() > 0) {
            Matrix matrix = this.Q;
            js5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.R;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / js5Var.getWidth();
                float height = bitmap.getHeight() / js5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.S);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void l(boolean z) {
        if (A()) {
            return;
        }
        boolean z2 = z();
        bp9 bp9Var = this.W;
        if (bp9Var == null || !bp9Var.b()) {
            return;
        }
        this.J1 = true;
        this.m2 = z2;
        boolean z3 = z && !z2;
        this.n2 = z3;
        this.o2 = z3 ? Math.min(0.0f, this.f.c()) : Float.NaN;
        this.f0 = null;
        H(z ? 0 : 6);
        jre jreVar = this.d0;
        if (jreVar != null) {
            jreVar.d(true);
        }
        this.d0 = null;
        MediaController.x().W(false);
        Q(false);
    }

    public final void m() {
        if (this.t0 || this.k0 != null) {
            this.y0++;
            ValueAnimator valueAnimator = this.k0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.k0.cancel();
                this.k0 = null;
            }
            this.t0 = false;
            this.u0 = false;
            this.v0 = false;
            this.w0 = false;
        }
    }

    public final void n(float f, int i) {
        ap9 ap9Var;
        if (this.W == null || (ap9Var = this.b0) == null || ap9Var.a != 5) {
            return;
        }
        j();
        if (i == 0) {
            this.W.z();
            return;
        }
        if (i == 1) {
            this.W.w();
            return;
        }
        if (i == 2) {
            bp9 bp9Var = this.W;
            long j = (long) (f * this.b0.b);
            bp9Var.getClass();
            bp9.E();
            if (bp9Var.l0 != 5 || bp9Var.e0 == null) {
                return;
            }
            long j2 = bp9Var.S;
            bp9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, bp9Var.T - 1), j)));
            bp9Var.d.getClass();
        }
    }

    public final bmf o(File file, long j, w80 w80Var) {
        xo9 xo9Var;
        bmf bmfVar = new bmf();
        bmfVar.a = -1L;
        bmfVar.b = -1L;
        bmfVar.r = j;
        bmfVar.q = Math.max(1L, w80Var == null ? file.length() : w80Var.a);
        bmfVar.s = true;
        bp9 bp9Var = this.W;
        bmfVar.n = (bp9Var == null || (xo9Var = bp9Var.x) == null) ? (byte) 30 : xo9Var.a;
        zo9 zo9Var = this.a0;
        short s = zo9Var == null ? (short) 480 : zo9Var.a;
        bmfVar.h = s;
        bmfVar.k = s;
        bmfVar.i = s;
        bmfVar.l = s;
        bmfVar.o = file.getAbsolutePath();
        if (w80Var != null) {
            bmfVar.x = (qzb) w80Var.b;
            bmfVar.y = (kzb) w80Var.c;
            bmfVar.z = (byte[]) w80Var.d;
            bmfVar.A = (byte[]) w80Var.e;
        }
        return bmfVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setScreenFlashEnabled(false);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P2.layout(0, 0, i3 - i, i4 - i2);
        G();
        if (this.k2) {
            this.k2 = false;
            post(new cs5(this, (byte) 0));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean U = this.f.U(this.T);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.X0;
        if (this.W == null) {
            this.q0 = 0;
        } else {
            int i4 = this.q0;
            if (i4 > 0) {
                i3 = this.r0;
                C = i4;
            } else if (U) {
                this.q0 = C;
                this.r0 = i3;
            }
        }
        int M = pm.M(32.0f);
        ms5 ms5Var = this.y;
        ((FrameLayout.LayoutParams) ms5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.O;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - pm.M(24.0f);
        if (this.K0 != C) {
            this.K0 = C;
            int i5 = C + (M << 1);
            ms5Var.getLayoutParams().width = i5;
            ms5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ap9 ap9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.U0 = (this.W == null || (ap9Var = this.b0) == null || !ap9Var.a() || this.a1 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.U0) {
            int pointerCount = motionEvent.getPointerCount();
            tnf tnfVar = this.d2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                tnfVar.d(obtain);
                obtain.recycle();
                this.U0 = false;
                return true;
            }
            if (actionMasked != 1 || (tnfVar.K && tnfVar.L)) {
                tnfVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                tnfVar.d(obtain2);
                obtain2.recycle();
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.U0 = false;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            E();
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        float[] fArr = this.Z1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        ep9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = pm.X(getContext());
        if (X != null) {
            X.getWindow().clearFlags(128);
        }
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.W == null || !A()) {
            bp9 bp9Var = this.W;
            if (bp9Var != null) {
                bp9Var.A();
                this.W = null;
            }
        } else {
            this.h0 = true;
            this.W.A();
        }
        jre jreVar = this.d0;
        if (jreVar != null && !this.h0) {
            jreVar.d(!this.o0);
            this.d0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        ap9 ap9Var;
        if (this.f0 == null || this.g0 || this.W == null || (ap9Var = this.b0) == null) {
            return;
        }
        int i = ap9Var.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        bp9 bp9Var = this.W;
        boolean z = this.n0;
        boolean z2 = !z;
        bp9Var.getClass();
        bp9.E();
        int i2 = bp9Var.l0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            bp9Var.o.b("finish requested: state=" + s98.A(bp9Var.l0) + ", includeAudio=" + z2 + ", durationMs=" + bp9Var.o() + ", trim=" + bp9Var.S + ".." + bp9Var.T);
            bp9Var.G = z2;
            if (bp9Var.l0 == 3) {
                bp9Var.N = bp9Var.o();
                bp9Var.F = true;
                bp9Var.h();
                bp9Var.i.removeCallbacks(bp9Var.f0);
                bp9Var.F(7);
                boolean b0 = bp9Var.l.b0();
                bp9Var.J = b0;
                if (!b0) {
                    bp9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                bp9Var.C();
                bp9Var.F(7);
                bp9Var.j.execute(new in7(bp9Var, bp9Var.c0, bp9Var.s() || z, bp9Var.d0, z2, bp9Var.s() ? 1 : 2, bp9Var.b0));
            }
            z3 = true;
        }
        this.g0 = z3;
    }

    public final void s() {
        if (this.H0) {
            tnf tnfVar = this.d2;
            rnf rnfVar = tnfVar.M;
            if (tnfVar.x) {
                tnfVar.x = false;
                tnfVar.removeCallbacks(rnfVar);
                tnfVar.postDelayed(rnfVar, 2000L);
                tnfVar.invalidate();
            }
            this.H0 = false;
            this.F0 = -1;
            this.G0 = -1;
            if (this.W == null) {
                return;
            }
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E0, 0.0f);
            this.j0 = ofFloat;
            ofFloat.setDuration(350L);
            this.j0.addUpdateListener(new es5(this, (byte) 3));
            this.j0.start();
        }
    }

    @Override // us5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // us5
    public void setIsMessageTransition(boolean z) {
        this.y.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        rve rveVar = this.L;
        rveVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(rveVar);
        ms5 ms5Var = this.y;
        ms5Var.setAlpha(0.0f);
        ms5Var.setScaleX(0.1f);
        ms5Var.setScaleY(0.1f);
        ms5Var.setTranslationX(0.0f);
        ImageView imageView = this.O;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.H.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.R2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.P2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R2 = ofFloat;
        ofFloat.addUpdateListener(new in(this, alpha, f, f3, f2, (byte) 3));
        this.R2.setDuration(250L);
        this.R2.setInterpolator(q33.h);
        this.R2.start();
    }

    public final boolean u() {
        bp9 bp9Var;
        rn9 rn9Var;
        if (this.d1 <= 0.001f && this.j1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.R1 || !((bp9Var = this.W) == null || (rn9Var = bp9Var.l.v) == null || !rn9Var.J1)) && !this.P1 && uptimeMillis >= this.Q1;
    }

    public final void v() {
        q();
        ms5 ms5Var = this.y;
        ms5Var.setTranslationX(0.0f);
        this.C0 = 0.0f;
        f0();
        ms5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.s0) {
            this.s0 = false;
            ls5 ls5Var = this.K;
            ls5Var.invalidate();
            ls5Var.animate().cancel();
            ls5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(q33.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.Q0) {
            this.Q0 = false;
            ls5 ls5Var = this.K;
            ls5Var.animate().cancel();
            if (z) {
                ls5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(q33.j).start();
            } else {
                ls5Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        if (cn9.G(getContext())) {
            return true;
        }
        bp9 bp9Var = this.W;
        if (bp9Var == null) {
            return false;
        }
        cn9 cn9Var = bp9Var.l;
        int i = cn9Var.s1;
        if (!cn9Var.m0 || cn9Var.o0) {
            return i != 0 && i <= cn9Var.e;
        }
        return true;
    }

    public final boolean z() {
        ap9 ap9Var = this.b0;
        if (ap9Var == null) {
            return false;
        }
        int i = ap9Var.a;
        return i == 4 || i == 5 || i == 6;
    }
}
