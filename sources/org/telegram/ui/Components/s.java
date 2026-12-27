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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s extends q36 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final hk3 B2;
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
    public f36 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final me H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final g36 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final h36 J;
    public int J0;
    public int J1;
    public float J2;
    public final csd K;
    public long K0;
    private final Path K1;
    public float K2;
    public final et4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final et4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final z26 N0;
    public float N1;
    public ValueAnimator N2;
    public final int[] O;
    public boolean O0;
    public boolean O1;
    public final View O2;
    public final Matrix P;
    public boolean P0;
    public long P1;
    public eo0 P2;
    public final float[] Q;
    public boolean Q0;
    public long Q1;
    public ValueAnimator Q2;
    public final Paint R;
    public boolean R0;
    public final ele R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final ble T;
    public boolean T0;
    public int T1;
    public final ble U;
    public boolean U0;
    public final float[] U1;
    public y6a V;
    public final Rect V0;
    public final float[] V1;
    public w6a W;
    public int W0;
    public boolean W1;
    public final x61 X0;
    public boolean X1;
    public final xke Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public x6a a0;
    public boolean a1;
    public long a2;
    public q6a b0;
    public byte b1;
    public final d36 b2;
    public und c0;
    public float c1;
    public final kle c2;
    public sje d0;
    public float d1;
    public float d2;
    public j36 e0;
    public float e1;
    public ValueAnimator e2;
    public final m36 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final ale g2;
    public final krd h;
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
    public k36 r2;
    public final boolean s;
    public boolean s0;
    public final d36 s1;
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
    public final i36 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final z5a y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, m36 m36Var, krd krdVar, boolean z) {
        super(context);
        this.n = mfe.w0;
        final byte b = 2;
        this.O = new int[2];
        this.P = new Matrix();
        this.Q = new float[9];
        this.R = new Paint(3);
        this.S = new int[2];
        this.E0 = -1;
        this.F0 = -1;
        this.I0 = Float.NaN;
        final byte b2 = 1;
        this.N0 = new z26(this, b2);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new d36(this, b2);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        final byte b3 = 0;
        this.b2 = new d36(this, b3);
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
        this.B2 = new hk3((Object) this, (byte) 17);
        this.H2 = kq7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = m36Var;
        this.h = krdVar;
        this.r = m36Var.getClassGuid();
        this.s = m36Var.B();
        this.w = m36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, tzg.e(-1, -1, e38.D1));
        i36 i36Var = new i36(this, context);
        this.x = i36Var;
        z5a z5aVar = new z5a(context);
        this.y = z5aVar;
        me meVar = new me((byte) 28, context, (Object) this);
        this.H = meVar;
        g36 g36Var = new g36(b3, context, this);
        g36Var.setOpaque(false);
        g36Var.setClickable(true);
        g36Var.setCameraDistance(an.M(8000.0f));
        this.I = g36Var;
        meVar.addView(g36Var, tzg.e(-1, -1, e38.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        h36 h36Var = new h36(this, context, paint);
        this.J = h36Var;
        h36Var.setOutlineProvider(new yn0(this, (byte) 6));
        h36Var.setClipToOutline(true);
        meVar.addView(h36Var, tzg.e(-1, -1, e38.D1));
        kle kleVar = new kle(context);
        this.c2 = kleVar;
        kleVar.setListener(new a36(this));
        meVar.addView(kleVar, tzg.e(-1, -1, e38.D1));
        z5aVar.addView(meVar, tzg.d(-1, -1.0f, e38.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        z5aVar.setArcInset(an.M(32.0f));
        z5aVar.setDayTheme(krdVar == null || !krdVar.a());
        i36Var.addView(z5aVar, tzg.e(-1, -1, e38.D1));
        int i = an.v;
        addView(i36Var, new FrameLayout.LayoutParams(i, i, 49));
        ale aleVar = new ale(context);
        this.g2 = aleVar;
        aleVar.a = new j04(this, m36Var, (byte) 12);
        addView(aleVar, tzg.e(-1, -1, e38.D1));
        csd csdVar = new csd((byte) 8, context, this);
        this.K = csdVar;
        csdVar.setOrientation(0);
        csdVar.setClipChildren(false);
        csdVar.setClipToPadding(false);
        addView(csdVar, tzg.e(-2, 50, 51));
        et4 et4Var = new et4(context);
        this.L = et4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        et4Var.setScaleType(scaleType);
        et4Var.setContentDescription(qo6.M0(2131754747, null));
        et4Var.setOnClickListener(new View.OnClickListener(this) { // from class: x26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            xke xkeVar = sVar.Y0;
                            if (xkeVar != null) {
                                xkeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                break;
                            } else {
                                m5a m5aVar = sVar.V.l.v;
                                if (m5aVar != null) {
                                    m5aVar.O0 = true;
                                    m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y6a y6aVar = sVar.V;
                                y6aVar.getClass();
                                y6a.E();
                                if (!y6aVar.r()) {
                                    if (y6aVar.u != r6aVar2) {
                                        y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                        y6aVar.u = r6aVar2;
                                        int i6 = y6aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y6aVar.z;
                                            y6aVar.h();
                                            y6aVar.A = z4 && y6aVar.l0 == 3;
                                            w4a w4aVar = y6aVar.l;
                                            w4aVar.E = r6aVar2;
                                            Handler handler = w4aVar.n;
                                            if (w4aVar.V && handler != null) {
                                                handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                                z2 = true;
                                            }
                                            y6aVar.D = z2;
                                        }
                                        y6aVar.u();
                                        y6aVar.v();
                                    }
                                    ble bleVar2 = sVar.T;
                                    bleVar2.o = bleVar2.n;
                                    bleVar2.p += 180.0f;
                                    bleVar2.q = SystemClock.uptimeMillis();
                                    bleVar2.invalidateSelf();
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
        et4 et4Var2 = new et4(context);
        this.M = et4Var2;
        et4Var2.setScaleType(scaleType);
        et4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: x26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                byte b4 = b;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            xke xkeVar = sVar.Y0;
                            if (xkeVar != null) {
                                xkeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                break;
                            } else {
                                m5a m5aVar = sVar.V.l.v;
                                if (m5aVar != null) {
                                    m5aVar.O0 = true;
                                    m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y6a y6aVar = sVar.V;
                                y6aVar.getClass();
                                y6a.E();
                                if (!y6aVar.r()) {
                                    if (y6aVar.u != r6aVar2) {
                                        y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                        y6aVar.u = r6aVar2;
                                        int i6 = y6aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y6aVar.z;
                                            y6aVar.h();
                                            y6aVar.A = z4 && y6aVar.l0 == 3;
                                            w4a w4aVar = y6aVar.l;
                                            w4aVar.E = r6aVar2;
                                            Handler handler = w4aVar.n;
                                            if (w4aVar.V && handler != null) {
                                                handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                                z2 = true;
                                            }
                                            y6aVar.D = z2;
                                        }
                                        y6aVar.u();
                                        y6aVar.v();
                                    }
                                    ble bleVar2 = sVar.T;
                                    bleVar2.o = bleVar2.n;
                                    bleVar2.p += 180.0f;
                                    bleVar2.q = SystemClock.uptimeMillis();
                                    bleVar2.invalidateSelf();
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
        et4Var2.setOnLongClickListener(new yu(this, (byte) 5));
        et4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: y26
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
                td4 td4Var;
                VelocityTracker velocityTracker;
                byte b4 = b2;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        kle kleVar2 = sVar.c2;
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
                                            if (!sVar.j1 && Math.hypot((x - sVar.l1) * width, (y - sVar.m1) * height) > an.M(8.0f)) {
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
                                        byte b5 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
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
                                        if (b5 != sVar.b1) {
                                            sVar.b1 = b5;
                                            xke xkeVar = sVar.Y0;
                                            if (xkeVar != null) {
                                                xkeVar.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !kleVar2.d(motionEvent))) {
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
                                        y6a y6aVar = sVar.V;
                                        if (y6aVar != null && i2 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            y6a.E();
                                            if (y6aVar.l0 == 5 && (td4Var = y6aVar.e0) != null) {
                                                td4Var.R(!z5 ? 0.0f : f);
                                            }
                                            sje sjeVar = sVar.d0;
                                            if (sjeVar != null) {
                                                sjeVar.u = sVar.m0;
                                            }
                                            imageView.animate().cancel();
                                            g19.t(imageView.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        q6a q6aVar = sVar.b0;
                                        float f7 = q6aVar == null ? f : q6aVar.d;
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
                                            kleVar2.removeCallbacks(kleVar2.N);
                                            kleVar2.n = max2;
                                            if (!kleVar2.w) {
                                                kleVar2.setShown(true);
                                            }
                                            kleVar2.x = true;
                                            kleVar2.removeCallbacks(kleVar2.M);
                                            kleVar2.invalidate();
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
                            float i3 = Utilities.i(((sVar.J2 - motionEvent.getRawY()) / an.M(138.0f)) + sVar.K2, 1.0f, 0.1f);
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
                            f36 f36Var = sVar.F2;
                            if (f36Var != null) {
                                f36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            kq7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        csdVar.addView(et4Var2, tzg.o(50, 50));
        csdVar.addView(et4Var, tzg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        m6h.b(et4Var2, 0.08f, 1.4f);
        m6h.b(et4Var, 0.08f, 1.4f);
        xke xkeVar = new xke();
        this.Y0 = xkeVar;
        xkeVar.s = an.M(22.0f);
        if (krdVar != null && krdVar.a()) {
            xkeVar.i = -3092272;
            xkeVar.j = -13853712;
            xkeVar.invalidateSelf();
        }
        x61 x61Var = new x61(context, (byte) 3);
        this.X0 = x61Var;
        x61Var.setScaleType(scaleType);
        x61Var.setImageDrawable(xkeVar);
        x61Var.setContentDescription("Dual camera");
        L(false, false);
        x61Var.setOnClickListener(new View.OnClickListener(this) { // from class: x26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x6a x6aVar;
                int i2;
                x6a x6aVar2;
                byte b4 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x6aVar = sVar.a0) != null && x6aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                g36 g36Var2 = sVar.I;
                                int width = g36Var2.getWidth();
                                int height = g36Var2.getHeight();
                                if (width > 0 && height > 0 && g36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = g36Var2.getBitmap(i3, i4);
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
                                                me meVar2 = sVar.H;
                                                if (meVar2 != null) {
                                                    meVar2.invalidate();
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
                            xke xkeVar2 = sVar.Y0;
                            if (xkeVar2 != null) {
                                xkeVar2.a(sVar.Z0);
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
                        if (sVar.V != null && (x6aVar2 = sVar.a0) != null && sVar.b0 != null && x6aVar2.a() && !sVar.s0) {
                            r6a r6aVar = sVar.b0.a;
                            r6a r6aVar2 = r6a.a;
                            if (r6aVar == r6aVar2) {
                                r6aVar2 = r6a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                ble bleVar = sVar.T;
                                bleVar.o = bleVar.n;
                                bleVar.p += 180.0f;
                                bleVar.q = SystemClock.uptimeMillis();
                                bleVar.invalidateSelf();
                                break;
                            } else {
                                m5a m5aVar = sVar.V.l.v;
                                if (m5aVar != null) {
                                    m5aVar.O0 = true;
                                    m5aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y6a y6aVar = sVar.V;
                                y6aVar.getClass();
                                y6a.E();
                                if (!y6aVar.r()) {
                                    if (y6aVar.u != r6aVar2) {
                                        y6aVar.o.b("camera facing requested: " + y6aVar.u + " -> " + r6aVar2 + ", state=" + de9.B(y6aVar.l0));
                                        y6aVar.u = r6aVar2;
                                        int i6 = y6aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y6aVar.z;
                                            y6aVar.h();
                                            y6aVar.A = z4 && y6aVar.l0 == 3;
                                            w4a w4aVar = y6aVar.l;
                                            w4aVar.E = r6aVar2;
                                            Handler handler = w4aVar.n;
                                            if (w4aVar.V && handler != null) {
                                                handler.post(new wy9(w4aVar, r6aVar2, (byte) 11));
                                                z2 = true;
                                            }
                                            y6aVar.D = z2;
                                        }
                                        y6aVar.u();
                                        y6aVar.v();
                                    }
                                    ble bleVar2 = sVar.T;
                                    bleVar2.o = bleVar2.n;
                                    bleVar2.p += 180.0f;
                                    bleVar2.q = SystemClock.uptimeMillis();
                                    bleVar2.invalidateSelf();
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
        csdVar.addView(x61Var, tzg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        m6h.b(x61Var, 0.08f, 1.4f);
        ele eleVar = new ele(context);
        this.R1 = eleVar;
        if (krdVar != null && krdVar.a()) {
            eleVar.w = -3092272;
            eleVar.x = -855310;
        }
        int i2 = kq7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        eleVar.setSelected(i2);
        eleVar.setListener(new bl3((Object) this, (byte) 13));
        addView(eleVar, tzg.e(e38.v2, 50, 51));
        ble bleVar = new ble(1);
        this.T = bleVar;
        bleVar.t = true;
        et4Var.setImageDrawable(bleVar);
        ble bleVar2 = new ble(0);
        this.U = bleVar2;
        bleVar2.a(true, false);
        et4Var2.setImageDrawable(bleVar2);
        c0();
        if (z && krdVar != null && !krdVar.a()) {
            et4Var.setInvert(0.75f);
            et4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, tzg.e(48, 48, 17));
        g36Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: y26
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
                td4 td4Var;
                VelocityTracker velocityTracker;
                byte b4 = b3;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        kle kleVar2 = sVar.c2;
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
                                            if (!sVar.j1 && Math.hypot((x - sVar.l1) * width, (y - sVar.m1) * height) > an.M(8.0f)) {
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
                                        byte b5 = z3 ? z4 ? (byte) 1 : (byte) 0 : z4 ? (byte) 2 : (byte) 3;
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
                                        if (b5 != sVar.b1) {
                                            sVar.b1 = b5;
                                            xke xkeVar2 = sVar.Y0;
                                            if (xkeVar2 != null) {
                                                xkeVar2.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !kleVar2.d(motionEvent))) {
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
                                        y6a y6aVar = sVar.V;
                                        if (y6aVar != null && i22 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            y6a.E();
                                            if (y6aVar.l0 == 5 && (td4Var = y6aVar.e0) != null) {
                                                td4Var.R(!z5 ? 0.0f : f);
                                            }
                                            sje sjeVar = sVar.d0;
                                            if (sjeVar != null) {
                                                sjeVar.u = sVar.m0;
                                            }
                                            imageView2.animate().cancel();
                                            g19.t(imageView2.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        q6a q6aVar = sVar.b0;
                                        float f7 = q6aVar == null ? f : q6aVar.d;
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
                                            kleVar2.removeCallbacks(kleVar2.N);
                                            kleVar2.n = max2;
                                            if (!kleVar2.w) {
                                                kleVar2.setShown(true);
                                            }
                                            kleVar2.x = true;
                                            kleVar2.removeCallbacks(kleVar2.M);
                                            kleVar2.invalidate();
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
                            float i3 = Utilities.i(((sVar.J2 - motionEvent.getRawY()) / an.M(138.0f)) + sVar.K2, 1.0f, 0.1f);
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
                            f36 f36Var = sVar.F2;
                            if (f36Var != null) {
                                f36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            kq7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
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
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar == null || (x6aVar = this.a0) == null) {
            return 0L;
        }
        return x6aVar.a == 3 ? y6aVar.o() : x6aVar.b;
    }

    private void setDisplayRate(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = an.X(getContext());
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
        z26 z26Var = this.N0;
        if (z) {
            ql2.e().a(30, z26Var);
        } else {
            ql2.e().h(z26Var);
        }
        a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = an.X(getContext());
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
        me meVar = this.H;
        if (this.O1 != z) {
            this.O1 = z;
            if (z) {
                y6a y6aVar = this.V;
                if (y6aVar != null) {
                    w4a w4aVar = y6aVar.l;
                    w4aVar.u1 = true;
                    m5a m5aVar = w4aVar.v;
                    if (m5aVar != null) {
                        m5aVar.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                y6a y6aVar2 = this.V;
                if (y6aVar2 != null) {
                    w4a w4aVar2 = y6aVar2.l;
                    w4aVar2.u1 = false;
                    m5a m5aVar2 = w4aVar2.v;
                    if (m5aVar2 != null) {
                        m5aVar2.a2 = false;
                    }
                }
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            if (meVar != null) {
                meVar.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShownShape(float[] fArr) {
        h36 h36Var;
        boolean z = (this.Y1 == null) != (fArr == null);
        this.Y1 = fArr;
        if (z && (h36Var = this.J) != null) {
            h36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        ale aleVar = this.g2;
        if (aleVar != null) {
            aleVar.setShape(fArr);
        }
        z5a z5aVar = this.y;
        if (z5aVar != null) {
            z5aVar.setShapeRadii(fArr);
        }
        kle kleVar = this.c2;
        if (kleVar != null) {
            kleVar.setShape(fArr);
        }
    }

    public final boolean A() {
        y6a y6aVar;
        if (this.e0 == null || !this.f0 || (y6aVar = this.V) == null) {
            return false;
        }
        y6a.E();
        int i = y6aVar.l0;
        new x6a(i, y6aVar.N, y6aVar.O, y6aVar.t, y6aVar.E, y6aVar.D, y6aVar.z);
        return i == 7;
    }

    public final void B() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            mk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = an.M(24.0f) + an.m;
        int M2 = i2 - an.M(250.0f);
        m36 m36Var = this.f;
        int[] iArr = this.S;
        boolean T = m36Var.T(iArr);
        int i4 = 0;
        if (T) {
            int i5 = iArr[0];
            int i6 = iArr[1];
            getLocationInWindow(iArr);
            int M3 = ((i6 - iArr[1]) - ((int) (an.M(44.0f) * 1.5f))) - an.M(20.0f);
            int M4 = (i6 - iArr[1]) - (an.M(44.0f) / 2);
            i3 = (i5 - iArr[0]) - (an.M(44.0f) / 2);
            i4 = M4;
            M2 = M3;
        } else {
            i3 = 0;
        }
        int M5 = M2 - an.M(16.0f);
        int max = Math.max(an.M(160.0f), Math.min(an.M(370.0f), Math.min(i - an.M(32.0f), M5 - M)));
        int min = Math.min(Math.max(M, ((int) (i2 * 0.4f)) - (max / 2)), Math.max(M, M5 - max));
        if (T) {
            int M6 = (i4 - an.M(16.0f)) - M;
            int min2 = Math.min(w50.z(32.0f, i, an.M(370.0f)), Math.min(((i3 - an.M(16.0f)) << 1) - i, M6));
            if (min2 > max) {
                min = g19.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        x6a x6aVar;
        if (this.Q0 || (x6aVar = this.a0) == null || x6aVar.a != 5) {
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
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar == null || (x6aVar = this.a0) == null) {
            return;
        }
        int i = x6aVar.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (y6aVar.y()) {
                H(2);
            }
        } else if (x6aVar.e) {
            y6aVar.w();
        }
    }

    public final void F() {
        x6a x6aVar;
        if (this.V == null || (x6aVar = this.a0) == null || x6aVar.a != 3) {
            return;
        }
        H(2);
        this.V.x();
    }

    public final void G() {
        m36 m36Var = this.f;
        int[] iArr = this.S;
        boolean T = m36Var.T(iArr);
        ele eleVar = this.R1;
        csd csdVar = this.K;
        if (!T) {
            csdVar.setTranslationX(an.M(16.0f) - an.M(3.0f));
            csdVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - an.M(87.0f));
            eleVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - an.M(25.0f);
        int M2 = an.M(16.0f);
        float M3 = M2 - an.M(3.0f);
        this.S1 = M3;
        csdVar.setTranslationX(M3 + (eleVar.h ? -(an.M(160.0f) - an.M(44.0f)) : 0));
        csdVar.setTranslationY(M);
        int M4 = (i - iArr[0]) - an.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < csdVar.getChildCount(); i4++) {
            if (csdVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(an.M(12.0f), ((M4 - M2) - (an.M(44.0f) * i5)) / Math.max(1, i5));
        eleVar.setTranslationX(an.M(3.0f) + ((M4 - max) - eleVar.getLayoutParams().width));
        eleVar.setTranslationY(csdVar.getTranslationY());
        for (int i6 = 1; i6 < csdVar.getChildCount(); i6++) {
            View childAt = csdVar.getChildAt(i6);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (layoutParams.leftMargin != max - an.M(6.0f)) {
                layoutParams.leftMargin = max - an.M(6.0f);
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public final void H(int i) {
        if (this.l0 && i == 2) {
            return;
        }
        this.l0 = true;
        e38.f(this.n).k(e38.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = v5h.b(0.3f, b);
            float c = v5h.c(0.3f, b);
            float z = kl4.z(this.e1, b2, max, b2);
            float z2 = kl4.z(this.f1, c, max, c);
            float f = (0.16000001f * max) + 0.02f;
            boolean z3 = max > 0.001f || this.i1 > 0.001f;
            if (z3 && !this.H1) {
                this.Q1 = SystemClock.uptimeMillis() + 150;
                me meVar = this.H;
                if (meVar != null) {
                    meVar.postInvalidateDelayed(166L);
                }
            }
            this.H1 = z3;
            y6a y6aVar = this.V;
            float f2 = this.i1;
            m5a m5aVar = y6aVar.l.v;
            if (m5aVar != null) {
                m5aVar.m0 = z;
                m5aVar.n0 = z2;
                m5aVar.o0 = f;
                m5aVar.p0 = 1.0f;
                m5aVar.q0 = f2;
                m5aVar.l0 = z3;
                if (z3 && (z != m5aVar.V1 || z2 != m5aVar.W1 || f != m5aVar.X1)) {
                    m5aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                m5aVar.V1 = z;
                m5aVar.W1 = z2;
                m5aVar.X1 = f;
                Handler handler = m5aVar.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || m5aVar.Y1 > SystemClock.uptimeMillis()) && !m5aVar.D1)) {
                    m5aVar.D1 = true;
                    handler.post(m5aVar.K1);
                }
            }
            y6a y6aVar2 = this.V;
            y6aVar2.m.b = (this.Z0 ? 1 : 0) | (this.a1 ? 2 : 0);
            this.V.m.c = this.b1;
            y6a y6aVar3 = this.V;
            boolean z4 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            y6aVar3.m.e = f3;
            y6aVar3.m.f = f4;
            y6aVar3.m.d = z4;
            this.L1 = z;
            this.M1 = z2;
            this.N1 = f;
            me meVar2 = this.H;
            if (meVar2 != null) {
                meVar2.invalidate();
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
                e38.f(this.n).k(e38.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.a0.a == 3) {
                H(5);
            }
            this.e0 = new j36(i2, i3, j, j2, z);
            this.x2 = true;
            this.w2 = false;
            this.c2.setShown(false);
            csd csdVar = this.K;
            csdVar.animate().cancel();
            for (int i4 = 0; i4 < csdVar.getChildCount(); i4++) {
                View childAt = csdVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(d93.h).start();
            }
            ele eleVar = this.R1;
            eleVar.setOpen(false);
            eleVar.animate().cancel();
            ViewPropertyAnimator duration = eleVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(csdVar, (Property<csd, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(d93Var);
            ofFloat.start();
            r();
        }
    }

    public final void L(boolean z, boolean z2) {
        boolean z3 = false;
        int i = (this.s || y()) ? 8 : 0;
        x61 x61Var = this.X0;
        x61Var.setVisibility(i);
        x61Var.setEnabled(z);
        x61Var.setClickable(z);
        x61Var.animate().cancel();
        if (this.w2 && this.A2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            x61Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(d93.g).start();
            return;
        }
        x61Var.setAlpha(f);
        x61Var.setScaleX(f2);
        x61Var.setScaleY(f2);
    }

    public final void M(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.A2 != f) {
            this.A2 = f;
            if (this.w2) {
                csd csdVar = this.K;
                int childCount = csdVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = csdVar.getChildAt(i);
                    childAt.animate().cancel();
                    x61 x61Var = this.X0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != x61Var || x61Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? S2 : d93.h).start();
                    } else {
                        childAt.setAlpha(((childAt != x61Var || x61Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                ele eleVar = this.R1;
                if (eleVar.getVisibility() == 0) {
                    eleVar.animate().cancel();
                    if (z2) {
                        eleVar.animate().alpha(csdVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? d93.g : d93.h).start();
                    } else {
                        eleVar.setAlpha(csdVar.getAlpha() * f);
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
            ale aleVar = this.g2;
            if (aleVar != null) {
                aleVar.Q = false;
                aleVar.S = null;
                aleVar.W = null;
                aleVar.a0 = null;
                aleVar.b();
                aleVar.setVisibility(8);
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
        this.y.getPaint().setAlpha(e38.d4);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        h36 h36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                h36Var.setImageBitmap(bitmap);
            } else {
                h36Var.setImageResource(R.drawable.icplaceholder);
            }
            this.r0 = true;
            h36Var.animate().cancel();
            h36Var.setAlpha(1.0f);
            h36Var.invalidate();
        }
        this.c0 = new und(this.n, this.s);
        this.W = (w6a) dpf.b.a();
        p6a p6aVar = new p6a(getContext(), this.I);
        p6aVar.c = hk4.B(4);
        p6aVar.d = (r6a) dpf.g.a();
        p6aVar.e = this.W;
        p6aVar.h = dpf.e.a();
        p6aVar.f = (s6a) dpf.c.a();
        p6aVar.g = (t6a) dpf.d.a();
        p6aVar.i = dpf.f.a();
        boolean z = this.s;
        p6aVar.j = z;
        p6aVar.k = !z;
        hk3 hk3Var = this.B2;
        p6aVar.l = hk3Var;
        und undVar = this.c0;
        p6aVar.m = undVar;
        p6aVar.n = new a36(this);
        if (p6aVar.d == null) {
            dld.b("Initial camera is required");
            return;
        }
        if (p6aVar.e == null) {
            dld.b("Output resolution is required");
            return;
        }
        if (p6aVar.h <= 0) {
            dld.b("Video bitrate is required");
            return;
        }
        if (p6aVar.f == null) {
            dld.b("Camera resolution is required");
            return;
        }
        if (p6aVar.g == null) {
            dld.b("Frame rate is required");
            return;
        }
        if (hk3Var == null) {
            dld.b("Session listener is required");
            return;
        }
        if (undVar == null) {
            dld.b("Output listener is required");
            return;
        }
        this.V = new y6a(p6aVar);
        MediaController.x().W(true);
        y6a y6aVar = this.V;
        y6aVar.getClass();
        y6a.E();
        z15 z15Var = y6a.n0;
        if (z15Var != null) {
            z15Var.run();
        }
        if (y6aVar.l0 == 1) {
            try {
                y6aVar.o.b("start requested");
                y6aVar.e(true);
                y6aVar.F(2);
                y6aVar.l.a0(y6aVar.c0, 0L, y6aVar.u);
            } catch (Exception e) {
                y6aVar.l(e);
            }
        }
        this.x.setRotation(0.0f);
        this.x.setTranslationZ(0.0f);
        this.x.setTranslationX(0.0f);
        this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        xke xkeVar = this.Y0;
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
        this.e1 = v5h.b(0.44f, 0);
        this.f1 = v5h.c(0.44f, 0);
        this.h1 = 0.0f;
        this.g1 = 0.0f;
        this.k1 = false;
        this.j1 = false;
        if (xkeVar != null) {
            xkeVar.a(false);
            xkeVar.b(0);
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
            float[] fArr = b7a.c[i];
            float[] fArr2 = this.U1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.V1, 0.0f);
            this.X1 = true;
            y6a y6aVar2 = this.V;
            float[] fArr3 = (float[]) fArr.clone();
            w4a w4aVar = y6aVar2.l;
            w4aVar.t1 = fArr3;
            m5a m5aVar = w4aVar.v;
            if (m5aVar != null) {
                m5aVar.j0 = fArr3;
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
                ((ImageView) childAt).setImageAlpha(e38.d4);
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
            l36 l36Var = this.a;
            if (l36Var != null) {
                ((bo1) l36Var).b.Md.a(z, true);
            }
        } else {
            postDelayed(new c36(this, this.J1, b2), 260L);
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
        i36 i36Var = this.x;
        if (z && !this.o0) {
            i36Var.setTranslationX(0.0f);
            this.B0 = getMeasuredHeight() * 0.5f;
            f0();
        }
        this.o0 = z;
        View view = this.w;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.z0) <= 300) ? 0.0f : an.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 1.0f;
            f = 0.0f;
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        ofFloat.addUpdateListener(new b36(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        csd csdVar = this.K;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(csdVar, (Property<csd, Float>) property, fArr), ObjectAnimator.ofFloat(i36Var, (Property<i36, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(i36Var, (Property<i36, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(i36Var, (Property<i36, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(i36Var, (Property<i36, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.N, (Property<ImageView, Float>) property, (this.m0 && z) ? 1.0f : 0.0f), ofFloat);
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
            z5a z5aVar = this.y;
            z5aVar.setArcFade(1.0f);
            z5aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat2;
            ofFloat2.addUpdateListener(new b36(this, b2));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(d93.h);
            this.u2.start();
            setTranslationX(0.0f);
        } else {
            this.h0.addListener(new e36(this, b));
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
        ale aleVar;
        int i;
        char c2;
        ale aleVar2;
        Bitmap bitmap;
        boolean z3;
        View view2;
        int i2;
        int i3;
        Bitmap bitmap2;
        ale aleVar3;
        View rootView;
        boolean z4;
        csd csdVar = this.K;
        i36 i36Var = this.x;
        if (z && (getMeasuredWidth() == 0 || this.J0 == 0 || (!this.k2 && getMeasuredWidth() != 0 && (C(getMeasuredWidth(), getMeasuredHeight()) != this.J0 || this.W0 - an.M(32.0f) != ((FrameLayout.LayoutParams) i36Var.getLayoutParams()).topMargin)))) {
            this.k2 = true;
            this.j2 = true;
            i36Var.setAlpha(0.0f);
            csdVar.setAlpha(0.0f);
            this.o0 = true;
            requestLayout();
            return true;
        }
        this.j2 = false;
        if (getMeasuredWidth() == 0 || this.J0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.J0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) i36Var.getLayoutParams()).topMargin + an.M(32.0f) + this.A0;
        float f = this.J0;
        RectF rectF = this.h2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.y0;
        ImageView imageView = this.N;
        View view3 = this.w;
        ale aleVar4 = this.g2;
        m36 m36Var = this.f;
        int[] iArr = this.S;
        if (z) {
            c = 1;
            z2 = 0;
            view = view3;
            aleVar = aleVar4;
        } else {
            try {
                bitmap = this.o2;
                this.o2 = null;
            } catch (Throwable unused) {
                aleVar2 = aleVar4;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                aleVar2 = aleVar4;
            } else {
                aleVar2 = aleVar4;
                try {
                    if (SystemClock.uptimeMillis() - this.p2 > 150) {
                        bitmap.recycle();
                    }
                    if (bitmap == null) {
                        bitmap = this.I.getBitmap(Math.min(this.J0, an.M(240.0f)), Math.min(this.J0, an.M(240.0f)));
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
                            if (m36Var.C(iArr2)) {
                                this.l2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (m36Var.N()) {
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
                                            yke ykeVar = new yke(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            c36 c36Var = new c36(this, this.J1, b);
                                            aleVar3 = aleVar2;
                                            aleVar3.Q = false;
                                            aleVar3.b();
                                            aleVar3.W = ykeVar;
                                            aleVar3.a0 = c36Var;
                                            rootView = aleVar3.getRootView();
                                            if (rootView != null || rootView == aleVar3) {
                                                z4 = false;
                                                aleVar3.setVisibility(0);
                                                aleVar3.invalidate();
                                            } else {
                                                aleVar3.c0 = rootView;
                                                wd1 wd1Var = new wd1(aleVar3, rootView, (byte) 5);
                                                aleVar3.b0 = wd1Var;
                                                z4 = false;
                                                wd1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(aleVar3.b0);
                                                aleVar3.setVisibility(8);
                                                aleVar3.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                aleVar3.f0 = bitmap2;
                                                aleVar3.g0.set(rectF2);
                                                aleVar3.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.o0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            i36Var.animate().cancel();
                                            i36Var.setAlpha(0.0f);
                                            csdVar.animate().alpha(0.0f).setDuration(160L).start();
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
                                    yke ykeVar2 = new yke(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    c36 c36Var2 = new c36(this, this.J1, b2);
                                    aleVar3 = aleVar2;
                                    aleVar3.Q = false;
                                    aleVar3.b();
                                    aleVar3.W = ykeVar2;
                                    aleVar3.a0 = c36Var2;
                                    rootView = aleVar3.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    aleVar3.setVisibility(0);
                                    aleVar3.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.o0 = z4;
                                    if (view2 != null) {
                                    }
                                    i36Var.animate().cancel();
                                    i36Var.setAlpha(0.0f);
                                    csdVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.R1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                aleVar = aleVar2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        aleVar = aleVar2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        aleVar = aleVar2;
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
                aleVar = aleVar2;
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
            aleVar = aleVar2;
            z3 = false;
            this.l2 = z3;
            z2 = z3;
        }
        if (!m36Var.T(iArr)) {
            return z2;
        }
        int i6 = iArr[z2];
        int i7 = iArr[c];
        getLocationInWindow(iArr);
        float M2 = an.M(12.0f) + (i6 - iArr[z2]);
        float M3 = an.M(97.0f) + (i7 - iArr[c]);
        float M4 = an.M(20.0f);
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
        i36Var.animate().cancel();
        i36Var.setScaleX(1.0f);
        i36Var.setScaleY(1.0f);
        i36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        i36Var.setAlpha(0.0f);
        int i8 = this.J1;
        float f14 = (z && this.r0) ? 0.15686275f : 0.0f;
        qi qiVar = new qi((Object) this, i8, (byte) 9);
        RectF rectF4 = aleVar.r;
        RectF rectF5 = aleVar.s;
        if (z || !aleVar.Q || !aleVar.P || aleVar.O == null) {
            aleVar.x = false;
            aleVar.w = z ? 0.5f : 0.32f;
            aleVar.K = z ? 0.0f : 1.0f;
            aleVar.L = z ? 1.0f : 0.0f;
            aleVar.M = 0.0f;
            aleVar.N = 0.0f;
            aleVar.P = z;
            aleVar.S = qiVar;
            aleVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = aleVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = aleVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = aleVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                aleVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            aleVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(aleVar.O);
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
                matrix.postTranslate(w50.c(bitmap3.getWidth(), max3, f15, 2.0f), w50.c(bitmap3.getHeight(), max3, f15, 2.0f));
                bitmapShader.setLocalMatrix(matrix);
                paint3.setShader(bitmapShader);
            }
            Path path2 = new Path();
            float[] fArr = aleVar.b;
            if (fArr != null) {
                b7a.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (aleVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (aleVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = aleVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            aleVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            aleVar.R = SystemClock.uptimeMillis();
            i = 1;
            aleVar.Q = true;
            c2 = 0;
            aleVar.setVisibility(0);
            aleVar.invalidate();
        } else {
            aleVar.P = false;
            aleVar.S = qiVar;
            aleVar.x = true;
            aleVar.y = aleVar.K;
            aleVar.H = aleVar.L;
            aleVar.I = aleVar.M;
            aleVar.J = Math.max(aleVar.N, 0.0f);
            aleVar.w = ((ale.a(aleVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            aleVar.R = SystemClock.uptimeMillis() - 8;
            aleVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.h0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(csdVar, (Property<csd, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.m0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.h0.setStartDelay(z ? 120L : 0L);
        this.h0.setDuration(z ? 260L : 180L);
        this.h0.setInterpolator(d93.h);
        this.h0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < csdVar.getChildCount(); i9++) {
            View childAt = csdVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((csdVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(d93.k).start();
        }
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.y2 = 1.0f;
        z5a z5aVar = this.y;
        z5aVar.setArcFade(1.0f);
        z5aVar.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.u2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.u2 = ofFloat3;
        ofFloat3.addUpdateListener(new b36(this, (byte) 4));
        this.u2.setStartDelay(420L);
        this.u2.setDuration(380L);
        this.u2.setInterpolator(d93.h);
        this.u2.start();
        return true;
    }

    public final void S() {
        if (this.H0) {
            this.H0 = false;
            e38.e().k(e38.m1, 512);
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
        y6a y6aVar = this.V;
        if (y6aVar != null) {
            q6a q6aVar = this.b0;
            r6a r6aVar = null;
            r6a r6aVar2 = q6aVar != null ? q6aVar.b : null;
            if (!z && r6aVar2 != null && r6aVar2 == (r6aVar = r6a.a)) {
                r6aVar = r6a.b;
            }
            y6a.E();
            if (y6aVar.B != r6aVar) {
                y6aVar.B = r6aVar;
                if (y6aVar.v != null) {
                    y6aVar.I();
                    y6aVar.u();
                    if (y6aVar.z && y6aVar.l0 == 3 && !y6aVar.D) {
                        if (y6aVar.m0 == 1) {
                            y6aVar.z = false;
                        }
                        y6aVar.a();
                        y6aVar.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        y6a y6aVar2 = this.V;
        if (y6aVar2 != null) {
            float f = this.u1;
            float f2 = this.a1 ? 1.0f : 0.0f;
            m5a m5aVar = y6aVar2.l.v;
            if (m5aVar != null) {
                m5aVar.N1 = f;
                m5aVar.O1 = f2;
                m5aVar.M1 = currentAnimationTimeMillis;
                Handler handler = m5aVar.E;
                if (handler != null && !m5aVar.D1) {
                    m5aVar.D1 = true;
                    handler.post(m5aVar.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        me meVar = this.H;
        if (meVar != null) {
            y6a y6aVar = this.V;
            int i = ((y6aVar == null || !y6aVar.q()) ? 0 : 1) | (u() ? 2 : 0);
            if (i != this.R2) {
                this.R2 = i;
                meVar.invalidate();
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
        x6a x6aVar = this.a0;
        if (x6aVar == null) {
            return false;
        }
        int i = x6aVar.a;
        if (i == 5 && this.Q0) {
            return true;
        }
        if (this.O0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void Y() {
        x6a x6aVar;
        y6a y6aVar = this.V;
        if (y6aVar == null || (x6aVar = this.a0) == null || this.b0 == null) {
            return;
        }
        boolean z = !x6aVar.g;
        y6a.E();
        if (y6aVar.l0 != 3 || y6aVar.D || y6aVar.m0 == 1) {
            return;
        }
        y6aVar.z = z;
        y6aVar.a();
        y6aVar.v();
        c0();
    }

    public final void Z() {
        x6a x6aVar;
        int min;
        Bitmap bitmap;
        y6a y6aVar;
        eu1 eu1Var;
        y6a y6aVar2 = this.V;
        if (y6aVar2 == null || (x6aVar = this.a0) == null) {
            return;
        }
        int i = x6aVar.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (y6aVar2.y()) {
                H(2);
                return;
            }
            return;
        }
        if (i == 5) {
            if (this.I.isAvailable()) {
                try {
                    min = Math.min(this.I.getWidth(), an.M(240.0f));
                } catch (Throwable unused) {
                }
                if (min > 0) {
                    bitmap = this.I.getBitmap(min, min);
                    y6aVar = this.V;
                    y6aVar.getClass();
                    y6a.E();
                    if (y6aVar.l0 == 5 || y6aVar.T - y6aVar.S >= y6aVar.t) {
                    }
                    y6aVar.Y++;
                    y6aVar.I = false;
                    y6aVar.o.b("resume requested: trim=" + y6aVar.S + ".." + y6aVar.T + ", sourceDurationMs=" + y6aVar.N);
                    y6aVar.B();
                    y6aVar.F(6);
                    y6aVar.j.execute(new io7((Object) y6aVar, y6aVar.s(), (Object) y6aVar.c0, (Object) y6aVar.b0, (Object) y6aVar.d0, (byte) 18));
                    if (bitmap != null) {
                        this.J.animate().cancel();
                        this.J.setImageBitmap(bitmap);
                        this.J.setAlpha(1.0f);
                        this.P0 = true;
                    }
                    this.d0 = null;
                    this.l0 = false;
                    this.O0 = true;
                    e38.f(this.n).k(e38.r2, new Object[0]);
                    a(true);
                    long j = this.a0.b;
                    o36 o36Var = this.c;
                    if (o36Var == null || (eu1Var = ((rx1) ((xv6) o36Var).a).e0) == null || !eu1Var.b2) {
                        return;
                    }
                    eu1Var.a2 = j;
                    c22 c22Var = eu1Var.c1;
                    if (c22Var != null && c22Var.r) {
                        c22Var.h = j;
                        c22Var.invalidate();
                    }
                    y12 y12Var = eu1Var.d2;
                    if (y12Var != null && y12Var.f) {
                        if (!y12Var.e) {
                            long j2 = y12Var.h;
                            if (j2 >= 0) {
                                if (!y12Var.c) {
                                    y12Var.a = y12.a(Math.max(0L, j - j2));
                                }
                                y12Var.invalidate();
                            }
                        }
                        y12Var.h = j;
                        y12Var.a = 1.0f;
                        y12Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = eu1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = eu1Var.U7;
                    if (nVar == null || !nVar.d) {
                        return;
                    }
                    nVar.invalidate();
                    return;
                }
            }
            bitmap = null;
            y6aVar = this.V;
            y6aVar.getClass();
            y6a.E();
            if (y6aVar.l0 == 5) {
            }
        }
    }

    public final void a0() {
        q6a q6aVar;
        x6a x6aVar = this.a0;
        boolean z = false;
        boolean z2 = (x6aVar == null || !x6aVar.a() || this.s0) ? false : true;
        this.L.setEnabled(z2);
        if (z2 && (q6aVar = this.b0) != null && q6aVar.c != 1) {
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
        y6a y6aVar;
        boolean z;
        if (this.X0 == null || (y6aVar = this.V) == null) {
            return;
        }
        if (!this.s) {
            w4a w4aVar = y6aVar.l;
            if (w4aVar.n0 && !w4aVar.m0) {
                w4a w4aVar2 = y6aVar.l;
                if (w4aVar2.s1 > w4aVar2.e) {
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
                        xke xkeVar = this.Y0;
                        if (xkeVar != null) {
                            xkeVar.a(false);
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
        x6a x6aVar = this.a0;
        boolean z = x6aVar != null && x6aVar.g;
        boolean z2 = this.C2 > 0.5f;
        et4 et4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                et4Var.setForeground(new ud(this));
            }
            ValueAnimator valueAnimator = this.D2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C2, z ? 1.0f : 0.0f);
            this.D2 = ofFloat;
            ofFloat.addUpdateListener(new b36(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(d93.h);
            this.D2.start();
        }
        ble bleVar = this.U;
        bleVar.a(!z, true);
        if (et4Var.getDrawable() != bleVar) {
            et4Var.setImageDrawable(bleVar);
        }
    }

    public final void d0() {
        eu1 eu1Var;
        x6a x6aVar = this.a0;
        if (x6aVar != null) {
            long j = x6aVar.d;
            if (x6aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + x6aVar.b) - x6aVar.c);
                this.z0 = min;
                this.y.setProgress(min / j);
                if (this.A2 < 1.0f && this.f.z()) {
                    M(true, true);
                }
                o36 o36Var = this.c;
                if (o36Var == null || (eu1Var = ((rx1) ((xv6) o36Var).a).e0) == null || !eu1Var.b2) {
                    return;
                }
                eu1Var.a2 = min;
                c22 c22Var = eu1Var.c1;
                if (c22Var != null && c22Var.r) {
                    c22Var.h = min;
                    c22Var.invalidate();
                }
                y12 y12Var = eu1Var.d2;
                if (y12Var != null && y12Var.f) {
                    if (!y12Var.e) {
                        long j2 = y12Var.h;
                        if (j2 >= 0) {
                            if (!y12Var.c) {
                                y12Var.a = y12.a(Math.max(0L, min - j2));
                            }
                            y12Var.invalidate();
                        }
                    }
                    y12Var.h = min;
                    y12Var.a = 1.0f;
                    y12Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = eu1Var.c2;
                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                    slideTextView.invalidate();
                }
                n nVar = eu1Var.U7;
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
            ele eleVar = this.R1;
            if (eleVar.h) {
                Rect rect = this.V0;
                eleVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (eleVar.getParent() == this ? 0 : ((View) eleVar.getParent()).getLeft())), (int) (motionEvent.getY() - (eleVar.getParent() == this ? 0 : ((View) eleVar.getParent()).getTop())))) {
                    eleVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    csd csdVar = this.K;
                    if (csdVar != null && csdVar.getVisibility() == 0 && csdVar.getAlpha() > 0.01f) {
                        float left = (x - csdVar.getLeft()) - csdVar.getTranslationX();
                        float top = (y - csdVar.getTop()) - csdVar.getTranslationY();
                        for (int i = 0; i < csdVar.getChildCount(); i++) {
                            View childAt = csdVar.getChildAt(i);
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
        csd csdVar;
        y6a y6aVar;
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
        ofFloat.addUpdateListener(new b36(this, (byte) 5));
        this.v2.setDuration(z ? 320L : 240L);
        this.v2.setInterpolator(d93.h);
        this.v2.start();
        m36 m36Var = this.f;
        if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
            try {
                m36Var.u(Bitmap.createScaledBitmap(this.y0, an.M(64.0f), an.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (y6aVar = this.V) != null) {
            ArrayList n = y6aVar.n(Math.max(1L, getCurrentDurationMs()));
            if (!n.isEmpty()) {
                m36Var.Z(n);
            }
        }
        float f2 = z ? this.A2 : 0.0f;
        int i2 = 0;
        while (true) {
            csdVar = this.K;
            long j = 200;
            if (i2 >= csdVar.getChildCount()) {
                break;
            }
            View childAt = csdVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(e38.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            x61 x61Var = this.X0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != x61Var || x61Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(d93.h).start();
            i2++;
            f = 0.0f;
        }
        ele eleVar = this.R1;
        if (eleVar.getVisibility() == 0) {
            eleVar.setOpen(false);
            eleVar.animate().cancel();
            eleVar.animate().alpha(z ? csdVar.getAlpha() * this.A2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(d93.h).start();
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
                    parentActivity = an.X(getContext());
                }
                if (parentActivity != null) {
                    if (!z) {
                        dk0.p(parentActivity.getWindow(), this.r2);
                        this.r2 = null;
                    } else {
                        this.s2 = 0.0f;
                        this.t2 = 0;
                        this.r2 = dk0.q(parentActivity.getWindow(), new eq3(this, (byte) 21));
                    }
                }
            }
        }
    }

    @Override // q36
    public View getButtonsLayout() {
        return this.K;
    }

    @Override // q36
    public n36 getCameraContainer() {
        return this.x;
    }

    @Override // q36
    public RectF getCameraRect() {
        g36 g36Var = this.I;
        int[] iArr = this.O;
        g36Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], g36Var.getWidth() + r2, g36Var.getHeight() + iArr[1]);
    }

    @Override // q36
    public View getMuteImageView() {
        return this.N;
    }

    @Override // q36
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override // q36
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
        ofFloat.addUpdateListener(new b36(this, (byte) 1));
        this.N2.setDuration(f > 0.0f ? 380L : 300L);
        this.N2.setInterpolator(f > 0.0f ? d93.k : d93.h);
        this.N2.start();
    }

    public final void j() {
        x6a x6aVar;
        sje sjeVar;
        if (this.V == null || (x6aVar = this.a0) == null || (sjeVar = this.d0) == null) {
            return;
        }
        long j = x6aVar.b;
        long max = Math.max(0L, sjeVar.a);
        long j2 = this.d0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        y6a y6aVar = this.V;
        y6aVar.getClass();
        y6a.E();
        if (y6aVar.l0 == 5) {
            long max2 = Math.max(0L, Math.min(y6aVar.N, max));
            long max3 = Math.max(max2, Math.min(y6aVar.N, j));
            if (max3 - max2 >= Math.min(800L, y6aVar.N)) {
                y6aVar.S = max2;
                y6aVar.T = max3;
                td4 td4Var = y6aVar.e0;
                if (td4Var != null) {
                    td4Var.l1(max2);
                }
                y6aVar.d.getClass();
                y6aVar.v();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        g36 g36Var = this.I;
        if (g36Var.getWidth() > 0 && g36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            g36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / g36Var.getWidth();
                float height = bitmap.getHeight() / g36Var.getHeight();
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
        y6a y6aVar = this.V;
        if (y6aVar == null || !y6aVar.b()) {
            return;
        }
        this.I1 = true;
        this.l2 = z2;
        boolean z3 = z && !z2;
        this.m2 = z3;
        this.n2 = z3 ? Math.min(0.0f, this.f.f()) : Float.NaN;
        this.e0 = null;
        H(z ? 0 : 6);
        und undVar = this.c0;
        if (undVar != null) {
            undVar.d(true);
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
        x6a x6aVar;
        if (this.V == null || (x6aVar = this.a0) == null || x6aVar.a != 5) {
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
            y6a y6aVar = this.V;
            long j = (long) (f * this.a0.b);
            y6aVar.getClass();
            y6a.E();
            if (y6aVar.l0 != 5 || y6aVar.e0 == null) {
                return;
            }
            long j2 = y6aVar.S;
            y6aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, y6aVar.T - 1), j)));
            y6aVar.d.getClass();
        }
    }

    public final sje o(File file, long j, tnd tndVar) {
        t6a t6aVar;
        sje sjeVar = new sje();
        sjeVar.a = -1L;
        sjeVar.b = -1L;
        sjeVar.r = j;
        sjeVar.q = Math.max(1L, tndVar == null ? file.length() : tndVar.a);
        sjeVar.s = true;
        y6a y6aVar = this.V;
        sjeVar.n = (y6aVar == null || (t6aVar = y6aVar.x) == null) ? (byte) 30 : t6aVar.a;
        w6a w6aVar = this.W;
        short s = w6aVar == null ? (short) 480 : w6aVar.a;
        sjeVar.h = s;
        sjeVar.k = s;
        sjeVar.i = s;
        sjeVar.l = s;
        sjeVar.o = file.getAbsolutePath();
        if (tndVar != null) {
            sjeVar.x = tndVar.b;
            sjeVar.y = tndVar.c;
            sjeVar.z = tndVar.d;
            sjeVar.A = tndVar.e;
        }
        return sjeVar;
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
            post(new z26(this, (byte) 0));
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean T = this.f.T(this.S);
        int C = C(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int i3 = this.W0;
        if (this.V == null) {
            this.p0 = 0;
        } else {
            int i4 = this.p0;
            if (i4 > 0) {
                i3 = this.q0;
                C = i4;
            } else if (T) {
                this.p0 = C;
                this.q0 = i3;
            }
        }
        int M = an.M(32.0f);
        i36 i36Var = this.x;
        ((FrameLayout.LayoutParams) i36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - an.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            i36Var.getLayoutParams().width = i5;
            i36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x6a x6aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T0 = (this.V == null || (x6aVar = this.a0) == null || !x6aVar.a() || this.Z0 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            kle kleVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                kleVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked != 1 || (kleVar.K && kleVar.L)) {
                kleVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                kleVar.d(obtain2);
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
        b7a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final void q() {
        setDisplayRate(false);
        g0(false);
        Activity X = an.X(getContext());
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
            y6a y6aVar = this.V;
            if (y6aVar != null) {
                y6aVar.A();
                this.V = null;
            }
        } else {
            this.g0 = true;
            this.V.A();
        }
        und undVar = this.c0;
        if (undVar != null && !this.g0) {
            undVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        x6a x6aVar;
        if (this.e0 == null || this.f0 || this.V == null || (x6aVar = this.a0) == null) {
            return;
        }
        int i = x6aVar.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        y6a y6aVar = this.V;
        boolean z = this.m0;
        boolean z2 = !z;
        y6aVar.getClass();
        y6a.E();
        int i2 = y6aVar.l0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            y6aVar.o.b("finish requested: state=" + de9.B(y6aVar.l0) + ", includeAudio=" + z2 + ", durationMs=" + y6aVar.o() + ", trim=" + y6aVar.S + ".." + y6aVar.T);
            y6aVar.G = z2;
            if (y6aVar.l0 == 3) {
                y6aVar.N = y6aVar.o();
                y6aVar.F = true;
                y6aVar.h();
                y6aVar.i.removeCallbacks(y6aVar.f0);
                y6aVar.F(7);
                boolean b0 = y6aVar.l.b0();
                y6aVar.J = b0;
                if (!b0) {
                    y6aVar.l(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                y6aVar.C();
                y6aVar.F(7);
                y6aVar.j.execute(new a08(y6aVar, y6aVar.c0, y6aVar.s() || z, y6aVar.d0, z2, y6aVar.s() ? 1 : 2, y6aVar.b0));
            }
            z3 = true;
        }
        this.f0 = z3;
    }

    public final void s() {
        if (this.G0) {
            kle kleVar = this.c2;
            ile ileVar = kleVar.M;
            if (kleVar.x) {
                kleVar.x = false;
                kleVar.removeCallbacks(ileVar);
                kleVar.postDelayed(ileVar, 2000L);
                kleVar.invalidate();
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
            this.i0.addUpdateListener(new b36(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override // q36
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // q36
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        csd csdVar = this.K;
        csdVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(csdVar);
        i36 i36Var = this.x;
        i36Var.setAlpha(0.0f);
        i36Var.setScaleX(0.1f);
        i36Var.setScaleY(0.1f);
        i36Var.setTranslationX(0.0f);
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
            mk4.g(e, true);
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
        ofFloat.addUpdateListener(new tn(this, alpha, f, f3, f2, (byte) 3));
        this.Q2.setDuration(250L);
        this.Q2.setInterpolator(d93.h);
        this.Q2.start();
    }

    public final boolean u() {
        y6a y6aVar;
        m5a m5aVar;
        if (this.c1 <= 0.001f && this.i1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.Q1 || !((y6aVar = this.V) == null || (m5aVar = y6aVar.l.v) == null || !m5aVar.J1)) && !this.O1 && uptimeMillis >= this.P1;
    }

    public final void v() {
        q();
        i36 i36Var = this.x;
        i36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        i36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.r0) {
            this.r0 = false;
            h36 h36Var = this.J;
            h36Var.invalidate();
            h36Var.animate().cancel();
            h36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(d93.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.P0) {
            this.P0 = false;
            h36 h36Var = this.J;
            h36Var.animate().cancel();
            if (z) {
                h36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(d93.j).start();
            } else {
                h36Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        if (w4a.G(getContext())) {
            return true;
        }
        y6a y6aVar = this.V;
        if (y6aVar == null) {
            return false;
        }
        w4a w4aVar = y6aVar.l;
        int i = w4aVar.s1;
        if (!w4aVar.m0 || w4aVar.o0) {
            return i != 0 && i <= w4aVar.e;
        }
        return true;
    }

    public final boolean z() {
        x6a x6aVar = this.a0;
        if (x6aVar == null) {
            return false;
        }
        int i = x6aVar.a;
        return i == 4 || i == 5 || i == 6;
    }
}
