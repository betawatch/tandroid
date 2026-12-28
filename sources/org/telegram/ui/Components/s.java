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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s extends cy5 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final mk4 B2;
    public float C0;
    public float C1;
    public float C2;
    public float D0;
    public final RectF D1;
    public ValueAnimator D2;
    public int E0;
    public final RectF E1;
    public GradientDrawable E2;
    public int F0;
    public final Matrix F1;
    public qx5 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final sx5 H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final rx5 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final tx5 J;
    public int J0;
    public int J1;
    public float J2;
    public final oje K;
    public long K0;
    private final Path K1;
    public float K2;
    public final gp4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final gp4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final kx5 N0;
    public float N1;
    public ValueAnimator N2;
    public final int[] O;
    public boolean O0;
    public boolean O1;
    public final View O2;
    public final Matrix P;
    public boolean P0;
    public long P1;
    public in0 P2;
    public final float[] Q;
    public boolean Q0;
    public long Q1;
    public ValueAnimator Q2;
    public final Paint R;
    public boolean R0;
    public final pbf R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final mbf T;
    public boolean T0;
    public int T1;
    public final mbf U;
    public boolean U0;
    public final float[] U1;
    public ox9 V;
    public final Rect V0;
    public final float[] V1;
    public mx9 W;
    public int W0;
    public boolean W1;
    public final u51 X0;
    public boolean X1;
    public final ibf Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public nx9 a0;
    public boolean a1;
    public long a2;
    public hx9 b0;
    public byte b1;
    public final ox5 b2;
    public gfe c0;
    public float c1;
    public final vbf c2;
    public daf d0;
    public float d1;
    public float d2;
    public vx5 e0;
    public float e1;
    public ValueAnimator e2;
    public final yx5 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final lbf g2;
    public final wie h;
    public AnimatorSet h0;
    public float h1;
    public final RectF h2;
    public ValueAnimator i0;
    public float i1;
    public final RectF i2;
    public ValueAnimator j0;
    public boolean j1;
    public boolean j2;
    public boolean k0;
    public boolean k1;
    public boolean k2;
    public boolean l0;
    public float l1;
    public boolean l2;
    public boolean m0;
    public float m1;
    public boolean m2;
    public final int n;
    public boolean n0;
    public float n1;
    public float n2;
    public boolean o0;
    public float o1;
    public Bitmap o2;
    public int p0;
    public long p1;
    public long p2;
    public int q0;
    public VelocityTracker q1;
    public float q2;
    public final int r;
    public boolean r0;
    public boolean r1;
    public wx5 r2;
    public final boolean s;
    public boolean s0;
    public final ox5 s1;
    public float s2;
    public boolean t0;
    public long t1;
    public int t2;
    public boolean u0;
    public float u1;
    public ValueAnimator u2;
    public boolean v0;
    public Bitmap v1;
    public ValueAnimator v2;
    public final View w;
    public long w0;
    public long w1;
    public boolean w2;
    public final ux5 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final rw9 y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, yx5 yx5Var, wie wieVar, boolean z) {
        super(context);
        this.n = b6f.w0;
        this.O = new int[2];
        this.P = new Matrix();
        byte b = 9;
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        final byte b2 = 1;
        this.N0 = new kx5(this, b2);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new ox5(this, b2);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        final byte b3 = 0;
        this.b2 = new ox5(this, b3);
        this.d2 = 1.0f;
        this.f2 = new int[2];
        this.h2 = new RectF();
        this.i2 = new RectF();
        this.n2 = Float.NaN;
        this.q2 = Float.NaN;
        this.w2 = true;
        this.y2 = 1.0f;
        this.z2 = new int[2];
        this.A2 = 1.0f;
        this.B2 = new mk4(this);
        this.H2 = gj7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = yx5Var;
        this.h = wieVar;
        this.r = yx5Var.getClassGuid();
        this.s = yx5Var.C();
        this.w = yx5Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, nqh.e(-1, -1, yv7.D1));
        ux5 ux5Var = new ux5(this, context);
        this.x = ux5Var;
        rw9 rw9Var = new rw9(context);
        this.y = rw9Var;
        sx5 sx5Var = new sx5(b3, context, this);
        this.H = sx5Var;
        rx5 rx5Var = new rx5(b3, context, this);
        rx5Var.setOpaque(false);
        rx5Var.setClickable(true);
        rx5Var.setCameraDistance(nm.M(8000.0f));
        this.I = rx5Var;
        sx5Var.addView(rx5Var, nqh.e(-1, -1, yv7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        tx5 tx5Var = new tx5(this, context, paint, b3);
        this.J = tx5Var;
        tx5Var.setOutlineProvider(new cn0(this, (byte) 6));
        tx5Var.setClipToOutline(true);
        sx5Var.addView(tx5Var, nqh.e(-1, -1, yv7.D1));
        vbf vbfVar = new vbf(context);
        this.c2 = vbfVar;
        vbfVar.setListener(new lx5(this));
        sx5Var.addView(vbfVar, nqh.e(-1, -1, yv7.D1));
        rw9Var.addView(sx5Var, nqh.d(-1, -1.0f, yv7.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        rw9Var.setArcInset(nm.M(32.0f));
        rw9Var.setDayTheme(wieVar == null || !wieVar.a());
        ux5Var.addView(rw9Var, nqh.e(-1, -1, yv7.D1));
        int i = nm.v;
        addView(ux5Var, new FrameLayout.LayoutParams(i, i, 49));
        lbf lbfVar = new lbf(context);
        this.g2 = lbfVar;
        lbfVar.a = new ix3(this, yx5Var, (byte) 12);
        addView(lbfVar, nqh.e(-1, -1, yv7.D1));
        oje ojeVar = new oje(b, context, this);
        this.K = ojeVar;
        ojeVar.setOrientation(0);
        ojeVar.setClipChildren(false);
        ojeVar.setClipToPadding(false);
        addView(ojeVar, nqh.e(-2, 50, 51));
        gp4 gp4Var = new gp4(context);
        this.L = gp4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gp4Var.setScaleType(scaleType);
        gp4Var.setContentDescription(ki6.M0(2131754747, null));
        gp4Var.setOnClickListener(new View.OnClickListener(this) { // from class: ix5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar = sVar.Y0;
                            if (ibfVar != null) {
                                ibfVar.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                break;
                            } else {
                                ew9 ew9Var = sVar.V.l.v;
                                if (ew9Var != null) {
                                    ew9Var.O0 = true;
                                    ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                ox9 ox9Var = sVar.V;
                                ox9Var.getClass();
                                ox9.E();
                                if (!ox9Var.r()) {
                                    if (ox9Var.u != ix9Var2) {
                                        ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                        ox9Var.u = ix9Var2;
                                        int i6 = ox9Var.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = ox9Var.z;
                                            ox9Var.h();
                                            ox9Var.A = z4 && ox9Var.l0 == 3;
                                            ov9 ov9Var = ox9Var.l;
                                            ov9Var.E = ix9Var2;
                                            Handler handler = ov9Var.n;
                                            if (ov9Var.V && handler != null) {
                                                handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                                z2 = true;
                                            }
                                            ox9Var.D = z2;
                                        }
                                        ox9Var.u();
                                        ox9Var.v();
                                    }
                                    mbf mbfVar2 = sVar.T;
                                    mbfVar2.o = mbfVar2.n;
                                    mbfVar2.p += 180.0f;
                                    mbfVar2.q = SystemClock.uptimeMillis();
                                    mbfVar2.invalidateSelf();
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
        gp4 gp4Var2 = new gp4(context);
        this.M = gp4Var2;
        gp4Var2.setScaleType(scaleType);
        final byte b4 = 2;
        gp4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ix5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                byte b42 = b4;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar = sVar.Y0;
                            if (ibfVar != null) {
                                ibfVar.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                break;
                            } else {
                                ew9 ew9Var = sVar.V.l.v;
                                if (ew9Var != null) {
                                    ew9Var.O0 = true;
                                    ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                ox9 ox9Var = sVar.V;
                                ox9Var.getClass();
                                ox9.E();
                                if (!ox9Var.r()) {
                                    if (ox9Var.u != ix9Var2) {
                                        ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                        ox9Var.u = ix9Var2;
                                        int i6 = ox9Var.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = ox9Var.z;
                                            ox9Var.h();
                                            ox9Var.A = z4 && ox9Var.l0 == 3;
                                            ov9 ov9Var = ox9Var.l;
                                            ov9Var.E = ix9Var2;
                                            Handler handler = ov9Var.n;
                                            if (ov9Var.V && handler != null) {
                                                handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                                z2 = true;
                                            }
                                            ox9Var.D = z2;
                                        }
                                        ox9Var.u();
                                        ox9Var.v();
                                    }
                                    mbf mbfVar2 = sVar.T;
                                    mbfVar2.o = mbfVar2.n;
                                    mbfVar2.p += 180.0f;
                                    mbfVar2.q = SystemClock.uptimeMillis();
                                    mbfVar2.invalidateSelf();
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
        gp4Var2.setOnLongClickListener(new ku(this, (byte) 5));
        gp4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: jx5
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
                ea4 ea4Var;
                VelocityTracker velocityTracker;
                byte b5 = b2;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        vbf vbfVar2 = sVar.c2;
                        if (sVar.V == null || sVar.a0 == null) {
                            return false;
                        }
                        if (sVar.Z0 && sVar.c1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.k1) {
                                            VelocityTracker velocityTracker2 = sVar.q1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.j1 && Math.hypot((x - sVar.l1) * width, (y - sVar.m1) * height) > nm.M(8.0f)) {
                                                sVar.j1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.j1) {
                                                float f3 = x + sVar.n1;
                                                float f4 = y + sVar.o1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.e1 = J;
                                                sVar.f1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.k1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.k1) {
                                    sVar.k1 = false;
                                    VelocityTracker velocityTracker3 = sVar.q1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.q1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.j1) {
                                        VelocityTracker velocityTracker4 = sVar.q1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.q1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.e1;
                                        float f6 = (0.12f * yVelocity) + sVar.f1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.g1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = yVelocity;
                                        sVar.j1 = false;
                                        if (b6 != sVar.b1) {
                                            sVar.b1 = b6;
                                            ibf ibfVar = sVar.Y0;
                                            if (ibfVar != null) {
                                                ibfVar.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.q1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.q1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.q1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.e1, y - sVar.f1)) <= 0.22500001f) {
                                    sVar.k1 = true;
                                    sVar.j1 = false;
                                    sVar.l1 = x;
                                    sVar.m1 = y;
                                    sVar.n1 = sVar.e1 - x;
                                    sVar.o1 = sVar.f1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.q1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.q1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !vbfVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.i0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.G0 = false;
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = -1;
                                    int i2 = sVar.a0.a;
                                    if (i2 == 5) {
                                        ImageView imageView = sVar.N;
                                        ox9 ox9Var = sVar.V;
                                        if (ox9Var != null && i2 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            ox9.E();
                                            if (ox9Var.l0 == 5 && (ea4Var = ox9Var.e0) != null) {
                                                ea4Var.R(!z5 ? 0.0f : f);
                                            }
                                            daf dafVar = sVar.d0;
                                            if (dafVar != null) {
                                                dafVar.u = sVar.m0;
                                            }
                                            imageView.animate().cancel();
                                            vs8.t(imageView.animate(), sVar.m0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.a0.a()) {
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.C0 = hypot2;
                                    sVar.G0 = hypot2 > 0.0f;
                                    sVar.D0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.G0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.E0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.F0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.C0;
                                        hx9 hx9Var = sVar.b0;
                                        float f7 = hx9Var == null ? f : hx9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.D0 = r4;
                                        sVar.V.G(r4);
                                        if (!sVar.Z0) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.D0) + f2;
                                            vbfVar2.removeCallbacks(vbfVar2.N);
                                            vbfVar2.n = max2;
                                            if (!vbfVar2.w) {
                                                vbfVar2.setShown(true);
                                            }
                                            vbfVar2.x = true;
                                            vbfVar2.removeCallbacks(vbfVar2.M);
                                            vbfVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.G0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.E0 || pointerId == sVar.F0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.G0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.k1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.J2 = motionEvent.getRawY();
                            sVar.K2 = sVar.H2;
                            return false;
                        }
                        if (!sVar.G2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i3 = Utilities.i(((sVar.J2 - motionEvent.getRawY()) / nm.M(138.0f)) + sVar.K2, 1.0f, 0.1f);
                            sVar.H2 = i3;
                            int round = Math.round(10.0f * i3);
                            if (round != sVar.L2) {
                                sVar.L2 = round;
                                try {
                                    sVar.M.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.I0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i3);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            qx5 qx5Var = sVar.F2;
                            if (qx5Var != null) {
                                qx5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            gj7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        ojeVar.addView(gp4Var2, nqh.o(50, 50));
        ojeVar.addView(gp4Var, nqh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        cxh.b(gp4Var2, 0.08f, 1.4f);
        cxh.b(gp4Var, 0.08f, 1.4f);
        ibf ibfVar = new ibf();
        this.Y0 = ibfVar;
        ibfVar.s = nm.M(22.0f);
        if (wieVar != null && wieVar.a()) {
            ibfVar.i = -3092272;
            ibfVar.j = -13853712;
            ibfVar.invalidateSelf();
        }
        u51 u51Var = new u51(context, (byte) 3);
        this.X0 = u51Var;
        u51Var.setScaleType(scaleType);
        u51Var.setImageDrawable(ibfVar);
        u51Var.setContentDescription("Dual camera");
        L(false, false);
        u51Var.setOnClickListener(new View.OnClickListener(this) { // from class: ix5
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                nx9 nx9Var;
                int i2;
                nx9 nx9Var2;
                byte b42 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b42) {
                    case 0:
                        if (sVar.V != null && (nx9Var = sVar.a0) != null && nx9Var.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                rx5 rx5Var2 = sVar.I;
                                int width = rx5Var2.getWidth();
                                int height = rx5Var2.getHeight();
                                if (width > 0 && height > 0 && rx5Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = rx5Var2.getBitmap(i3, i4);
                                        if (bitmap != null) {
                                            float f = i3;
                                            int max = Math.max(0, Math.round((sVar.e1 - 0.22320001f) * f));
                                            float f2 = i4;
                                            int max2 = Math.max(0, Math.round((sVar.f1 - 0.22320001f) * f2));
                                            int min = Math.min(i3, Math.round((sVar.e1 + 0.22320001f) * f));
                                            int min2 = Math.min(i4, Math.round((sVar.f1 + 0.22320001f) * f2));
                                            int i5 = min - max;
                                            if (i5 < 4 || (i2 = min2 - max2) < 4) {
                                                bitmap.recycle();
                                            } else {
                                                Bitmap bitmap2 = sVar.v1;
                                                if (bitmap2 != null) {
                                                    bitmap2.recycle();
                                                }
                                                sVar.v1 = Bitmap.createBitmap(bitmap, max, max2, i5, i2);
                                                bitmap.recycle();
                                                sVar.D1.set(0.0f, 0.0f, sVar.v1.getWidth(), sVar.v1.getHeight());
                                                sVar.x1 = ((max + min) / 2.0f) / f;
                                                sVar.y1 = ((max2 + min2) / 2.0f) / f2;
                                                sVar.z1 = (i5 / 2.0f) / f;
                                                sVar.A1 = sVar.L1;
                                                sVar.B1 = sVar.M1;
                                                sVar.C1 = sVar.N1;
                                                Paint paint2 = sVar.G1;
                                                Bitmap bitmap3 = sVar.v1;
                                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                                paint2.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                                                sVar.w1 = AnimationUtils.currentAnimationTimeMillis();
                                                sVar.d1 = 0.0f;
                                                sVar.c1 = 0.0f;
                                                sVar.I();
                                                sx5 sx5Var2 = sVar.H;
                                                if (sx5Var2 != null) {
                                                    sx5Var2.invalidate();
                                                }
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        sVar.v1 = null;
                                    }
                                }
                            }
                            if (!sVar.Z0 && sVar.a1) {
                                sVar.U();
                            }
                            sVar.W();
                            ibf ibfVar2 = sVar.Y0;
                            if (ibfVar2 != null) {
                                ibfVar2.a(sVar.Z0);
                            }
                            try {
                                sVar.X0.performHapticFeedback(3);
                            } catch (Exception unused2) {
                            }
                            sVar.T();
                            break;
                        }
                        break;
                    case 1:
                        if (sVar.V != null && (nx9Var2 = sVar.a0) != null && sVar.b0 != null && nx9Var2.a() && !sVar.s0) {
                            ix9 ix9Var = sVar.b0.a;
                            ix9 ix9Var2 = ix9.a;
                            if (ix9Var == ix9Var2) {
                                ix9Var2 = ix9.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mbf mbfVar = sVar.T;
                                mbfVar.o = mbfVar.n;
                                mbfVar.p += 180.0f;
                                mbfVar.q = SystemClock.uptimeMillis();
                                mbfVar.invalidateSelf();
                                break;
                            } else {
                                ew9 ew9Var = sVar.V.l.v;
                                if (ew9Var != null) {
                                    ew9Var.O0 = true;
                                    ew9Var.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                ox9 ox9Var = sVar.V;
                                ox9Var.getClass();
                                ox9.E();
                                if (!ox9Var.r()) {
                                    if (ox9Var.u != ix9Var2) {
                                        ox9Var.o.b("camera facing requested: " + ox9Var.u + " -> " + ix9Var2 + ", state=" + g59.B(ox9Var.l0));
                                        ox9Var.u = ix9Var2;
                                        int i6 = ox9Var.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = ox9Var.z;
                                            ox9Var.h();
                                            ox9Var.A = z4 && ox9Var.l0 == 3;
                                            ov9 ov9Var = ox9Var.l;
                                            ov9Var.E = ix9Var2;
                                            Handler handler = ov9Var.n;
                                            if (ov9Var.V && handler != null) {
                                                handler.post(new or9(ov9Var, ix9Var2, (byte) 8));
                                                z2 = true;
                                            }
                                            ox9Var.D = z2;
                                        }
                                        ox9Var.u();
                                        ox9Var.v();
                                    }
                                    mbf mbfVar2 = sVar.T;
                                    mbfVar2.o = mbfVar2.n;
                                    mbfVar2.p += 180.0f;
                                    mbfVar2.q = SystemClock.uptimeMillis();
                                    mbfVar2.invalidateSelf();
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
        ojeVar.addView(u51Var, nqh.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        cxh.b(u51Var, 0.08f, 1.4f);
        pbf pbfVar = new pbf(context);
        this.R1 = pbfVar;
        if (wieVar != null && wieVar.a()) {
            pbfVar.w = -3092272;
            pbfVar.x = -855310;
        }
        int i2 = gj7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        pbfVar.setSelected(i2);
        pbfVar.setListener(new bf3((Object) this, (byte) 14));
        addView(pbfVar, nqh.e(yv7.v2, 50, 51));
        mbf mbfVar = new mbf(1);
        this.T = mbfVar;
        mbfVar.t = true;
        gp4Var.setImageDrawable(mbfVar);
        mbf mbfVar2 = new mbf(0);
        this.U = mbfVar2;
        mbfVar2.a(true, false);
        gp4Var2.setImageDrawable(mbfVar2);
        c0();
        if (z && wieVar != null && !wieVar.a()) {
            gp4Var.setInvert(0.75f);
            gp4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, nqh.e(48, 48, 17));
        rx5Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: jx5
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
                ea4 ea4Var;
                VelocityTracker velocityTracker;
                byte b5 = b3;
                s sVar = this.b;
                switch (b5) {
                    case 0:
                        vbf vbfVar2 = sVar.c2;
                        if (sVar.V == null || sVar.a0 == null) {
                            return false;
                        }
                        if (sVar.Z0 && sVar.c1 >= 0.95f && view2.getWidth() != 0) {
                            float width = view2.getWidth();
                            float height = view2.getHeight();
                            float x = motionEvent.getX() / width;
                            float y = motionEvent.getY() / height;
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked == 2) {
                                        if (sVar.k1) {
                                            VelocityTracker velocityTracker2 = sVar.q1;
                                            if (velocityTracker2 != null) {
                                                velocityTracker2.addMovement(motionEvent);
                                            }
                                            if (!sVar.j1 && Math.hypot((x - sVar.l1) * width, (y - sVar.m1) * height) > nm.M(8.0f)) {
                                                sVar.j1 = true;
                                                sVar.T();
                                            }
                                            if (sVar.j1) {
                                                float f3 = x + sVar.n1;
                                                float f4 = y + sVar.o1;
                                                float J = s.J(f3, 0.19800001f, 0.802f);
                                                float J2 = s.J(f4, 0.1872f, 0.7912f);
                                                sVar.e1 = J;
                                                sVar.f1 = J2;
                                                sVar.I();
                                            }
                                            f = 1.0f;
                                            z2 = true;
                                        }
                                        f = 1.0f;
                                    } else if (actionMasked != 3) {
                                        z2 = sVar.k1;
                                        f = 1.0f;
                                    }
                                }
                                if (sVar.k1) {
                                    sVar.k1 = false;
                                    VelocityTracker velocityTracker3 = sVar.q1;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.addMovement(motionEvent);
                                        sVar.q1.computeCurrentVelocity(1000);
                                    }
                                    if (sVar.j1) {
                                        VelocityTracker velocityTracker4 = sVar.q1;
                                        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() / width : 0.0f;
                                        VelocityTracker velocityTracker5 = sVar.q1;
                                        float yVelocity = velocityTracker5 != null ? velocityTracker5.getYVelocity() / height : 0.0f;
                                        float f5 = (xVelocity * 0.12f) + sVar.e1;
                                        float f6 = (0.12f * yVelocity) + sVar.f1;
                                        boolean z3 = f5 >= 0.5f;
                                        boolean z4 = f6 >= 0.5f;
                                        byte b6 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
                                        f = 1.0f;
                                        float hypot = (float) Math.hypot(xVelocity, yVelocity);
                                        if (hypot > 1.2f) {
                                            xVelocity = (xVelocity * 1.2f) / hypot;
                                        }
                                        sVar.g1 = xVelocity;
                                        if (hypot > 1.2f) {
                                            yVelocity = (yVelocity * 1.2f) / hypot;
                                        }
                                        sVar.h1 = yVelocity;
                                        sVar.j1 = false;
                                        if (b6 != sVar.b1) {
                                            sVar.b1 = b6;
                                            ibf ibfVar2 = sVar.Y0;
                                            if (ibfVar2 != null) {
                                                ibfVar2.b(b6);
                                            }
                                        }
                                        view2.performHapticFeedback(3);
                                    } else {
                                        f = 1.0f;
                                        if (motionEvent.getActionMasked() == 1) {
                                            sVar.U();
                                            view2.performHapticFeedback(3);
                                        }
                                        velocityTracker = sVar.q1;
                                        if (velocityTracker != null) {
                                            velocityTracker.recycle();
                                            sVar.q1 = null;
                                        }
                                        sVar.T();
                                        z2 = true;
                                    }
                                    velocityTracker = sVar.q1;
                                    if (velocityTracker != null) {
                                    }
                                    sVar.T();
                                    z2 = true;
                                }
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                                if (((float) Math.hypot(x - sVar.e1, y - sVar.f1)) <= 0.22500001f) {
                                    sVar.k1 = true;
                                    sVar.j1 = false;
                                    sVar.l1 = x;
                                    sVar.m1 = y;
                                    sVar.n1 = sVar.e1 - x;
                                    sVar.o1 = sVar.f1 - y;
                                    motionEvent.getEventTime();
                                    VelocityTracker velocityTracker6 = sVar.q1;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    sVar.q1 = obtain;
                                    obtain.addMovement(motionEvent);
                                    z2 = true;
                                }
                            }
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !vbfVar2.d(motionEvent))) {
                                if (motionEvent.getActionMasked() != 0) {
                                    ValueAnimator valueAnimator = sVar.i0;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    sVar.G0 = false;
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = -1;
                                    int i22 = sVar.a0.a;
                                    if (i22 == 5) {
                                        ImageView imageView2 = sVar.N;
                                        ox9 ox9Var = sVar.V;
                                        if (ox9Var != null && i22 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            ox9.E();
                                            if (ox9Var.l0 == 5 && (ea4Var = ox9Var.e0) != null) {
                                                ea4Var.R(!z5 ? 0.0f : f);
                                            }
                                            daf dafVar = sVar.d0;
                                            if (dafVar != null) {
                                                dafVar.u = sVar.m0;
                                            }
                                            imageView2.animate().cancel();
                                            vs8.t(imageView2.animate(), sVar.m0 ? f : 0.0f, 180L);
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 5 && motionEvent.getPointerCount() == 2 && sVar.a0.a()) {
                                    sVar.E0 = motionEvent.getPointerId(0);
                                    sVar.F0 = motionEvent.getPointerId(1);
                                    float hypot2 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                    sVar.C0 = hypot2;
                                    sVar.G0 = hypot2 > 0.0f;
                                    sVar.D0 = 0.0f;
                                } else if (motionEvent.getActionMasked() == 2 && sVar.G0) {
                                    int findPointerIndex = motionEvent.findPointerIndex(sVar.E0);
                                    int findPointerIndex2 = motionEvent.findPointerIndex(sVar.F0);
                                    if (findPointerIndex < 0 || findPointerIndex2 < 0) {
                                        sVar.s();
                                    } else {
                                        float hypot3 = ((float) Math.hypot(motionEvent.getX(findPointerIndex2) - motionEvent.getX(findPointerIndex), motionEvent.getY(findPointerIndex2) - motionEvent.getY(findPointerIndex))) / sVar.C0;
                                        hx9 hx9Var = sVar.b0;
                                        float f7 = hx9Var == null ? f : hx9Var.d;
                                        float max = (Math.max(0.0f, hypot3 - f) / 1.5f) + f;
                                        if (f7 <= f) {
                                            f2 = f;
                                        } else {
                                            f2 = f;
                                            r4 = Math.max(0.0f, Math.min(f2, (max - f) / (f7 - f)));
                                        }
                                        sVar.D0 = r4;
                                        sVar.V.G(r4);
                                        if (!sVar.Z0) {
                                            float max2 = ((Math.max(1.01f, f7) - f2) * sVar.D0) + f2;
                                            vbfVar2.removeCallbacks(vbfVar2.N);
                                            vbfVar2.n = max2;
                                            if (!vbfVar2.w) {
                                                vbfVar2.setShown(true);
                                            }
                                            vbfVar2.x = true;
                                            vbfVar2.removeCallbacks(vbfVar2.M);
                                            vbfVar2.invalidate();
                                        }
                                    }
                                } else if (motionEvent.getActionMasked() == 6 && sVar.G0) {
                                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                                    if (pointerId == sVar.E0 || pointerId == sVar.F0) {
                                        sVar.s();
                                    }
                                } else if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && sVar.G0) {
                                    sVar.s();
                                }
                            }
                            return true;
                        }
                        f = 1.0f;
                        sVar.k1 = false;
                        z2 = false;
                        if (!z2) {
                            if (motionEvent.getActionMasked() != 0) {
                            }
                        }
                        return true;
                    default:
                        if (motionEvent.getActionMasked() == 0) {
                            sVar.J2 = motionEvent.getRawY();
                            sVar.K2 = sVar.H2;
                            return false;
                        }
                        if (!sVar.G2) {
                            return false;
                        }
                        if (motionEvent.getActionMasked() == 2) {
                            float i3 = Utilities.i(((sVar.J2 - motionEvent.getRawY()) / nm.M(138.0f)) + sVar.K2, 1.0f, 0.1f);
                            sVar.H2 = i3;
                            int round = Math.round(10.0f * i3);
                            if (round != sVar.L2) {
                                sVar.L2 = round;
                                try {
                                    sVar.M.performHapticFeedback(4);
                                } catch (Exception unused) {
                                }
                            }
                            Activity parentActivity = sVar.f.getParentActivity();
                            if (parentActivity != null && !Float.isNaN(sVar.I0)) {
                                WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
                                attributes.screenBrightness = Math.max(0.1f, i3);
                                parentActivity.getWindow().setAttributes(attributes);
                            }
                            qx5 qx5Var = sVar.F2;
                            if (qx5Var != null) {
                                qx5Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            gj7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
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
        if (this.w0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.w0);
    }

    private long getCurrentDurationMs() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var == null || (nx9Var = this.a0) == null) {
            return 0L;
        }
        return nx9Var.a == 3 ? ox9Var.o() : nx9Var.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.q2;
            if (z) {
                if (Float.isNaN(f)) {
                    this.q2 = attributes.preferredRefreshRate;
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
                attributes.preferredRefreshRate = this.q2;
                this.q2 = Float.NaN;
            }
            parentActivity.getWindow().setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        if (z == this.L0) {
            return;
        }
        this.L0 = z;
        this.K0 = 0L;
        kx5 kx5Var = this.N0;
        if (z) {
            dj2.e().a(30, kx5Var);
        } else {
            dj2.e().h(kx5Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = nm.X(getContext());
        }
        if (parentActivity != null) {
            WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
            float f = this.I0;
            if (!z) {
                if (Float.isNaN(f)) {
                    return;
                }
                float f2 = this.I0;
                this.I0 = Float.NaN;
                t(0.0f, attributes.screenBrightness, f2);
                return;
            }
            if (Float.isNaN(f)) {
                this.I0 = attributes.screenBrightness;
            }
            float f3 = attributes.screenBrightness;
            if (f3 < 0.0f) {
                f3 = 0.5f;
            }
            t(1.0f, f3, Math.max(0.1f, this.H2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShapeMorphByView(boolean z) {
        sx5 sx5Var = this.H;
        if (this.O1 != z) {
            this.O1 = z;
            if (z) {
                ox9 ox9Var = this.V;
                if (ox9Var != null) {
                    ov9 ov9Var = ox9Var.l;
                    ov9Var.u1 = true;
                    ew9 ew9Var = ov9Var.v;
                    if (ew9Var != null) {
                        ew9Var.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                ox9 ox9Var2 = this.V;
                if (ox9Var2 != null) {
                    ov9 ov9Var2 = ox9Var2.l;
                    ov9Var2.u1 = false;
                    ew9 ew9Var2 = ov9Var2.v;
                    if (ew9Var2 != null) {
                        ew9Var2.a2 = false;
                    }
                }
                if (sx5Var != null) {
                    sx5Var.postInvalidateDelayed(166L);
                }
            }
            if (sx5Var != null) {
                sx5Var.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        tx5 tx5Var;
        boolean z = (this.Y1 == null) != (fArr == null);
        this.Y1 = fArr;
        if (z && (tx5Var = this.J) != null) {
            tx5Var.invalidateOutline();
        }
        sx5 sx5Var = this.H;
        if (sx5Var != null) {
            sx5Var.invalidate();
        }
        lbf lbfVar = this.g2;
        if (lbfVar != null) {
            lbfVar.setShape(fArr);
        }
        rw9 rw9Var = this.y;
        if (rw9Var != null) {
            rw9Var.setShapeRadii(fArr);
        }
        vbf vbfVar = this.c2;
        if (vbfVar != null) {
            vbfVar.setShape(fArr);
        }
    }

    public final boolean A() {
        ox9 ox9Var;
        if (this.e0 == null || !this.f0 || (ox9Var = this.V) == null) {
            return false;
        }
        ox9.E();
        int i = ox9Var.l0;
        new nx9(i, ox9Var.N, ox9Var.O, ox9Var.t, ox9Var.E, ox9Var.D, ox9Var.z);
        return i == 7;
    }

    public final void B() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            tg4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = nm.M(24.0f) + nm.m;
        int M2 = i2 - nm.M(250.0f);
        yx5 yx5Var = this.f;
        int[] iArr = this.S;
        boolean U = yx5Var.U(iArr);
        int i4 = 0;
        if (U) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (nm.M(44.0f) * 1.5f))) - nm.M(20.0f);
            int M4 = (i6 - iArr[1]) - (nm.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (nm.M(44.0f) / 2);
            i4 = M4;
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M5 = M2 - nm.M(16.0f);
        int max = Math.max(nm.M(160.0f), Math.min(nm.M(370.0f), Math.min(i - nm.M(32.0f), M5 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M5 - max));
        if (U) {
            int M6 = (i4 - nm.M(16.0f)) - M;
            int min2 = Math.min(h50.z(32.0f, i, nm.M(370.0f)), Math.min(((i3 - nm.M(16.0f)) << 1) - i, M6));
            if (min2 > max) {
                min = vs8.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        nx9 nx9Var;
        if (this.Q0 || (nx9Var = this.a0) == null || nx9Var.a != 5) {
            return;
        }
        if (z) {
            this.R0 = true;
        } else {
            this.S0 = true;
        }
        if (this.R0 && this.S0) {
            this.Q0 = true;
            this.H.invalidate();
        }
    }

    public final void E() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var == null || (nx9Var = this.a0) == null) {
            return;
        }
        int i = nx9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (ox9Var.y()) {
                H(2);
            }
        } else if (nx9Var.e) {
            ox9Var.w();
        }
    }

    public final void F() {
        nx9 nx9Var;
        if (this.V == null || (nx9Var = this.a0) == null || nx9Var.a != 3) {
            return;
        }
        H(2);
        this.V.x();
    }

    public final void G() {
        yx5 yx5Var = this.f;
        int[] iArr = this.S;
        boolean U = yx5Var.U(iArr);
        pbf pbfVar = this.R1;
        oje ojeVar = this.K;
        if (!U) {
            ojeVar.setTranslationX(nm.M(16.0f) - nm.M(3.0f));
            ojeVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - nm.M(87.0f));
            pbfVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - nm.M(25.0f);
        int M2 = nm.M(16.0f);
        float M3 = M2 - nm.M(3.0f);
        this.S1 = M3;
        ojeVar.setTranslationX(M3 + (pbfVar.h ? -(nm.M(160.0f) - nm.M(44.0f)) : 0));
        ojeVar.setTranslationY(M);
        int M4 = (i - iArr[0]) - nm.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < ojeVar.getChildCount(); i4++) {
            if (ojeVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(nm.M(12.0f), ((M4 - M2) - (nm.M(44.0f) * i5)) / Math.max(1, i5));
        pbfVar.setTranslationX(nm.M(3.0f) + ((M4 - max) - pbfVar.getLayoutParams().width));
        pbfVar.setTranslationY(ojeVar.getTranslationY());
        for (int i6 = 1; i6 < ojeVar.getChildCount(); i6++) {
            View childAt = ojeVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - nm.M(6.0f)) {
                layoutParams.leftMargin = max - nm.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        yv7.f(this.n).k(yv7.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = lwh.b(0.3f, b);
            float c = lwh.c(0.3f, b);
            float z = rh4.z(this.e1, b2, max, b2);
            float z2 = rh4.z(this.f1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z3 = max > 0.001f || this.i1 > 0.001f;
            if (z3 && !this.H1) {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                sx5 sx5Var = this.H;
                if (sx5Var != null) {
                    sx5Var.postInvalidateDelayed(166L);
                }
            }
            this.H1 = z3;
            ox9 ox9Var = this.V;
            float f2 = this.i1;
            ew9 ew9Var = ox9Var.l.v;
            if (ew9Var != null) {
                ew9Var.m0 = z;
                ew9Var.n0 = z2;
                ew9Var.o0 = f;
                ew9Var.p0 = 1.0f;
                ew9Var.q0 = f2;
                ew9Var.l0 = z3;
                if (z3 && (z != ew9Var.V1 || z2 != ew9Var.W1 || f != ew9Var.X1)) {
                    ew9Var.Y1 = SystemClock.uptimeMillis() + 120;
                }
                ew9Var.V1 = z;
                ew9Var.W1 = z2;
                ew9Var.X1 = f;
                Handler handler = ew9Var.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || ew9Var.Y1 > SystemClock.uptimeMillis()) && !ew9Var.D1)) {
                    ew9Var.D1 = true;
                    handler.post(ew9Var.K1);
                }
            }
            ox9 ox9Var2 = this.V;
            ox9Var2.m.b = (this.Z0 ? 1 : 0) | (this.a1 ? 2 : 0);
            this.V.m.c = this.b1;
            ox9 ox9Var3 = this.V;
            boolean z4 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            ox9Var3.m.e = f3;
            ox9Var3.m.f = f4;
            ox9Var3.m.d = z4;
            this.L1 = z;
            this.M1 = z2;
            this.N1 = f;
            sx5 sx5Var2 = this.H;
            if (sx5Var2 != null) {
                sx5Var2.invalidate();
            }
        }
    }

    public final void K(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.V == null || this.a0 == null) {
            return;
        }
        if (i == 3) {
            F();
            return;
        }
        if ((i == 1 || i == 4) && this.e0 == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                yv7.f(this.n).k(yv7.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.a0.a == 3) {
                H(5);
            }
            this.e0 = new vx5(i2, i3, j, j2, z);
            this.x2 = true;
            this.w2 = false;
            this.c2.setShown(false);
            oje ojeVar = this.K;
            ojeVar.animate().cancel();
            for (int i4 = 0; i4 < ojeVar.getChildCount(); i4++) {
                View childAt = ojeVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(h63.h).start();
            }
            pbf pbfVar = this.R1;
            pbfVar.setOpen(false);
            pbfVar.animate().cancel();
            ViewPropertyAnimator duration = pbfVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            h63 h63Var = h63.h;
            duration.setInterpolator(h63Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(h63Var);
            ofFloat.start();
            r();
        }
    }

    public final void L(boolean z, boolean z2) {
        boolean z3 = false;
        int i = (this.s || y()) ? 8 : 0;
        u51 u51Var = this.X0;
        u51Var.setVisibility(i);
        u51Var.setEnabled(z);
        u51Var.setClickable(z);
        u51Var.animate().cancel();
        if (this.w2 && this.A2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            u51Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(h63.g).start();
            return;
        }
        u51Var.setAlpha(f);
        u51Var.setScaleX(f2);
        u51Var.setScaleY(f2);
    }

    public final void M(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.A2 != f) {
            this.A2 = f;
            if (this.w2) {
                oje ojeVar = this.K;
                int childCount = ojeVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = ojeVar.getChildAt(i);
                    childAt.animate().cancel();
                    u51 u51Var = this.X0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != u51Var || u51Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? S2 : h63.h).start();
                    } else {
                        childAt.setAlpha(((childAt != u51Var || u51Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                pbf pbfVar = this.R1;
                if (pbfVar.getVisibility() == 0) {
                    pbfVar.animate().cancel();
                    if (z2) {
                        pbfVar.animate().alpha(ojeVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? h63.g : h63.h).start();
                    } else {
                        pbfVar.setAlpha(ojeVar.getAlpha() * f);
                    }
                }
            }
        }
    }

    public final boolean N() {
        return !this.Z0 && this.c1 <= 0.001f;
    }

    public final void O() {
        setDisplayRate(true);
        g0(true);
        if (this.V != null) {
            if (!this.I1) {
                return;
            }
            this.J1++;
            lbf lbfVar = this.g2;
            if (lbfVar != null) {
                lbfVar.Q = false;
                lbfVar.S = null;
                lbfVar.W = null;
                lbfVar.a0 = null;
                lbfVar.b();
                lbfVar.setVisibility(8);
            }
            AnimatorSet animatorSet = this.h0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.h0.cancel();
            }
            v();
            if (this.V != null) {
                return;
            }
        }
        this.I1 = false;
        this.p0 = 0;
        this.k2 = false;
        this.n2 = Float.NaN;
        setVisibility(0);
        this.y.getPaint().setAlpha(yv7.d4);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        tx5 tx5Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                tx5Var.setImageBitmap(bitmap);
            } else {
                tx5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.r0 = true;
            tx5Var.animate().cancel();
            tx5Var.setAlpha(1.0f);
            tx5Var.invalidate();
        }
        this.c0 = new gfe(this.n, this.s);
        this.W = (mx9) kfg.b.a();
        gx9 gx9Var = new gx9(getContext(), this.I);
        gx9Var.c = og4.B(4);
        gx9Var.d = (ix9) kfg.g.a();
        gx9Var.e = this.W;
        gx9Var.h = kfg.e.a();
        gx9Var.f = (jx9) kfg.c.a();
        gx9Var.g = (kx9) kfg.d.a();
        gx9Var.i = kfg.f.a();
        boolean z = this.s;
        gx9Var.j = z;
        gx9Var.k = !z;
        mk4 mk4Var = this.B2;
        gx9Var.l = mk4Var;
        gfe gfeVar = this.c0;
        gx9Var.m = gfeVar;
        gx9Var.n = new lx5(this);
        if (gx9Var.d == null) {
            vce.b("Initial camera is required");
            return;
        }
        if (gx9Var.e == null) {
            vce.b("Output resolution is required");
            return;
        }
        if (gx9Var.h <= 0) {
            vce.b("Video bitrate is required");
            return;
        }
        if (gx9Var.f == null) {
            vce.b("Camera resolution is required");
            return;
        }
        if (gx9Var.g == null) {
            vce.b("Frame rate is required");
            return;
        }
        if (mk4Var == null) {
            vce.b("Session listener is required");
            return;
        }
        if (gfeVar == null) {
            vce.b("Output listener is required");
            return;
        }
        this.V = new ox9(gx9Var);
        MediaController.x().W(true);
        ox9 ox9Var = this.V;
        ox9Var.getClass();
        ox9.E();
        zx4 zx4Var = ox9.n0;
        if (zx4Var != null) {
            zx4Var.run();
        }
        if (ox9Var.l0 == 1) {
            try {
                ox9Var.o.b("start requested");
                ox9Var.e(true);
                ox9Var.F(2);
                ox9Var.l.a0(ox9Var.c0, 0L, ox9Var.u);
            } catch (Exception e) {
                ox9Var.l(e);
            }
        }
        this.x.setRotation(0.0f);
        this.x.setTranslationZ(0.0f);
        this.x.setTranslationX(0.0f);
        this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        ibf ibfVar = this.Y0;
        this.Z0 = false;
        this.a1 = false;
        this.i1 = 0.0f;
        this.d1 = 0.0f;
        this.c1 = 0.0f;
        this.t1 = 0L;
        Bitmap bitmap2 = this.v1;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.v1 = null;
            this.G1.setShader(null);
        }
        this.R2 = -1;
        this.b1 = (byte) 0;
        this.e1 = lwh.b(0.44f, 0);
        this.f1 = lwh.c(0.44f, 0);
        this.h1 = 0.0f;
        this.g1 = 0.0f;
        this.k1 = false;
        this.j1 = false;
        if (ibfVar != null) {
            ibfVar.a(false);
            ibfVar.b(0);
        }
        if (this.X0 != null) {
            L(false, false);
        }
        this.d2 = 1.0f;
        this.c2.setShown(false);
        this.c2.setRatio(1.0f);
        if (this.s) {
            this.T1 = 0;
        }
        this.V.m.a = this.T1;
        this.R1.setVisibility(this.s ? 8 : 0);
        this.R1.setOpen(false);
        this.R1.setSelected(this.T1);
        this.R1.animate().cancel();
        this.R1.setAlpha(1.0f);
        this.R1.setScaleX(1.0f);
        this.R1.setScaleY(1.0f);
        this.O1 = false;
        this.P1 = 0L;
        int i = this.T1;
        if (i != 0) {
            float[] fArr = rx9.c[i];
            float[] fArr2 = this.U1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.V1, 0.0f);
            this.X1 = true;
            ox9 ox9Var2 = this.V;
            float[] fArr3 = (float[]) fArr.clone();
            ov9 ov9Var = ox9Var2.l;
            ov9Var.t1 = fArr3;
            ew9 ew9Var = ov9Var.v;
            if (ew9Var != null) {
                ew9Var.j0 = fArr3;
            }
            setShownShape((float[]) fArr.clone());
            setShapeMorphByView(N());
        } else {
            setShownShape(null);
            Arrays.fill(this.U1, 1.0f);
            Arrays.fill(this.V1, 0.0f);
            this.X1 = true;
        }
        G();
        this.w2 = true;
        this.x2 = false;
        for (int i2 = 0; i2 < this.K.getChildCount(); i2++) {
            View childAt = this.K.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            childAt.setTranslationX(0.0f);
            childAt.setTranslationY(0.0f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(yv7.d4);
            }
        }
        this.A2 = 1.0f;
        M(false, false);
        Q(true);
    }

    public final void Q(boolean z) {
        float f;
        float f2;
        byte b = 1;
        byte b2 = 0;
        if (z || !this.l2) {
            xx5 xx5Var = this.a;
            if (xx5Var != null) {
                ((qm1) xx5Var).b.Md.a(z, true);
            }
        } else {
            postDelayed(new nx5(this, this.J1, b2), 260L);
        }
        AnimatorSet animatorSet = this.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.h0.cancel();
        }
        MediaController.x().n0(z);
        if (R(z)) {
            return;
        }
        ux5 ux5Var = this.x;
        if (z && !this.o0) {
            ux5Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.z0) <= 300) ? 0.0f : nm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new mx5(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        oje ojeVar = this.K;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, fArr), ObjectAnimator.ofFloat(ux5Var, (Property<ux5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ux5Var, (Property<ux5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ux5Var, (Property<ux5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ux5Var, (Property<ux5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.N, (Property<ImageView, Float>) property, (this.m0 && z) ? 1.0f : 0.0f), ofFloat);
        this.h0.setDuration(180L);
        this.h0.setInterpolator(new DecelerateInterpolator());
        ValueAnimator valueAnimator = this.u2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z) {
            ValueAnimator valueAnimator2 = this.v2;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.y2 = 1.0f;
            rw9 rw9Var = this.y;
            rw9Var.setArcFade(1.0f);
            rw9Var.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat2;
            ofFloat2.addUpdateListener(new mx5(this, b2));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(h63.h);
            this.u2.start();
            setTranslationX(0.0f);
        } else {
            this.h0.addListener(new px5(this, b));
        }
        this.h0.start();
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
        lbf lbfVar;
        int i;
        char c2;
        lbf lbfVar2;
        Bitmap bitmap;
        boolean z3;
        View view2;
        int i2;
        int i3;
        Bitmap bitmap2;
        lbf lbfVar3;
        View rootView;
        boolean z4;
        oje ojeVar = this.K;
        ux5 ux5Var = this.x;
        if (z && (getMeasuredWidth() == 0 || this.J0 == 0 || (!this.k2 && getMeasuredWidth() != 0 && (C(getMeasuredWidth(), getMeasuredHeight()) != this.J0 || this.W0 - nm.M(32.0f) != ((FrameLayout.LayoutParams) ux5Var.getLayoutParams()).topMargin)))) {
            this.k2 = true;
            this.j2 = true;
            ux5Var.setAlpha(0.0f);
            ojeVar.setAlpha(0.0f);
            this.o0 = true;
            requestLayout();
            return true;
        }
        this.j2 = false;
        if (getMeasuredWidth() == 0 || this.J0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.J0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) ux5Var.getLayoutParams()).topMargin + nm.M(32.0f) + this.A0;
        float f = this.J0;
        RectF rectF = this.h2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.y0;
        ImageView imageView = this.N;
        View view3 = this.w;
        lbf lbfVar4 = this.g2;
        yx5 yx5Var = this.f;
        int[] iArr = this.S;
        if (z) {
            c = 1;
            z2 = 0;
            view = view3;
            lbfVar = lbfVar4;
        } else {
            try {
                bitmap = this.o2;
                this.o2 = null;
            } catch (Throwable unused) {
                lbfVar2 = lbfVar4;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                lbfVar2 = lbfVar4;
            } else {
                lbfVar2 = lbfVar4;
                try {
                    if (SystemClock.uptimeMillis() - this.p2 > 150) {
                        bitmap.recycle();
                    }
                    if (bitmap == null) {
                        bitmap = this.I.getBitmap(Math.min(this.J0, nm.M(240.0f)), Math.min(this.J0, nm.M(240.0f)));
                    }
                } catch (Throwable unused2) {
                }
                if (bitmap != null) {
                    try {
                        bitmap3 = p(bitmap);
                    } catch (Throwable unused3) {
                    }
                    boolean z5 = this.m2;
                    this.m2 = false;
                    if (!this.l2 || z5) {
                        if (bitmap3 != null) {
                            int[] iArr2 = this.z2;
                            if (yx5Var.D(iArr2)) {
                                this.l2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (yx5Var.P()) {
                                    RectF rectF2 = new RectF();
                                    if (!X() && this.Z0 && this.c1 > 0.95f && bitmap != null) {
                                        if (!bitmap3.isMutable()) {
                                            try {
                                                bitmap3 = bitmap3.copy(Bitmap.Config.ARGB_8888, true);
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        float f2 = this.L1;
                                        float f3 = this.M1;
                                        float f4 = this.N1;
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
                                            jbf jbfVar = new jbf(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            nx5 nx5Var = new nx5(this, this.J1, b);
                                            lbfVar3 = lbfVar2;
                                            lbfVar3.Q = false;
                                            lbfVar3.b();
                                            lbfVar3.W = jbfVar;
                                            lbfVar3.a0 = nx5Var;
                                            rootView = lbfVar3.getRootView();
                                            if (rootView != null || rootView == lbfVar3) {
                                                z4 = false;
                                                lbfVar3.setVisibility(0);
                                                lbfVar3.invalidate();
                                            } else {
                                                lbfVar3.c0 = rootView;
                                                oc1 oc1Var = new oc1(lbfVar3, rootView, (byte) 5);
                                                lbfVar3.b0 = oc1Var;
                                                z4 = false;
                                                oc1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(lbfVar3.b0);
                                                lbfVar3.setVisibility(8);
                                                lbfVar3.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                lbfVar3.f0 = bitmap2;
                                                lbfVar3.g0.set(rectF2);
                                                lbfVar3.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.o0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            ux5Var.animate().cancel();
                                            ux5Var.setAlpha(0.0f);
                                            ojeVar.animate().alpha(0.0f).setDuration(160L).start();
                                            this.R1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                            imageView.setAlpha(0.0f);
                                            return true;
                                        }
                                    }
                                    view2 = view3;
                                    i2 = i5;
                                    i3 = i4;
                                    bitmap2 = null;
                                    byte b2 = 1;
                                    jbf jbfVar2 = new jbf(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    nx5 nx5Var2 = new nx5(this, this.J1, b2);
                                    lbfVar3 = lbfVar2;
                                    lbfVar3.Q = false;
                                    lbfVar3.b();
                                    lbfVar3.W = jbfVar2;
                                    lbfVar3.a0 = nx5Var2;
                                    rootView = lbfVar3.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    lbfVar3.setVisibility(0);
                                    lbfVar3.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.o0 = z4;
                                    if (view2 != null) {
                                    }
                                    ux5Var.animate().cancel();
                                    ux5Var.setAlpha(0.0f);
                                    ojeVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.R1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                lbfVar = lbfVar2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        lbfVar = lbfVar2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        lbfVar = lbfVar2;
                    }
                    this.l2 = z3;
                    z2 = z3;
                }
                bitmap = null;
                boolean z52 = this.m2;
                this.m2 = false;
                if (this.l2) {
                }
                if (bitmap3 != null) {
                }
                c = 1;
                view = view3;
                lbfVar = lbfVar2;
                z3 = false;
                this.l2 = z3;
                z2 = z3;
            }
            bitmap = null;
            if (bitmap == null) {
            }
            if (bitmap != null) {
            }
            bitmap = null;
            boolean z522 = this.m2;
            this.m2 = false;
            if (this.l2) {
            }
            if (bitmap3 != null) {
            }
            c = 1;
            view = view3;
            lbfVar = lbfVar2;
            z3 = false;
            this.l2 = z3;
            z2 = z3;
        }
        if (!yx5Var.U(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M2 = nm.M(12.0f) + (i6 - iArr[z2]);
        float M3 = nm.M(97.0f) + (i7 - iArr[c]);
        float M4 = nm.M(20.0f);
        float f10 = M2 - M4;
        float f11 = M3 - M4;
        float f12 = M2 + M4;
        float f13 = M3 + M4;
        RectF rectF3 = this.i2;
        rectF3.set(f10, f11, f12, f13);
        this.o0 = z;
        if (view != null) {
            view.invalidate();
        }
        ux5Var.animate().cancel();
        ux5Var.setScaleX(1.0f);
        ux5Var.setScaleY(1.0f);
        ux5Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        ux5Var.setAlpha(0.0f);
        int i8 = this.J1;
        float f14 = (z && this.r0) ? 0.15686275f : 0.0f;
        oi oiVar = new oi((Object) this, i8, (byte) 9);
        RectF rectF4 = lbfVar.r;
        RectF rectF5 = lbfVar.s;
        if (z || !lbfVar.Q || !lbfVar.P || lbfVar.O == null) {
            lbfVar.x = false;
            lbfVar.w = z ? 0.5f : 0.32f;
            lbfVar.K = z ? 0.0f : 1.0f;
            lbfVar.L = z ? 1.0f : 0.0f;
            lbfVar.M = 0.0f;
            lbfVar.N = 0.0f;
            lbfVar.P = z;
            lbfVar.S = oiVar;
            lbfVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = lbfVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = lbfVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = lbfVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                lbfVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            lbfVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(lbfVar.O);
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
                matrix.postTranslate(h50.c(bitmap3.getWidth(), max3, f15, 2.0f), h50.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = lbfVar.b;
            if (fArr != null) {
                rx9.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (lbfVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (lbfVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = lbfVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            lbfVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            lbfVar.R = SystemClock.uptimeMillis();
            i = 1;
            lbfVar.Q = true;
            c2 = 0;
            lbfVar.setVisibility(0);
            lbfVar.invalidate();
        } else {
            lbfVar.P = false;
            lbfVar.S = oiVar;
            lbfVar.x = true;
            lbfVar.y = lbfVar.K;
            lbfVar.H = lbfVar.L;
            lbfVar.I = lbfVar.M;
            lbfVar.J = Math.max(lbfVar.N, 0.0f);
            lbfVar.w = ((lbf.a(lbfVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            lbfVar.R = SystemClock.uptimeMillis() - 8;
            lbfVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.h0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ojeVar, (Property<oje, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.m0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.h0.setStartDelay(z ? 120L : 0L);
        this.h0.setDuration(z ? 260L : 180L);
        this.h0.setInterpolator(h63.h);
        this.h0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < ojeVar.getChildCount(); i9++) {
            View childAt = ojeVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((ojeVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(h63.k).start();
        }
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.y2 = 1.0f;
        rw9 rw9Var = this.y;
        rw9Var.setArcFade(1.0f);
        rw9Var.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.u2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.u2 = ofFloat3;
        ofFloat3.addUpdateListener(new mx5(this, (byte) 4));
        this.u2.setStartDelay(420L);
        this.u2.setDuration(380L);
        this.u2.setInterpolator(h63.h);
        this.u2.start();
        return true;
    }

    public final void S() {
        if (this.H0) {
            this.H0 = false;
            yv7.e().k(yv7.m1, 512);
        }
    }

    public final void T() {
        this.p1 = 0L;
        if (this.r1) {
            return;
        }
        this.r1 = true;
        postOnAnimation(this.s1);
    }

    public final void U() {
        boolean z = this.a1;
        this.a1 = !z;
        ox9 ox9Var = this.V;
        if (ox9Var != null) {
            hx9 hx9Var = this.b0;
            ix9 ix9Var = null;
            ix9 ix9Var2 = hx9Var != null ? hx9Var.b : null;
            if (!z && ix9Var2 != null && ix9Var2 == (ix9Var = ix9.a)) {
                ix9Var = ix9.b;
            }
            ox9.E();
            if (ox9Var.B != ix9Var) {
                ox9Var.B = ix9Var;
                if (ox9Var.v != null) {
                    ox9Var.I();
                    ox9Var.u();
                    if (ox9Var.z && ox9Var.l0 == 3 && !ox9Var.D) {
                        if (ox9Var.m0 == 1) {
                            ox9Var.z = false;
                        }
                        ox9Var.a();
                        ox9Var.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        ox9 ox9Var2 = this.V;
        if (ox9Var2 != null) {
            float f = this.u1;
            float f2 = this.a1 ? 1.0f : 0.0f;
            ew9 ew9Var = ox9Var2.l.v;
            if (ew9Var != null) {
                ew9Var.N1 = f;
                ew9Var.O1 = f2;
                ew9Var.M1 = currentAnimationTimeMillis;
                Handler handler = ew9Var.E;
                if (handler != null && !ew9Var.D1) {
                    ew9Var.D1 = true;
                    handler.post(ew9Var.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        sx5 sx5Var = this.H;
        if (sx5Var != null) {
            ox9 ox9Var = this.V;
            int i = ((ox9Var == null || !ox9Var.q()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.R2) {
                this.R2 = i;
                sx5Var.invalidate();
            }
        }
    }

    public final void W() {
        if (this.W1) {
            return;
        }
        setShapeMorphByView(this.Y1 != null && N());
    }

    public final boolean X() {
        nx9 nx9Var = this.a0;
        if (nx9Var == null) {
            return false;
        }
        int i = nx9Var.a;
        if (i == 5 && this.Q0) {
            return true;
        }
        if (this.O0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void Y() {
        nx9 nx9Var;
        ox9 ox9Var = this.V;
        if (ox9Var == null || (nx9Var = this.a0) == null || this.b0 == null) {
            return;
        }
        boolean z = !nx9Var.g;
        ox9.E();
        if (ox9Var.l0 != 3 || ox9Var.D || ox9Var.m0 == 1) {
            return;
        }
        ox9Var.z = z;
        ox9Var.a();
        ox9Var.v();
        c0();
    }

    public final void Z() {
        nx9 nx9Var;
        int min;
        Bitmap bitmap;
        ox9 ox9Var;
        rs1 rs1Var;
        ox9 ox9Var2 = this.V;
        if (ox9Var2 == null || (nx9Var = this.a0) == null) {
            return;
        }
        int i = nx9Var.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (ox9Var2.y()) {
                H(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.I.isAvailable()) {
                try {
                    min = Math.min(this.I.getWidth(), nm.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.I.getBitmap(min, min);
                    ox9Var = this.V;
                    ox9Var.getClass();
                    ox9.E();
                    if (ox9Var.l0 == 5 || ox9Var.T - ox9Var.S >= ox9Var.t) {
                    }
                    ox9Var.Y++;
                    ox9Var.I = false;
                    ox9Var.o.b("resume requested: trim=" + ox9Var.S + ".." + ox9Var.T + ", sourceDurationMs=" + ox9Var.N);
                    ox9Var.B();
                    ox9Var.F(6);
                    ox9Var.j.execute(new gh7((Object) ox9Var, ox9Var.s(), (Object) ox9Var.c0, (Object) ox9Var.b0, (Object) ox9Var.d0, (byte) 18));
                    if (bitmap != null) {
                        this.J.animate().cancel();
                        this.J.setImageBitmap(bitmap);
                        this.J.setAlpha(1.0f);
                        this.P0 = true;
                    }
                    this.d0 = null;
                    this.l0 = false;
                    this.O0 = true;
                    yv7.f(this.n).k(yv7.r2, new Object[0]);
                    a(true);
                    long j = this.a0.b;
                    ay5 ay5Var = this.c;
                    if (ay5Var == null || (rs1Var = ((yr1) ay5Var).a.e0) == null || !rs1Var.b2) {
                        return;
                    }
                    rs1Var.a2 = j;
                    h02 h02Var = rs1Var.c1;
                    if (h02Var != null && h02Var.r) {
                        h02Var.h = j;
                        h02Var.invalidate();
                    }
                    d02 d02Var = rs1Var.d2;
                    if (d02Var != null && d02Var.f) {
                        if (!d02Var.e) {
                            long j2 = d02Var.h;
                            if (j2 >= 0) {
                                if (!d02Var.c) {
                                    d02Var.a = d02.a(Math.max(0L, j - j2));
                                }
                                d02Var.invalidate();
                            }
                        }
                        d02Var.h = j;
                        d02Var.a = 1.0f;
                        d02Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = rs1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = rs1Var.U7;
                    if (nVar == null || !nVar.d) {
                        return;
                    }
                    nVar.invalidate();
                    return;
                }
            }
            bitmap = null;
            ox9Var = this.V;
            ox9Var.getClass();
            ox9.E();
            if (ox9Var.l0 == 5) {
            }
        }
    }

    public final void a0() {
        hx9 hx9Var;
        nx9 nx9Var = this.a0;
        boolean z = false;
        boolean z2 = (nx9Var == null || !nx9Var.a() || this.s0) ? false : true;
        this.L.setEnabled(z2);
        if (z2 && (hx9Var = this.b0) != null && hx9Var.c != 1) {
            z = true;
        }
        this.M.setEnabled(z);
        c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        ox9 ox9Var;
        boolean z;
        if (this.X0 == null || (ox9Var = this.V) == null) {
            return;
        }
        if (!this.s) {
            ov9 ov9Var = ox9Var.l;
            if (ov9Var.n0 && !ov9Var.m0) {
                ov9 ov9Var2 = ox9Var.l;
                if (ov9Var2.s1 > ov9Var2.e) {
                    z = true;
                    if (z != this.X0.isEnabled()) {
                        if (!z && this.X0.getVisibility() == 0 && y()) {
                            L(false, false);
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        this.Z0 = false;
                        ibf ibfVar = this.Y0;
                        if (ibfVar != null) {
                            ibfVar.a(false);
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
        if (z != this.X0.isEnabled()) {
        }
    }

    public final void c0() {
        nx9 nx9Var = this.a0;
        boolean z = nx9Var != null && nx9Var.g;
        boolean z2 = this.C2 > 0.5f;
        gp4 gp4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                gp4Var.setForeground(new qd(this));
            }
            ValueAnimator valueAnimator = this.D2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C2, z ? 1.0f : 0.0f);
            this.D2 = ofFloat;
            ofFloat.addUpdateListener(new mx5(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(h63.h);
            this.D2.start();
        }
        mbf mbfVar = this.U;
        mbfVar.a(!z, true);
        if (gp4Var.getDrawable() != mbfVar) {
            gp4Var.setImageDrawable(mbfVar);
        }
    }

    public final void d0() {
        rs1 rs1Var;
        nx9 nx9Var = this.a0;
        if (nx9Var != null) {
            long j = nx9Var.d;
            if (nx9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + nx9Var.b) - nx9Var.c);
                this.z0 = min;
                this.y.setProgress(min / j);
                if (this.A2 < 1.0f && this.f.A()) {
                    M(true, true);
                }
                ay5 ay5Var = this.c;
                if (ay5Var == null || (rs1Var = ((yr1) ay5Var).a.e0) == null || !rs1Var.b2) {
                    return;
                }
                rs1Var.a2 = min;
                h02 h02Var = rs1Var.c1;
                if (h02Var != null && h02Var.r) {
                    h02Var.h = min;
                    h02Var.invalidate();
                }
                d02 d02Var = rs1Var.d2;
                if (d02Var != null && d02Var.f) {
                    if (!d02Var.e) {
                        long j2 = d02Var.h;
                        if (j2 >= 0) {
                            if (!d02Var.c) {
                                d02Var.a = d02.a(Math.max(0L, min - j2));
                            }
                            d02Var.invalidate();
                        }
                    }
                    d02Var.h = min;
                    d02Var.a = 1.0f;
                    d02Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = rs1Var.c2;
                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                    slideTextView.invalidate();
                }
                n nVar = rs1Var.U7;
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
            pbf pbfVar = this.R1;
            if (pbfVar.h) {
                Rect rect = this.V0;
                pbfVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (pbfVar.getParent() == this ? 0 : ((View) pbfVar.getParent()).getLeft())), (int) (motionEvent.getY() - (pbfVar.getParent() == this ? 0 : ((View) pbfVar.getParent()).getTop())))) {
                    pbfVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    oje ojeVar = this.K;
                    if (ojeVar != null && ojeVar.getVisibility() == 0 && ojeVar.getAlpha() > 0.01f) {
                        float left = (x - ojeVar.getLeft()) - ojeVar.getTranslationX();
                        float top = (y - ojeVar.getTop()) - ojeVar.getTranslationY();
                        for (int i = 0; i < ojeVar.getChildCount(); i++) {
                            View childAt = ojeVar.getChildAt(i);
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
                    this.U0 = true;
                    return true;
                }
            }
        }
        if (!this.U0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.U0 = false;
        return true;
    }

    public final void e0(int i) {
        oje ojeVar;
        ox9 ox9Var;
        Bitmap bitmap;
        boolean z = i == 1 || i == 2 || i == 3;
        if (this.x2 || z == this.w2) {
            return;
        }
        this.w2 = z;
        if (!z) {
            this.c2.setShown(false);
        }
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.u2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        float f = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.y2, z ? 1.0f : 0.0f);
        this.v2 = ofFloat;
        ofFloat.addUpdateListener(new mx5(this, (byte) 5));
        this.v2.setDuration(z ? 320L : 240L);
        this.v2.setInterpolator(h63.h);
        this.v2.start();
        yx5 yx5Var = this.f;
        if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
            try {
                yx5Var.v(Bitmap.createScaledBitmap(this.y0, nm.M(64.0f), nm.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (ox9Var = this.V) != null) {
            ArrayList n = ox9Var.n(Math.max(1L, getCurrentDurationMs()));
            if (!n.isEmpty()) {
                yx5Var.b0(n);
            }
        }
        float f2 = z ? this.A2 : 0.0f;
        int i2 = 0;
        while (true) {
            ojeVar = this.K;
            long j = 200;
            if (i2 >= ojeVar.getChildCount()) {
                break;
            }
            View childAt = ojeVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(yv7.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            u51 u51Var = this.X0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != u51Var || u51Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(h63.h).start();
            i2++;
            f = 0.0f;
        }
        pbf pbfVar = this.R1;
        if (pbfVar.getVisibility() == 0) {
            pbfVar.setOpen(false);
            pbfVar.animate().cancel();
            pbfVar.animate().alpha(z ? ojeVar.getAlpha() * this.A2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(h63.h).start();
        }
    }

    public final void f0() {
        this.x.setTranslationY(this.B0 + this.A0);
    }

    public final void g0(boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            if (z != (this.r2 != null)) {
                Activity parentActivity = this.f.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = nm.X(getContext());
                }
                if (parentActivity != null) {
                    if (!z) {
                        kj0.p(parentActivity.getWindow(), this.r2);
                        this.r2 = null;
                    } else {
                        this.s2 = 0.0f;
                        this.t2 = 0;
                        this.r2 = kj0.q(parentActivity.getWindow(), new en3(this, (byte) 21));
                    }
                }
            }
        }
    }

    @Override // cy5
    public View getButtonsLayout() {
        return this.K;
    }

    @Override // cy5
    public zx5 getCameraContainer() {
        return this.x;
    }

    @Override // cy5
    public RectF getCameraRect() {
        rx5 rx5Var = this.I;
        int[] iArr = this.O;
        rx5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], rx5Var.getWidth() + r2, rx5Var.getHeight() + iArr[1]);
    }

    @Override // cy5
    public View getMuteImageView() {
        return this.N;
    }

    @Override // cy5
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override // cy5
    public TextureView getTextureView() {
        return this.I;
    }

    public final void i(float f) {
        ValueAnimator valueAnimator = this.N2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.I2, f);
        this.N2 = ofFloat;
        ofFloat.addUpdateListener(new mx5(this, (byte) 1));
        this.N2.setDuration(f > 0.0f ? 380L : 300L);
        this.N2.setInterpolator(f > 0.0f ? h63.k : h63.h);
        this.N2.start();
    }

    public final void j() {
        nx9 nx9Var;
        daf dafVar;
        if (this.V == null || (nx9Var = this.a0) == null || (dafVar = this.d0) == null) {
            return;
        }
        long j = nx9Var.b;
        long max = Math.max(0L, dafVar.a);
        long j2 = this.d0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        ox9 ox9Var = this.V;
        ox9Var.getClass();
        ox9.E();
        if (ox9Var.l0 == 5) {
            long max2 = Math.max(0L, Math.min(ox9Var.N, max));
            long max3 = Math.max(max2, Math.min(ox9Var.N, j));
            if (max3 - max2 >= Math.min(800L, ox9Var.N)) {
                ox9Var.S = max2;
                ox9Var.T = max3;
                ea4 ea4Var = ox9Var.e0;
                if (ea4Var != null) {
                    ea4Var.l1(max2);
                }
                ox9Var.d.getClass();
                ox9Var.v();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        rx5 rx5Var = this.I;
        if (rx5Var.getWidth() > 0 && rx5Var.getHeight() > 0) {
            Matrix matrix = this.P;
            rx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / rx5Var.getWidth();
                float height = bitmap.getHeight() / rx5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.R);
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
        ox9 ox9Var = this.V;
        if (ox9Var == null || !ox9Var.b()) {
            return;
        }
        this.I1 = true;
        this.l2 = z2;
        boolean z3 = z && !z2;
        this.m2 = z3;
        this.n2 = z3 ? Math.min(0.0f, this.f.g()) : Float.NaN;
        this.e0 = null;
        H(z ? 0 : 6);
        gfe gfeVar = this.c0;
        if (gfeVar != null) {
            gfeVar.d(true);
        }
        this.c0 = null;
        MediaController.x().W(false);
        Q(false);
    }

    public final void m() {
        if (this.s0 || this.j0 != null) {
            this.x0++;
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.j0.cancel();
                this.j0 = null;
            }
            this.s0 = false;
            this.t0 = false;
            this.u0 = false;
            this.v0 = false;
        }
    }

    public final void n(float f, int i) {
        nx9 nx9Var;
        if (this.V == null || (nx9Var = this.a0) == null || nx9Var.a != 5) {
            return;
        }
        j();
        if (i == 0) {
            this.V.z();
            return;
        }
        if (i == 1) {
            this.V.w();
            return;
        }
        if (i == 2) {
            ox9 ox9Var = this.V;
            long j = (long) (f * this.a0.b);
            ox9Var.getClass();
            ox9.E();
            if (ox9Var.l0 != 5 || ox9Var.e0 == null) {
                return;
            }
            long j2 = ox9Var.S;
            ox9Var.e0.l1(Math.max(j2, Math.min(Math.max(j2, ox9Var.T - 1), j)));
            ox9Var.d.getClass();
        }
    }

    public final daf o(File file, long j, c90 c90Var) {
        kx9 kx9Var;
        daf dafVar = new daf();
        dafVar.a = -1L;
        dafVar.b = -1L;
        dafVar.r = j;
        dafVar.q = Math.max(1L, c90Var == null ? file.length() : c90Var.a);
        dafVar.s = true;
        ox9 ox9Var = this.V;
        dafVar.n = (ox9Var == null || (kx9Var = ox9Var.x) == null) ? (byte) 30 : kx9Var.a;
        mx9 mx9Var = this.W;
        short s = mx9Var == null ? (short) 480 : mx9Var.a;
        dafVar.h = s;
        dafVar.k = s;
        dafVar.i = s;
        dafVar.l = s;
        dafVar.o = file.getAbsolutePath();
        if (c90Var != null) {
            dafVar.x = (p3c) c90Var.b;
            dafVar.y = (k3c) c90Var.c;
            dafVar.z = (byte[]) c90Var.d;
            dafVar.A = (byte[]) c90Var.e;
        }
        return dafVar;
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
        this.O2.layout(0, 0, i3 - i, i4 - i2);
        G();
        if (this.j2) {
            this.j2 = false;
            post(new kx5(this, (byte) 0));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean U = this.f.U(this.S);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.W0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                C = i4;
            } else if (U) {
                this.p0 = C;
                this.q0 = i3;
            }
        }
        int M = nm.M(32.0f);
        ux5 ux5Var = this.x;
        ((FrameLayout.LayoutParams) ux5Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - nm.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            ux5Var.getLayoutParams().width = i5;
            ux5Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nx9 nx9Var;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T0 = (this.V == null || (nx9Var = this.a0) == null || !nx9Var.a() || this.Z0 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            vbf vbfVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                vbfVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked != 1 || (vbfVar.K && vbfVar.L)) {
                vbfVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                vbfVar.d(obtain2);
                obtain2.recycle();
            }
            if (actionMasked == 1 || actionMasked == 3) {
                this.T0 = false;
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
        float[] fArr = this.Y1;
        if (fArr == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Path path = new Path();
        rx9.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = nm.X(getContext());
        if (X != null) {
            X.getWindow().clearFlags(128);
        }
        setRecordingUiFrameClockActive(false);
        m();
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.e2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.V == null || !A()) {
            ox9 ox9Var = this.V;
            if (ox9Var != null) {
                ox9Var.A();
                this.V = null;
            }
        } else {
            this.g0 = true;
            this.V.A();
        }
        gfe gfeVar = this.c0;
        if (gfeVar != null && !this.g0) {
            gfeVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        nx9 nx9Var;
        if (this.e0 == null || this.f0 || this.V == null || (nx9Var = this.a0) == null) {
            return;
        }
        int i = nx9Var.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        ox9 ox9Var = this.V;
        boolean z = this.m0;
        boolean z2 = !z;
        ox9Var.getClass();
        ox9.E();
        int i2 = ox9Var.l0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            ox9Var.o.b("finish requested: state=" + g59.B(ox9Var.l0) + ", includeAudio=" + z2 + ", durationMs=" + ox9Var.o() + ", trim=" + ox9Var.S + ".." + ox9Var.T);
            ox9Var.G = z2;
            if (ox9Var.l0 == 3) {
                ox9Var.N = ox9Var.o();
                ox9Var.F = true;
                ox9Var.h();
                ox9Var.i.removeCallbacks(ox9Var.f0);
                ox9Var.F(7);
                boolean b0 = ox9Var.l.b0();
                ox9Var.J = b0;
                if (!b0) {
                    ox9Var.l(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                ox9Var.C();
                ox9Var.F(7);
                ox9Var.j.execute(new us7(ox9Var, ox9Var.c0, ox9Var.s() || z, ox9Var.d0, z2, ox9Var.s() ? 1 : 2, ox9Var.b0));
            }
            z3 = true;
        }
        this.f0 = z3;
    }

    public final void s() {
        if (this.G0) {
            vbf vbfVar = this.c2;
            tbf tbfVar = vbfVar.M;
            if (vbfVar.x) {
                vbfVar.x = false;
                vbfVar.removeCallbacks(tbfVar);
                vbfVar.postDelayed(tbfVar, 2000L);
                vbfVar.invalidate();
            }
            this.G0 = false;
            this.E0 = -1;
            this.F0 = -1;
            if (this.V == null) {
                return;
            }
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.D0, 0.0f);
            this.i0 = ofFloat;
            ofFloat.setDuration(350L);
            this.i0.addUpdateListener(new mx5(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override // cy5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // cy5
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        oje ojeVar = this.K;
        ojeVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(ojeVar);
        ux5 ux5Var = this.x;
        ux5Var.setAlpha(0.0f);
        ux5Var.setScaleX(0.1f);
        ux5Var.setScaleY(0.1f);
        ux5Var.setTranslationX(0.0f);
        ImageView imageView = this.N;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.y.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void t(float f, float f2, float f3) {
        ValueAnimator valueAnimator = this.Q2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float alpha = this.O2.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q2 = ofFloat;
        ofFloat.addUpdateListener(new gn(this, alpha, f, f3, f2, (byte) 3));
        this.Q2.setDuration(250L);
        this.Q2.setInterpolator(h63.h);
        this.Q2.start();
    }

    public final boolean u() {
        ox9 ox9Var;
        ew9 ew9Var;
        if (this.c1 <= 0.001f && this.i1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.Q1 || !((ox9Var = this.V) == null || (ew9Var = ox9Var.l.v) == null || !ew9Var.J1)) && !this.O1 && uptimeMillis >= this.P1;
    }

    public final void v() {
        q();
        ux5 ux5Var = this.x;
        ux5Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        ux5Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.r0) {
            this.r0 = false;
            tx5 tx5Var = this.J;
            tx5Var.invalidate();
            tx5Var.animate().cancel();
            tx5Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(h63.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.P0) {
            this.P0 = false;
            tx5 tx5Var = this.J;
            tx5Var.animate().cancel();
            if (z) {
                tx5Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(h63.j).start();
            } else {
                tx5Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        if (ov9.G(getContext())) {
            return true;
        }
        ox9 ox9Var = this.V;
        if (ox9Var == null) {
            return false;
        }
        ov9 ov9Var = ox9Var.l;
        int i = ov9Var.s1;
        if (!ov9Var.m0 || ov9Var.o0) {
            return i != 0 && i <= ov9Var.e;
        }
        return true;
    }

    public final boolean z() {
        nx9 nx9Var = this.a0;
        if (nx9Var == null) {
            return false;
        }
        int i = nx9Var.a;
        return i == 4 || i == 5 || i == 6;
    }
}
