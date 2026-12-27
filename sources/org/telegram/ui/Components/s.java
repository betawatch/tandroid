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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s extends o36 {
    public static final OvershootInterpolator S2 = new OvershootInterpolator(1.1f);
    public float A0;
    public float A1;
    public float A2;
    public float B0;
    public float B1;
    public final gk3 B2;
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
    public d36 F2;
    public boolean G0;
    public final Paint G1;
    public boolean G2;
    public final me H;
    public boolean H0;
    public boolean H1;
    public float H2;
    public final e36 I;
    public float I0;
    public boolean I1;
    public float I2;
    public final f36 J;
    public int J0;
    public int J1;
    public float J2;
    public final tqd K;
    public long K0;
    private final Path K1;
    public float K2;
    public final dt4 L;
    public boolean L0;
    public float L1;
    public int L2;
    public final dt4 M;
    public boolean M0;
    public float M1;
    public final Paint M2;
    public final ImageView N;
    public final x26 N0;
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
    public final pje R1;
    public int R2;
    public final int[] S;
    public boolean S0;
    public float S1;
    public final mje T;
    public boolean T0;
    public int T1;
    public final mje U;
    public boolean U0;
    public final float[] U1;
    public y5a V;
    public final Rect V0;
    public final float[] V1;
    public w5a W;
    public int W0;
    public boolean W1;
    public final w61 X0;
    public boolean X1;
    public final ije Y0;
    public volatile float[] Y1;
    public boolean Z0;
    private final Path Z1;
    public x5a a0;
    public boolean a1;
    public long a2;
    public q5a b0;
    public byte b1;
    public final b36 b2;
    public lmd c0;
    public float c1;
    public final vje c2;
    public die d0;
    public float d1;
    public float d2;
    public h36 e0;
    public float e1;
    public ValueAnimator e2;
    public final k36 f;
    public boolean f0;
    public float f1;
    public final int[] f2;
    public boolean g0;
    public float g1;
    public final lje g2;
    public final bqd h;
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
    public i36 r2;
    public final boolean s;
    public boolean s0;
    public final b36 s1;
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
    public final g36 x;
    public int x0;
    public float x1;
    public boolean x2;
    public final a5a y;
    public Bitmap y0;
    public float y1;
    public float y2;
    public long z0;
    public float z1;
    public final int[] z2;

    public s(Context context, k36 k36Var, bqd bqdVar, boolean z) {
        super(context);
        this.n = aee.w0;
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
        this.N0 = new x26(this, b2);
        this.V0 = new Rect();
        this.e1 = 0.71f;
        this.f1 = 0.29f;
        this.s1 = new b36(this, b2);
        this.D1 = new RectF();
        this.E1 = new RectF();
        this.F1 = new Matrix();
        this.G1 = new Paint(3);
        this.K1 = new Path();
        this.U1 = new float[512];
        this.V1 = new float[512];
        this.Z1 = new Path();
        final byte b3 = 0;
        this.b2 = new b36(this, b3);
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
        this.B2 = new gk3((Object) this, (byte) 17);
        this.H2 = wp7.g1().getFloat("vm_flash_level", 1.0f);
        this.L2 = -1;
        this.M2 = new Paint(1);
        this.R2 = -1;
        this.f = k36Var;
        this.h = bqdVar;
        this.r = k36Var.getClassGuid();
        this.s = k36Var.B();
        this.w = k36Var.getFragmentView();
        setWillNotDraw(false);
        View view = new View(context);
        this.O2 = view;
        view.setBackgroundColor(-1555);
        view.setAlpha(0.0f);
        ChatActivityEnterView.s9 = 0.0f;
        addView(view, hyg.e(-1, -1, q28.D1));
        g36 g36Var = new g36(this, context);
        this.x = g36Var;
        a5a a5aVar = new a5a(context);
        this.y = a5aVar;
        me meVar = new me((byte) 28, context, (Object) this);
        this.H = meVar;
        e36 e36Var = new e36(b3, context, this);
        e36Var.setOpaque(false);
        e36Var.setClickable(true);
        e36Var.setCameraDistance(an.M(8000.0f));
        this.I = e36Var;
        meVar.addView(e36Var, hyg.e(-1, -1, q28.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        f36 f36Var = new f36(this, context, paint);
        this.J = f36Var;
        f36Var.setOutlineProvider(new yn0(this, (byte) 6));
        f36Var.setClipToOutline(true);
        meVar.addView(f36Var, hyg.e(-1, -1, q28.D1));
        vje vjeVar = new vje(context);
        this.c2 = vjeVar;
        vjeVar.setListener(new y26(this));
        meVar.addView(vjeVar, hyg.e(-1, -1, q28.D1));
        a5aVar.addView(meVar, hyg.d(-1, -1.0f, q28.D1, 32.0f, 32.0f, 32.0f, 32.0f));
        a5aVar.setArcInset(an.M(32.0f));
        a5aVar.setDayTheme(bqdVar == null || !bqdVar.a());
        g36Var.addView(a5aVar, hyg.e(-1, -1, q28.D1));
        int i = an.v;
        addView(g36Var, new FrameLayout.LayoutParams(i, i, 49));
        lje ljeVar = new lje(context);
        this.g2 = ljeVar;
        ljeVar.a = new i04(this, k36Var, (byte) 12);
        addView(ljeVar, hyg.e(-1, -1, q28.D1));
        tqd tqdVar = new tqd((byte) 8, context, this);
        this.K = tqdVar;
        tqdVar.setOrientation(0);
        tqdVar.setClipChildren(false);
        tqdVar.setClipToPadding(false);
        addView(tqdVar, hyg.e(-2, 50, 51));
        dt4 dt4Var = new dt4(context);
        this.L = dt4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        dt4Var.setScaleType(scaleType);
        dt4Var.setContentDescription(oo6.M0(2131754747, null));
        dt4Var.setOnClickListener(new View.OnClickListener(this) { // from class: v26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x5a x5aVar;
                int i2;
                x5a x5aVar2;
                byte b4 = b2;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x5aVar = sVar.a0) != null && x5aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                e36 e36Var2 = sVar.I;
                                int width = e36Var2.getWidth();
                                int height = e36Var2.getHeight();
                                if (width > 0 && height > 0 && e36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = e36Var2.getBitmap(i3, i4);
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
                            ije ijeVar = sVar.Y0;
                            if (ijeVar != null) {
                                ijeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x5aVar2 = sVar.a0) != null && sVar.b0 != null && x5aVar2.a() && !sVar.s0) {
                            r5a r5aVar = sVar.b0.a;
                            r5a r5aVar2 = r5a.a;
                            if (r5aVar == r5aVar2) {
                                r5aVar2 = r5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mje mjeVar = sVar.T;
                                mjeVar.o = mjeVar.n;
                                mjeVar.p += 180.0f;
                                mjeVar.q = SystemClock.uptimeMillis();
                                mjeVar.invalidateSelf();
                                break;
                            } else {
                                n4a n4aVar = sVar.V.l.v;
                                if (n4aVar != null) {
                                    n4aVar.O0 = true;
                                    n4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y5a y5aVar = sVar.V;
                                y5aVar.getClass();
                                y5a.E();
                                if (!y5aVar.r()) {
                                    if (y5aVar.u != r5aVar2) {
                                        y5aVar.o.b("camera facing requested: " + y5aVar.u + " -> " + r5aVar2 + ", state=" + dd9.B(y5aVar.l0));
                                        y5aVar.u = r5aVar2;
                                        int i6 = y5aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y5aVar.z;
                                            y5aVar.h();
                                            y5aVar.A = z4 && y5aVar.l0 == 3;
                                            x3a x3aVar = y5aVar.l;
                                            x3aVar.E = r5aVar2;
                                            Handler handler = x3aVar.n;
                                            if (x3aVar.V && handler != null) {
                                                handler.post(new wz9(x3aVar, r5aVar2, (byte) 8));
                                                z2 = true;
                                            }
                                            y5aVar.D = z2;
                                        }
                                        y5aVar.u();
                                        y5aVar.v();
                                    }
                                    mje mjeVar2 = sVar.T;
                                    mjeVar2.o = mjeVar2.n;
                                    mjeVar2.p += 180.0f;
                                    mjeVar2.q = SystemClock.uptimeMillis();
                                    mjeVar2.invalidateSelf();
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
        dt4 dt4Var2 = new dt4(context);
        this.M = dt4Var2;
        dt4Var2.setScaleType(scaleType);
        dt4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: v26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x5a x5aVar;
                int i2;
                x5a x5aVar2;
                byte b4 = b;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x5aVar = sVar.a0) != null && x5aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                e36 e36Var2 = sVar.I;
                                int width = e36Var2.getWidth();
                                int height = e36Var2.getHeight();
                                if (width > 0 && height > 0 && e36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = e36Var2.getBitmap(i3, i4);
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
                            ije ijeVar = sVar.Y0;
                            if (ijeVar != null) {
                                ijeVar.a(sVar.Z0);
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
                        if (sVar.V != null && (x5aVar2 = sVar.a0) != null && sVar.b0 != null && x5aVar2.a() && !sVar.s0) {
                            r5a r5aVar = sVar.b0.a;
                            r5a r5aVar2 = r5a.a;
                            if (r5aVar == r5aVar2) {
                                r5aVar2 = r5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mje mjeVar = sVar.T;
                                mjeVar.o = mjeVar.n;
                                mjeVar.p += 180.0f;
                                mjeVar.q = SystemClock.uptimeMillis();
                                mjeVar.invalidateSelf();
                                break;
                            } else {
                                n4a n4aVar = sVar.V.l.v;
                                if (n4aVar != null) {
                                    n4aVar.O0 = true;
                                    n4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y5a y5aVar = sVar.V;
                                y5aVar.getClass();
                                y5a.E();
                                if (!y5aVar.r()) {
                                    if (y5aVar.u != r5aVar2) {
                                        y5aVar.o.b("camera facing requested: " + y5aVar.u + " -> " + r5aVar2 + ", state=" + dd9.B(y5aVar.l0));
                                        y5aVar.u = r5aVar2;
                                        int i6 = y5aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y5aVar.z;
                                            y5aVar.h();
                                            y5aVar.A = z4 && y5aVar.l0 == 3;
                                            x3a x3aVar = y5aVar.l;
                                            x3aVar.E = r5aVar2;
                                            Handler handler = x3aVar.n;
                                            if (x3aVar.V && handler != null) {
                                                handler.post(new wz9(x3aVar, r5aVar2, (byte) 8));
                                                z2 = true;
                                            }
                                            y5aVar.D = z2;
                                        }
                                        y5aVar.u();
                                        y5aVar.v();
                                    }
                                    mje mjeVar2 = sVar.T;
                                    mjeVar2.o = mjeVar2.n;
                                    mjeVar2.p += 180.0f;
                                    mjeVar2.q = SystemClock.uptimeMillis();
                                    mjeVar2.invalidateSelf();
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
        dt4Var2.setOnLongClickListener(new yu(this, (byte) 5));
        dt4Var2.setOnTouchListener(new View.OnTouchListener(this) { // from class: w26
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
                sd4 sd4Var;
                VelocityTracker velocityTracker;
                byte b4 = b2;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        vje vjeVar2 = sVar.c2;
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
                                            ije ijeVar = sVar.Y0;
                                            if (ijeVar != null) {
                                                ijeVar.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !vjeVar2.d(motionEvent))) {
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
                                        y5a y5aVar = sVar.V;
                                        if (y5aVar != null && i2 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            y5a.E();
                                            if (y5aVar.l0 == 5 && (sd4Var = y5aVar.e0) != null) {
                                                sd4Var.R(!z5 ? 0.0f : f);
                                            }
                                            die dieVar = sVar.d0;
                                            if (dieVar != null) {
                                                dieVar.u = sVar.m0;
                                            }
                                            imageView.animate().cancel();
                                            g09.t(imageView.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        q5a q5aVar = sVar.b0;
                                        float f7 = q5aVar == null ? f : q5aVar.d;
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
                                            vjeVar2.removeCallbacks(vjeVar2.N);
                                            vjeVar2.n = max2;
                                            if (!vjeVar2.w) {
                                                vjeVar2.setShown(true);
                                            }
                                            vjeVar2.x = true;
                                            vjeVar2.removeCallbacks(vjeVar2.M);
                                            vjeVar2.invalidate();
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
                            d36 d36Var = sVar.F2;
                            if (d36Var != null) {
                                d36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            wp7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
                            sVar.i(0.0f);
                        }
                        return true;
                }
            }
        });
        tqdVar.addView(dt4Var2, hyg.o(50, 50));
        tqdVar.addView(dt4Var, hyg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        y4h.b(dt4Var2, 0.08f, 1.4f);
        y4h.b(dt4Var, 0.08f, 1.4f);
        ije ijeVar = new ije();
        this.Y0 = ijeVar;
        ijeVar.s = an.M(22.0f);
        if (bqdVar != null && bqdVar.a()) {
            ijeVar.i = -3092272;
            ijeVar.j = -13853712;
            ijeVar.invalidateSelf();
        }
        w61 w61Var = new w61(context, (byte) 3);
        this.X0 = w61Var;
        w61Var.setScaleType(scaleType);
        w61Var.setImageDrawable(ijeVar);
        w61Var.setContentDescription("Dual camera");
        L(false, false);
        w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: v26
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x5a x5aVar;
                int i2;
                x5a x5aVar2;
                byte b4 = b3;
                boolean z2 = false;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        if (sVar.V != null && (x5aVar = sVar.a0) != null && x5aVar.a()) {
                            boolean z3 = sVar.Z0;
                            sVar.Z0 = !z3;
                            if (z3 && !sVar.a1 && sVar.c1 > 0.95f && sVar.i1 < 0.001f) {
                                e36 e36Var2 = sVar.I;
                                int width = e36Var2.getWidth();
                                int height = e36Var2.getHeight();
                                if (width > 0 && height > 0 && e36Var2.isAvailable()) {
                                    try {
                                        int i3 = width / 2;
                                        int i4 = height / 2;
                                        Bitmap bitmap = e36Var2.getBitmap(i3, i4);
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
                            ije ijeVar2 = sVar.Y0;
                            if (ijeVar2 != null) {
                                ijeVar2.a(sVar.Z0);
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
                        if (sVar.V != null && (x5aVar2 = sVar.a0) != null && sVar.b0 != null && x5aVar2.a() && !sVar.s0) {
                            r5a r5aVar = sVar.b0.a;
                            r5a r5aVar2 = r5a.a;
                            if (r5aVar == r5aVar2) {
                                r5aVar2 = r5a.b;
                            }
                            if (sVar.Z0 && sVar.c1 > 0.95f) {
                                sVar.U();
                                mje mjeVar = sVar.T;
                                mjeVar.o = mjeVar.n;
                                mjeVar.p += 180.0f;
                                mjeVar.q = SystemClock.uptimeMillis();
                                mjeVar.invalidateSelf();
                                break;
                            } else {
                                n4a n4aVar = sVar.V.l.v;
                                if (n4aVar != null) {
                                    n4aVar.O0 = true;
                                    n4aVar.c0 = SystemClock.elapsedRealtimeNanos() + 3000000000L;
                                }
                                y5a y5aVar = sVar.V;
                                y5aVar.getClass();
                                y5a.E();
                                if (!y5aVar.r()) {
                                    if (y5aVar.u != r5aVar2) {
                                        y5aVar.o.b("camera facing requested: " + y5aVar.u + " -> " + r5aVar2 + ", state=" + dd9.B(y5aVar.l0));
                                        y5aVar.u = r5aVar2;
                                        int i6 = y5aVar.l0;
                                        if (i6 == 3 || i6 == 2) {
                                            boolean z4 = y5aVar.z;
                                            y5aVar.h();
                                            y5aVar.A = z4 && y5aVar.l0 == 3;
                                            x3a x3aVar = y5aVar.l;
                                            x3aVar.E = r5aVar2;
                                            Handler handler = x3aVar.n;
                                            if (x3aVar.V && handler != null) {
                                                handler.post(new wz9(x3aVar, r5aVar2, (byte) 8));
                                                z2 = true;
                                            }
                                            y5aVar.D = z2;
                                        }
                                        y5aVar.u();
                                        y5aVar.v();
                                    }
                                    mje mjeVar2 = sVar.T;
                                    mjeVar2.o = mjeVar2.n;
                                    mjeVar2.p += 180.0f;
                                    mjeVar2.q = SystemClock.uptimeMillis();
                                    mjeVar2.invalidateSelf();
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
        tqdVar.addView(w61Var, hyg.k(14.0f, 0.0f, 0.0f, 0.0f, 50, 50));
        y4h.b(w61Var, 0.08f, 1.4f);
        pje pjeVar = new pje(context);
        this.R1 = pjeVar;
        if (bqdVar != null && bqdVar.a()) {
            pjeVar.w = -3092272;
            pjeVar.x = -855310;
        }
        int i2 = wp7.g1().getInt("vm_last_shape", 0);
        this.T1 = i2;
        pjeVar.setSelected(i2);
        pjeVar.setListener(new al3((Object) this, (byte) 13));
        addView(pjeVar, hyg.e(q28.v2, 50, 51));
        mje mjeVar = new mje(1);
        this.T = mjeVar;
        mjeVar.t = true;
        dt4Var.setImageDrawable(mjeVar);
        mje mjeVar2 = new mje(0);
        this.U = mjeVar2;
        mjeVar2.a(true, false);
        dt4Var2.setImageDrawable(mjeVar2);
        c0();
        if (z && bqdVar != null && !bqdVar.a()) {
            dt4Var.setInvert(0.75f);
            dt4Var2.setInvert(0.75f);
        }
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, hyg.e(48, 48, 17));
        e36Var.setOnTouchListener(new View.OnTouchListener(this) { // from class: w26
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
                sd4 sd4Var;
                VelocityTracker velocityTracker;
                byte b4 = b3;
                s sVar = this.b;
                switch (b4) {
                    case 0:
                        vje vjeVar2 = sVar.c2;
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
                                            ije ijeVar2 = sVar.Y0;
                                            if (ijeVar2 != null) {
                                                ijeVar2.b(b5);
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
                            if (!z2 && (motionEvent.getPointerCount() != 1 || sVar.G0 || sVar.Z0 || !sVar.a0.a() || !vjeVar2.d(motionEvent))) {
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
                                        y5a y5aVar = sVar.V;
                                        if (y5aVar != null && i22 == 5) {
                                            boolean z5 = sVar.m0;
                                            sVar.m0 = !z5;
                                            y5a.E();
                                            if (y5aVar.l0 == 5 && (sd4Var = y5aVar.e0) != null) {
                                                sd4Var.R(!z5 ? 0.0f : f);
                                            }
                                            die dieVar = sVar.d0;
                                            if (dieVar != null) {
                                                dieVar.u = sVar.m0;
                                            }
                                            imageView2.animate().cancel();
                                            g09.t(imageView2.animate(), sVar.m0 ? f : 0.0f, 180L);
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
                                        q5a q5aVar = sVar.b0;
                                        float f7 = q5aVar == null ? f : q5aVar.d;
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
                                            vjeVar2.removeCallbacks(vjeVar2.N);
                                            vjeVar2.n = max2;
                                            if (!vjeVar2.w) {
                                                vjeVar2.setShown(true);
                                            }
                                            vjeVar2.x = true;
                                            vjeVar2.removeCallbacks(vjeVar2.M);
                                            vjeVar2.invalidate();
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
                            d36 d36Var = sVar.F2;
                            if (d36Var != null) {
                                d36Var.invalidate();
                            }
                        } else {
                            if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                                return false;
                            }
                            sVar.G2 = false;
                            wp7.g1().edit().putFloat("vm_flash_level", sVar.H2).apply();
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
        x5a x5aVar;
        y5a y5aVar = this.V;
        if (y5aVar == null || (x5aVar = this.a0) == null) {
            return 0L;
        }
        return x5aVar.a == 3 ? y5aVar.o() : x5aVar.b;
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
        x26 x26Var = this.N0;
        if (z) {
            pl2.e().a(30, x26Var);
        } else {
            pl2.e().h(x26Var);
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
                y5a y5aVar = this.V;
                if (y5aVar != null) {
                    x3a x3aVar = y5aVar.l;
                    x3aVar.u1 = true;
                    n4a n4aVar = x3aVar.v;
                    if (n4aVar != null) {
                        n4aVar.a2 = true;
                    }
                }
            } else {
                this.P1 = SystemClock.uptimeMillis() + 150;
                y5a y5aVar2 = this.V;
                if (y5aVar2 != null) {
                    x3a x3aVar2 = y5aVar2.l;
                    x3aVar2.u1 = false;
                    n4a n4aVar2 = x3aVar2.v;
                    if (n4aVar2 != null) {
                        n4aVar2.a2 = false;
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
        f36 f36Var;
        boolean z = (this.Y1 == null) != (fArr == null);
        this.Y1 = fArr;
        if (z && (f36Var = this.J) != null) {
            f36Var.invalidateOutline();
        }
        me meVar = this.H;
        if (meVar != null) {
            meVar.invalidate();
        }
        lje ljeVar = this.g2;
        if (ljeVar != null) {
            ljeVar.setShape(fArr);
        }
        a5a a5aVar = this.y;
        if (a5aVar != null) {
            a5aVar.setShapeRadii(fArr);
        }
        vje vjeVar = this.c2;
        if (vjeVar != null) {
            vjeVar.setShape(fArr);
        }
    }

    public final boolean A() {
        y5a y5aVar;
        if (this.e0 == null || !this.f0 || (y5aVar = this.V) == null) {
            return false;
        }
        y5a.E();
        int i = y5aVar.l0;
        new x5a(i, y5aVar.N, y5aVar.O, y5aVar.t, y5aVar.E, y5aVar.D, y5aVar.z);
        return i == 7;
    }

    public final void B() {
        if (this.s0 && this.v0 && this.t0 && this.u0) {
            this.s0 = false;
            lk4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            a0();
        }
    }

    public final int C(int i, int i2) {
        int i3;
        int M = an.M(24.0f) + an.m;
        int M2 = i2 - an.M(250.0f);
        k36 k36Var = this.f;
        int[] iArr = this.S;
        boolean T = k36Var.T(iArr);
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
                min = g09.h(M6, min2, 2, M);
                max = min2;
            }
        }
        this.W0 = min;
        return max;
    }

    public final void D(boolean z) {
        x5a x5aVar;
        if (this.Q0 || (x5aVar = this.a0) == null || x5aVar.a != 5) {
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
        x5a x5aVar;
        y5a y5aVar = this.V;
        if (y5aVar == null || (x5aVar = this.a0) == null) {
            return;
        }
        int i = x5aVar.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (y5aVar.y()) {
                H(2);
            }
        } else if (x5aVar.e) {
            y5aVar.w();
        }
    }

    public final void F() {
        x5a x5aVar;
        if (this.V == null || (x5aVar = this.a0) == null || x5aVar.a != 3) {
            return;
        }
        H(2);
        this.V.x();
    }

    public final void G() {
        k36 k36Var = this.f;
        int[] iArr = this.S;
        boolean T = k36Var.T(iArr);
        pje pjeVar = this.R1;
        tqd tqdVar = this.K;
        if (!T) {
            tqdVar.setTranslationX(an.M(16.0f) - an.M(3.0f));
            tqdVar.setTranslationY((getMeasuredHeight() - getPaddingBottom()) - an.M(87.0f));
            pjeVar.setVisibility(8);
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        getLocationInWindow(iArr);
        int M = (i2 - iArr[1]) - an.M(25.0f);
        int M2 = an.M(16.0f);
        float M3 = M2 - an.M(3.0f);
        this.S1 = M3;
        tqdVar.setTranslationX(M3 + (pjeVar.h ? -(an.M(160.0f) - an.M(44.0f)) : 0));
        tqdVar.setTranslationY(M);
        int M4 = (i - iArr[0]) - an.M(22.0f);
        int i3 = 0;
        for (int i4 = 0; i4 < tqdVar.getChildCount(); i4++) {
            if (tqdVar.getChildAt(i4).getVisibility() != 8) {
                i3++;
            }
        }
        int i5 = i3 + 1;
        int max = Math.max(an.M(12.0f), ((M4 - M2) - (an.M(44.0f) * i5)) / Math.max(1, i5));
        pjeVar.setTranslationX(an.M(3.0f) + ((M4 - max) - pjeVar.getLayoutParams().width));
        pjeVar.setTranslationY(tqdVar.getTranslationY());
        for (int i6 = 1; i6 < tqdVar.getChildCount(); i6++) {
            View childAt = tqdVar.getChildAt(i6);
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
        q28.f(this.n).k(q28.p2, Integer.valueOf(this.r), Integer.valueOf(i));
    }

    public final void I() {
        if (this.V != null) {
            float max = Math.max(0.0f, this.c1);
            byte b = this.b1;
            float b2 = h4h.b(0.3f, b);
            float c = h4h.c(0.3f, b);
            float z = jl4.z(this.e1, b2, max, b2);
            float z2 = jl4.z(this.f1, c, max, c);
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
            y5a y5aVar = this.V;
            float f2 = this.i1;
            n4a n4aVar = y5aVar.l.v;
            if (n4aVar != null) {
                n4aVar.m0 = z;
                n4aVar.n0 = z2;
                n4aVar.o0 = f;
                n4aVar.p0 = 1.0f;
                n4aVar.q0 = f2;
                n4aVar.l0 = z3;
                if (z3 && (z != n4aVar.V1 || z2 != n4aVar.W1 || f != n4aVar.X1)) {
                    n4aVar.Y1 = SystemClock.uptimeMillis() + 120;
                }
                n4aVar.V1 = z;
                n4aVar.W1 = z2;
                n4aVar.X1 = f;
                Handler handler = n4aVar.E;
                if (handler != null && z3 && (((f2 > 0.001f && f2 < 0.999f) || n4aVar.Y1 > SystemClock.uptimeMillis()) && !n4aVar.D1)) {
                    n4aVar.D1 = true;
                    handler.post(n4aVar.K1);
                }
            }
            y5a y5aVar2 = this.V;
            y5aVar2.m.b = (this.Z0 ? 1 : 0) | (this.a1 ? 2 : 0);
            this.V.m.c = this.b1;
            y5a y5aVar3 = this.V;
            boolean z4 = this.j1;
            float f3 = this.e1;
            float f4 = this.f1;
            y5aVar3.m.e = f3;
            y5aVar3.m.f = f4;
            y5aVar3.m.d = z4;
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
                q28.f(this.n).k(q28.u2, Integer.valueOf(this.r), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                l(false);
                return;
            }
            if (this.a0.a == 3) {
                H(5);
            }
            this.e0 = new h36(i2, i3, j, j2, z);
            this.x2 = true;
            this.w2 = false;
            this.c2.setShown(false);
            tqd tqdVar = this.K;
            tqdVar.animate().cancel();
            for (int i4 = 0; i4 < tqdVar.getChildCount(); i4++) {
                View childAt = tqdVar.getChildAt(i4);
                childAt.animate().cancel();
                childAt.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L).setInterpolator(c93.h).start();
            }
            pje pjeVar = this.R1;
            pjeVar.setOpen(false);
            pjeVar.animate().cancel();
            ViewPropertyAnimator duration = pjeVar.animate().alpha(0.0f).setStartDelay(0L).setDuration(120L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) View.ALPHA, 0.0f);
            ofFloat.setDuration(120L);
            ofFloat.setInterpolator(c93Var);
            ofFloat.start();
            r();
        }
    }

    public final void L(boolean z, boolean z2) {
        boolean z3 = false;
        int i = (this.s || y()) ? 8 : 0;
        w61 w61Var = this.X0;
        w61Var.setVisibility(i);
        w61Var.setEnabled(z);
        w61Var.setClickable(z);
        w61Var.animate().cancel();
        if (this.w2 && this.A2 > 0.0f) {
            z3 = true;
        }
        float f = (z ? 1.0f : 0.45f) * (z3 ? 1.0f : 0.0f);
        float f2 = z3 ? 1.0f : 0.6f;
        if (z2) {
            w61Var.animate().alpha(f).scaleX(f2).scaleY(f2).setStartDelay(0L).setDuration(220L).setInterpolator(c93.g).start();
            return;
        }
        w61Var.setAlpha(f);
        w61Var.setScaleX(f2);
        w61Var.setScaleY(f2);
    }

    public final void M(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        if (this.A2 != f) {
            this.A2 = f;
            if (this.w2) {
                tqd tqdVar = this.K;
                int childCount = tqdVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = tqdVar.getChildAt(i);
                    childAt.animate().cancel();
                    w61 w61Var = this.X0;
                    if (z2) {
                        if (z) {
                            childAt.setScaleX(0.8f);
                            childAt.setScaleY(0.8f);
                        }
                        childAt.animate().alpha(((childAt != w61Var || w61Var.isEnabled()) ? 1.0f : 0.45f) * f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(z ? (((childCount - 1) - i) * 22) + 72 : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? S2 : c93.h).start();
                    } else {
                        childAt.setAlpha(((childAt != w61Var || w61Var.isEnabled()) ? 1.0f : 0.45f) * f);
                        childAt.setScaleX(z ? 1.0f : 0.6f);
                        childAt.setScaleY(z ? 1.0f : 0.6f);
                    }
                    i++;
                }
                pje pjeVar = this.R1;
                if (pjeVar.getVisibility() == 0) {
                    pjeVar.animate().cancel();
                    if (z2) {
                        pjeVar.animate().alpha(tqdVar.getAlpha() * f).setStartDelay(z ? 50L : 0L).setDuration(z ? 240L : 160L).setInterpolator(z ? c93.g : c93.h).start();
                    } else {
                        pjeVar.setAlpha(tqdVar.getAlpha() * f);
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
            lje ljeVar = this.g2;
            if (ljeVar != null) {
                ljeVar.Q = false;
                ljeVar.S = null;
                ljeVar.W = null;
                ljeVar.a0 = null;
                ljeVar.b();
                ljeVar.setVisibility(8);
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
        this.y.getPaint().setAlpha(q28.d4);
        this.n0 = false;
        this.m0 = false;
        this.e0 = null;
        this.f0 = false;
        this.k0 = false;
        this.l0 = false;
        this.z0 = 0L;
        this.y.setProgress(0.0f);
        f36 f36Var = this.J;
        if (!this.r0) {
            if (this.y0 == null) {
                try {
                    this.y0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.y0;
            if (bitmap != null) {
                f36Var.setImageBitmap(bitmap);
            } else {
                f36Var.setImageResource(R.drawable.icplaceholder);
            }
            this.r0 = true;
            f36Var.animate().cancel();
            f36Var.setAlpha(1.0f);
            f36Var.invalidate();
        }
        this.c0 = new lmd(this.n, this.s);
        this.W = (w5a) pnf.b.a();
        p5a p5aVar = new p5a(getContext(), this.I);
        p5aVar.c = gk4.B(4);
        p5aVar.d = (r5a) pnf.g.a();
        p5aVar.e = this.W;
        p5aVar.h = pnf.e.a();
        p5aVar.f = (s5a) pnf.c.a();
        p5aVar.g = (t5a) pnf.d.a();
        p5aVar.i = pnf.f.a();
        boolean z = this.s;
        p5aVar.j = z;
        p5aVar.k = !z;
        gk3 gk3Var = this.B2;
        p5aVar.l = gk3Var;
        lmd lmdVar = this.c0;
        p5aVar.m = lmdVar;
        p5aVar.n = new y26(this);
        if (p5aVar.d == null) {
            ujd.b("Initial camera is required");
            return;
        }
        if (p5aVar.e == null) {
            ujd.b("Output resolution is required");
            return;
        }
        if (p5aVar.h <= 0) {
            ujd.b("Video bitrate is required");
            return;
        }
        if (p5aVar.f == null) {
            ujd.b("Camera resolution is required");
            return;
        }
        if (p5aVar.g == null) {
            ujd.b("Frame rate is required");
            return;
        }
        if (gk3Var == null) {
            ujd.b("Session listener is required");
            return;
        }
        if (lmdVar == null) {
            ujd.b("Output listener is required");
            return;
        }
        this.V = new y5a(p5aVar);
        MediaController.x().W(true);
        y5a y5aVar = this.V;
        y5aVar.getClass();
        y5a.E();
        y15 y15Var = y5a.n0;
        if (y15Var != null) {
            y15Var.run();
        }
        if (y5aVar.l0 == 1) {
            try {
                y5aVar.o.b("start requested");
                y5aVar.e(true);
                y5aVar.F(2);
                y5aVar.l.a0(y5aVar.c0, 0L, y5aVar.u);
            } catch (Exception e) {
                y5aVar.l(e);
            }
        }
        this.x.setRotation(0.0f);
        this.x.setTranslationZ(0.0f);
        this.x.setTranslationX(0.0f);
        this.x.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        ije ijeVar = this.Y0;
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
        this.e1 = h4h.b(0.44f, 0);
        this.f1 = h4h.c(0.44f, 0);
        this.h1 = 0.0f;
        this.g1 = 0.0f;
        this.k1 = false;
        this.j1 = false;
        if (ijeVar != null) {
            ijeVar.a(false);
            ijeVar.b(0);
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
            float[] fArr = b6a.c[i];
            float[] fArr2 = this.U1;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            Arrays.fill(this.V1, 0.0f);
            this.X1 = true;
            y5a y5aVar2 = this.V;
            float[] fArr3 = (float[]) fArr.clone();
            x3a x3aVar = y5aVar2.l;
            x3aVar.t1 = fArr3;
            n4a n4aVar = x3aVar.v;
            if (n4aVar != null) {
                n4aVar.j0 = fArr3;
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
                ((ImageView) childAt).setImageAlpha(q28.d4);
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
            j36 j36Var = this.a;
            if (j36Var != null) {
                ((ao1) j36Var).b.Md.a(z, true);
            }
        } else {
            postDelayed(new a36(this, this.J1, b2), 260L);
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
        g36 g36Var = this.x;
        if (z && !this.o0) {
            g36Var.setTranslationX(0.0f);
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
        ofFloat.addUpdateListener(new z26(this, (byte) 6));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.h0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        tqd tqdVar = this.K;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, fArr), ObjectAnimator.ofFloat(g36Var, (Property<g36, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(g36Var, (Property<g36, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(g36Var, (Property<g36, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(g36Var, (Property<g36, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.N, (Property<ImageView, Float>) property, (this.m0 && z) ? 1.0f : 0.0f), ofFloat);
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
            a5a a5aVar = this.y;
            a5aVar.setArcFade(1.0f);
            a5aVar.setArcReveal(0.0f);
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.u2 = ofFloat2;
            ofFloat2.addUpdateListener(new z26(this, b2));
            this.u2.setStartDelay(140L);
            this.u2.setDuration(380L);
            this.u2.setInterpolator(c93.h);
            this.u2.start();
            setTranslationX(0.0f);
        } else {
            this.h0.addListener(new c36(this, b));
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
        lje ljeVar;
        int i;
        char c2;
        lje ljeVar2;
        Bitmap bitmap;
        boolean z3;
        View view2;
        int i2;
        int i3;
        Bitmap bitmap2;
        lje ljeVar3;
        View rootView;
        boolean z4;
        tqd tqdVar = this.K;
        g36 g36Var = this.x;
        if (z && (getMeasuredWidth() == 0 || this.J0 == 0 || (!this.k2 && getMeasuredWidth() != 0 && (C(getMeasuredWidth(), getMeasuredHeight()) != this.J0 || this.W0 - an.M(32.0f) != ((FrameLayout.LayoutParams) g36Var.getLayoutParams()).topMargin)))) {
            this.k2 = true;
            this.j2 = true;
            g36Var.setAlpha(0.0f);
            tqdVar.setAlpha(0.0f);
            this.o0 = true;
            requestLayout();
            return true;
        }
        this.j2 = false;
        if (getMeasuredWidth() == 0 || this.J0 == 0) {
            return false;
        }
        float measuredWidth = (getMeasuredWidth() - this.J0) / 2.0f;
        float M = ((FrameLayout.LayoutParams) g36Var.getLayoutParams()).topMargin + an.M(32.0f) + this.A0;
        float f = this.J0;
        RectF rectF = this.h2;
        rectF.set(measuredWidth, M, measuredWidth + f, f + M);
        Bitmap bitmap3 = this.y0;
        ImageView imageView = this.N;
        View view3 = this.w;
        lje ljeVar4 = this.g2;
        k36 k36Var = this.f;
        int[] iArr = this.S;
        if (z) {
            c = 1;
            z2 = 0;
            view = view3;
            ljeVar = ljeVar4;
        } else {
            try {
                bitmap = this.o2;
                this.o2 = null;
            } catch (Throwable unused) {
                ljeVar2 = ljeVar4;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                ljeVar2 = ljeVar4;
            } else {
                ljeVar2 = ljeVar4;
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
                            if (k36Var.C(iArr2)) {
                                this.l2 = false;
                                int i4 = iArr2[0];
                                int i5 = iArr2[1];
                                getLocationInWindow(iArr);
                                c = 1;
                                new RectF(rectF).offset(iArr[0], iArr[1]);
                                if (k36Var.N()) {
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
                                            jje jjeVar = new jje(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                            a36 a36Var = new a36(this, this.J1, b);
                                            ljeVar3 = ljeVar2;
                                            ljeVar3.Q = false;
                                            ljeVar3.b();
                                            ljeVar3.W = jjeVar;
                                            ljeVar3.a0 = a36Var;
                                            rootView = ljeVar3.getRootView();
                                            if (rootView != null || rootView == ljeVar3) {
                                                z4 = false;
                                                ljeVar3.setVisibility(0);
                                                ljeVar3.invalidate();
                                            } else {
                                                ljeVar3.c0 = rootView;
                                                vd1 vd1Var = new vd1(ljeVar3, rootView, (byte) 5);
                                                ljeVar3.b0 = vd1Var;
                                                z4 = false;
                                                vd1Var.setBounds(0, 0, rootView.getWidth(), rootView.getHeight());
                                                rootView.getOverlay().add(ljeVar3.b0);
                                                ljeVar3.setVisibility(8);
                                                ljeVar3.b0.invalidateSelf();
                                            }
                                            if (bitmap2 != null) {
                                                ljeVar3.f0 = bitmap2;
                                                ljeVar3.g0.set(rectF2);
                                                ljeVar3.j0 = AnimationUtils.currentAnimationTimeMillis();
                                            }
                                            this.o0 = z4;
                                            if (view2 != null) {
                                                view2.invalidate();
                                            }
                                            g36Var.animate().cancel();
                                            g36Var.setAlpha(0.0f);
                                            tqdVar.animate().alpha(0.0f).setDuration(160L).start();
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
                                    jje jjeVar2 = new jje(bitmap3, new RectF(rectF), i3 - iArr[0], i2 - iArr[1], !z5 ? 1.6f : 1.0f);
                                    a36 a36Var2 = new a36(this, this.J1, b2);
                                    ljeVar3 = ljeVar2;
                                    ljeVar3.Q = false;
                                    ljeVar3.b();
                                    ljeVar3.W = jjeVar2;
                                    ljeVar3.a0 = a36Var2;
                                    rootView = ljeVar3.getRootView();
                                    if (rootView != null) {
                                    }
                                    z4 = false;
                                    ljeVar3.setVisibility(0);
                                    ljeVar3.invalidate();
                                    if (bitmap2 != null) {
                                    }
                                    this.o0 = z4;
                                    if (view2 != null) {
                                    }
                                    g36Var.animate().cancel();
                                    g36Var.setAlpha(0.0f);
                                    tqdVar.animate().alpha(0.0f).setDuration(160L).start();
                                    this.R1.animate().alpha(0.0f).setStartDelay(0L).setDuration(160L).start();
                                    imageView.setAlpha(0.0f);
                                    return true;
                                }
                                view = view3;
                                ljeVar = ljeVar2;
                                z3 = false;
                            }
                        }
                        c = 1;
                        view = view3;
                        ljeVar = ljeVar2;
                        z3 = false;
                    } else {
                        c = 1;
                        z3 = false;
                        view = view3;
                        ljeVar = ljeVar2;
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
                ljeVar = ljeVar2;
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
            ljeVar = ljeVar2;
            z3 = false;
            this.l2 = z3;
            z2 = z3;
        }
        if (!k36Var.T(iArr)) {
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
        g36Var.animate().cancel();
        g36Var.setScaleX(1.0f);
        g36Var.setScaleY(1.0f);
        g36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        g36Var.setAlpha(0.0f);
        int i8 = this.J1;
        float f14 = (z && this.r0) ? 0.15686275f : 0.0f;
        qi qiVar = new qi((Object) this, i8, (byte) 9);
        RectF rectF4 = ljeVar.r;
        RectF rectF5 = ljeVar.s;
        if (z || !ljeVar.Q || !ljeVar.P || ljeVar.O == null) {
            ljeVar.x = false;
            ljeVar.w = z ? 0.5f : 0.32f;
            ljeVar.K = z ? 0.0f : 1.0f;
            ljeVar.L = z ? 1.0f : 0.0f;
            ljeVar.M = 0.0f;
            ljeVar.N = 0.0f;
            ljeVar.P = z;
            ljeVar.S = qiVar;
            ljeVar.T = f14;
            rectF4.set(rectF);
            rectF5.set(rectF3);
            int width3 = (int) rectF4.width();
            Paint paint2 = ljeVar.h;
            int max2 = Math.max(64, Math.min(width3, 720));
            Bitmap bitmap4 = ljeVar.O;
            if (bitmap4 == null || bitmap4.getWidth() != max2) {
                Bitmap bitmap5 = ljeVar.O;
                if (bitmap5 != null) {
                    bitmap5.recycle();
                }
                ljeVar.O = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
            }
            ljeVar.O.eraseColor(0);
            Canvas canvas2 = new Canvas(ljeVar.O);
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
            float[] fArr = ljeVar.b;
            if (fArr != null) {
                b6a.c(path2, fArr, f17, f17, f17);
            } else {
                path2.addCircle(f17, f17, f17, Path.Direction.CW);
            }
            canvas2.drawPath(path2, paint3);
            if (ljeVar.T > 0.0f) {
                paint2.setColor(-16777216);
                paint2.setAlpha((int) (ljeVar.T * 255.0f));
                canvas2.drawPath(path2, paint2);
            }
            Bitmap bitmap6 = ljeVar.O;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            ljeVar.f.setShader(new BitmapShader(bitmap6, tileMode2, tileMode2));
            ljeVar.R = SystemClock.uptimeMillis();
            i = 1;
            ljeVar.Q = true;
            c2 = 0;
            ljeVar.setVisibility(0);
            ljeVar.invalidate();
        } else {
            ljeVar.P = false;
            ljeVar.S = qiVar;
            ljeVar.x = true;
            ljeVar.y = ljeVar.K;
            ljeVar.H = ljeVar.L;
            ljeVar.I = ljeVar.M;
            ljeVar.J = Math.max(ljeVar.N, 0.0f);
            ljeVar.w = ((lje.a(ljeVar.K) * 0.55f) + 0.45f) * 0.32f;
            rectF5.set(rectF3);
            ljeVar.R = SystemClock.uptimeMillis() - 8;
            ljeVar.invalidate();
            i = 1;
            c2 = 0;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.h0 = animatorSet;
        float[] fArr2 = new float[i];
        fArr2[c2] = z ? 1.0f : 0.0f;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tqdVar, (Property<tqd, Float>) property, fArr2);
        float[] fArr3 = new float[i];
        fArr3[c2] = (this.m0 && z) ? 1.0f : 0.0f;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, fArr3);
        Animator[] animatorArr = new Animator[2];
        animatorArr[c2] = ofFloat;
        animatorArr[i] = ofFloat2;
        animatorSet.playTogether(animatorArr);
        this.h0.setStartDelay(z ? 120L : 0L);
        this.h0.setDuration(z ? 260L : 180L);
        this.h0.setInterpolator(c93.h);
        this.h0.start();
        if (!z) {
            return true;
        }
        setTranslationX(0.0f);
        for (int i9 = 0; i9 < tqdVar.getChildCount(); i9++) {
            View childAt = tqdVar.getChildAt(i9);
            childAt.setScaleX(0.7f);
            childAt.setScaleY(0.7f);
            childAt.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((tqdVar.getChildCount() - 1) - i9) * 50) + 120).setDuration(360L).setInterpolator(c93.k).start();
        }
        ValueAnimator valueAnimator = this.v2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.y2 = 1.0f;
        a5a a5aVar = this.y;
        a5aVar.setArcFade(1.0f);
        a5aVar.setArcReveal(0.0f);
        ValueAnimator valueAnimator2 = this.u2;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.u2 = ofFloat3;
        ofFloat3.addUpdateListener(new z26(this, (byte) 4));
        this.u2.setStartDelay(420L);
        this.u2.setDuration(380L);
        this.u2.setInterpolator(c93.h);
        this.u2.start();
        return true;
    }

    public final void S() {
        if (this.H0) {
            this.H0 = false;
            q28.e().k(q28.m1, 512);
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
        y5a y5aVar = this.V;
        if (y5aVar != null) {
            q5a q5aVar = this.b0;
            r5a r5aVar = null;
            r5a r5aVar2 = q5aVar != null ? q5aVar.b : null;
            if (!z && r5aVar2 != null && r5aVar2 == (r5aVar = r5a.a)) {
                r5aVar = r5a.b;
            }
            y5a.E();
            if (y5aVar.B != r5aVar) {
                y5aVar.B = r5aVar;
                if (y5aVar.v != null) {
                    y5aVar.I();
                    y5aVar.u();
                    if (y5aVar.z && y5aVar.l0 == 3 && !y5aVar.D) {
                        if (y5aVar.m0 == 1) {
                            y5aVar.z = false;
                        }
                        y5aVar.a();
                        y5aVar.v();
                    }
                }
            }
        }
        this.u1 = this.i1;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.t1 = currentAnimationTimeMillis;
        y5a y5aVar2 = this.V;
        if (y5aVar2 != null) {
            float f = this.u1;
            float f2 = this.a1 ? 1.0f : 0.0f;
            n4a n4aVar = y5aVar2.l.v;
            if (n4aVar != null) {
                n4aVar.N1 = f;
                n4aVar.O1 = f2;
                n4aVar.M1 = currentAnimationTimeMillis;
                Handler handler = n4aVar.E;
                if (handler != null && !n4aVar.D1) {
                    n4aVar.D1 = true;
                    handler.post(n4aVar.K1);
                }
            }
        }
        T();
    }

    public final void V() {
        me meVar = this.H;
        if (meVar != null) {
            y5a y5aVar = this.V;
            int i = ((y5aVar == null || !y5aVar.q()) ? 0 : 1) | (u() ? 2 : 0);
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
        x5a x5aVar = this.a0;
        if (x5aVar == null) {
            return false;
        }
        int i = x5aVar.a;
        if (i == 5 && this.Q0) {
            return true;
        }
        if (this.O0) {
            return i == 6 || i == 2;
        }
        return false;
    }

    public final void Y() {
        x5a x5aVar;
        y5a y5aVar = this.V;
        if (y5aVar == null || (x5aVar = this.a0) == null || this.b0 == null) {
            return;
        }
        boolean z = !x5aVar.g;
        y5a.E();
        if (y5aVar.l0 != 3 || y5aVar.D || y5aVar.m0 == 1) {
            return;
        }
        y5aVar.z = z;
        y5aVar.a();
        y5aVar.v();
        c0();
    }

    public final void Z() {
        x5a x5aVar;
        int min;
        Bitmap bitmap;
        y5a y5aVar;
        du1 du1Var;
        y5a y5aVar2 = this.V;
        if (y5aVar2 == null || (x5aVar = this.a0) == null) {
            return;
        }
        int i = x5aVar.a;
        if (i == 3) {
            F();
            return;
        }
        if (this.O0 && (i == 2 || i == 6)) {
            if (y5aVar2.y()) {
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
                    y5aVar = this.V;
                    y5aVar.getClass();
                    y5a.E();
                    if (y5aVar.l0 == 5 || y5aVar.T - y5aVar.S >= y5aVar.t) {
                    }
                    y5aVar.Y++;
                    y5aVar.I = false;
                    y5aVar.o.b("resume requested: trim=" + y5aVar.S + ".." + y5aVar.T + ", sourceDurationMs=" + y5aVar.N);
                    y5aVar.B();
                    y5aVar.F(6);
                    y5aVar.j.execute(new un7((Object) y5aVar, y5aVar.s(), (Object) y5aVar.c0, (Object) y5aVar.b0, (Object) y5aVar.d0, (byte) 18));
                    if (bitmap != null) {
                        this.J.animate().cancel();
                        this.J.setImageBitmap(bitmap);
                        this.J.setAlpha(1.0f);
                        this.P0 = true;
                    }
                    this.d0 = null;
                    this.l0 = false;
                    this.O0 = true;
                    q28.f(this.n).k(q28.r2, new Object[0]);
                    a(true);
                    long j = this.a0.b;
                    m36 m36Var = this.c;
                    if (m36Var == null || (du1Var = ((qx1) ((vv6) m36Var).a).e0) == null || !du1Var.b2) {
                        return;
                    }
                    du1Var.a2 = j;
                    b22 b22Var = du1Var.c1;
                    if (b22Var != null && b22Var.r) {
                        b22Var.h = j;
                        b22Var.invalidate();
                    }
                    x12 x12Var = du1Var.d2;
                    if (x12Var != null && x12Var.f) {
                        if (!x12Var.e) {
                            long j2 = x12Var.h;
                            if (j2 >= 0) {
                                if (!x12Var.c) {
                                    x12Var.a = x12.a(Math.max(0L, j - j2));
                                }
                                x12Var.invalidate();
                            }
                        }
                        x12Var.h = j;
                        x12Var.a = 1.0f;
                        x12Var.invalidate();
                    }
                    ChatActivityEnterView.SlideTextView slideTextView = du1Var.c2;
                    if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                        slideTextView.invalidate();
                    }
                    n nVar = du1Var.U7;
                    if (nVar == null || !nVar.d) {
                        return;
                    }
                    nVar.invalidate();
                    return;
                }
            }
            bitmap = null;
            y5aVar = this.V;
            y5aVar.getClass();
            y5a.E();
            if (y5aVar.l0 == 5) {
            }
        }
    }

    public final void a0() {
        q5a q5aVar;
        x5a x5aVar = this.a0;
        boolean z = false;
        boolean z2 = (x5aVar == null || !x5aVar.a() || this.s0) ? false : true;
        this.L.setEnabled(z2);
        if (z2 && (q5aVar = this.b0) != null && q5aVar.c != 1) {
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
        y5a y5aVar;
        boolean z;
        if (this.X0 == null || (y5aVar = this.V) == null) {
            return;
        }
        if (!this.s) {
            x3a x3aVar = y5aVar.l;
            if (x3aVar.n0 && !x3aVar.m0) {
                x3a x3aVar2 = y5aVar.l;
                if (x3aVar2.s1 > x3aVar2.e) {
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
                        ije ijeVar = this.Y0;
                        if (ijeVar != null) {
                            ijeVar.a(false);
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
        x5a x5aVar = this.a0;
        boolean z = x5aVar != null && x5aVar.g;
        boolean z2 = this.C2 > 0.5f;
        dt4 dt4Var = this.M;
        if (z2 != z) {
            if (this.E2 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.E2 = gradientDrawable;
                gradientDrawable.setShape(1);
                this.E2.setColor(-419441142);
                dt4Var.setForeground(new ud(this));
            }
            ValueAnimator valueAnimator = this.D2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.C2, z ? 1.0f : 0.0f);
            this.D2 = ofFloat;
            ofFloat.addUpdateListener(new z26(this, (byte) 2));
            this.D2.setDuration(220L);
            this.D2.setInterpolator(c93.h);
            this.D2.start();
        }
        mje mjeVar = this.U;
        mjeVar.a(!z, true);
        if (dt4Var.getDrawable() != mjeVar) {
            dt4Var.setImageDrawable(mjeVar);
        }
    }

    public final void d0() {
        du1 du1Var;
        x5a x5aVar = this.a0;
        if (x5aVar != null) {
            long j = x5aVar.d;
            if (x5aVar.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + x5aVar.b) - x5aVar.c);
                this.z0 = min;
                this.y.setProgress(min / j);
                if (this.A2 < 1.0f && this.f.z()) {
                    M(true, true);
                }
                m36 m36Var = this.c;
                if (m36Var == null || (du1Var = ((qx1) ((vv6) m36Var).a).e0) == null || !du1Var.b2) {
                    return;
                }
                du1Var.a2 = min;
                b22 b22Var = du1Var.c1;
                if (b22Var != null && b22Var.r) {
                    b22Var.h = min;
                    b22Var.invalidate();
                }
                x12 x12Var = du1Var.d2;
                if (x12Var != null && x12Var.f) {
                    if (!x12Var.e) {
                        long j2 = x12Var.h;
                        if (j2 >= 0) {
                            if (!x12Var.c) {
                                x12Var.a = x12.a(Math.max(0L, min - j2));
                            }
                            x12Var.invalidate();
                        }
                    }
                    x12Var.h = min;
                    x12Var.a = 1.0f;
                    x12Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = du1Var.c2;
                if (slideTextView != null && slideTextView.K && slideTextView.n != 1.0f) {
                    slideTextView.invalidate();
                }
                n nVar = du1Var.U7;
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
            pje pjeVar = this.R1;
            if (pjeVar.h) {
                Rect rect = this.V0;
                pjeVar.getHitRect(rect);
                if (!rect.contains((int) (motionEvent.getX() - (pjeVar.getParent() == this ? 0 : ((View) pjeVar.getParent()).getLeft())), (int) (motionEvent.getY() - (pjeVar.getParent() == this ? 0 : ((View) pjeVar.getParent()).getTop())))) {
                    pjeVar.setOpen(false);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    tqd tqdVar = this.K;
                    if (tqdVar != null && tqdVar.getVisibility() == 0 && tqdVar.getAlpha() > 0.01f) {
                        float left = (x - tqdVar.getLeft()) - tqdVar.getTranslationX();
                        float top = (y - tqdVar.getTop()) - tqdVar.getTranslationY();
                        for (int i = 0; i < tqdVar.getChildCount(); i++) {
                            View childAt = tqdVar.getChildAt(i);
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
        tqd tqdVar;
        y5a y5aVar;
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
        ofFloat.addUpdateListener(new z26(this, (byte) 5));
        this.v2.setDuration(z ? 320L : 240L);
        this.v2.setInterpolator(c93.h);
        this.v2.start();
        k36 k36Var = this.f;
        if (!z && (bitmap = this.y0) != null && !bitmap.isRecycled()) {
            try {
                k36Var.u(Bitmap.createScaledBitmap(this.y0, an.M(64.0f), an.M(64.0f), true));
            } catch (Throwable unused) {
            }
        }
        if (!z && (y5aVar = this.V) != null) {
            ArrayList n = y5aVar.n(Math.max(1L, getCurrentDurationMs()));
            if (!n.isEmpty()) {
                k36Var.Z(n);
            }
        }
        float f2 = z ? this.A2 : 0.0f;
        int i2 = 0;
        while (true) {
            tqdVar = this.K;
            long j = 200;
            if (i2 >= tqdVar.getChildCount()) {
                break;
            }
            View childAt = tqdVar.getChildAt(i2);
            childAt.animate().cancel();
            childAt.setTranslationX(f);
            childAt.setTranslationY(f);
            if (childAt instanceof ImageView) {
                ((ImageView) childAt).setImageAlpha(q28.d4);
            }
            ViewPropertyAnimator animate = childAt.animate();
            w61 w61Var = this.X0;
            ViewPropertyAnimator startDelay = animate.alpha(((childAt != w61Var || w61Var.isEnabled()) ? 1.0f : 0.45f) * f2).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L);
            if (z) {
                j = 320;
            }
            startDelay.setDuration(j).setInterpolator(c93.h).start();
            i2++;
            f = 0.0f;
        }
        pje pjeVar = this.R1;
        if (pjeVar.getVisibility() == 0) {
            pjeVar.setOpen(false);
            pjeVar.animate().cancel();
            pjeVar.animate().alpha(z ? tqdVar.getAlpha() * this.A2 : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setStartDelay(0L).setDuration(z ? 320L : 200L).setInterpolator(c93.h).start();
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
                        this.r2 = dk0.q(parentActivity.getWindow(), new dq3(this, (byte) 21));
                    }
                }
            }
        }
    }

    @Override // o36
    public View getButtonsLayout() {
        return this.K;
    }

    @Override // o36
    public l36 getCameraContainer() {
        return this.x;
    }

    @Override // o36
    public RectF getCameraRect() {
        e36 e36Var = this.I;
        int[] iArr = this.O;
        e36Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], e36Var.getWidth() + r2, e36Var.getHeight() + iArr[1]);
    }

    @Override // o36
    public View getMuteImageView() {
        return this.N;
    }

    @Override // o36
    public Paint getPaint() {
        return this.y.getPaint();
    }

    @Override // o36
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
        ofFloat.addUpdateListener(new z26(this, (byte) 1));
        this.N2.setDuration(f > 0.0f ? 380L : 300L);
        this.N2.setInterpolator(f > 0.0f ? c93.k : c93.h);
        this.N2.start();
    }

    public final void j() {
        x5a x5aVar;
        die dieVar;
        if (this.V == null || (x5aVar = this.a0) == null || (dieVar = this.d0) == null) {
            return;
        }
        long j = x5aVar.b;
        long max = Math.max(0L, dieVar.a);
        long j2 = this.d0.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        y5a y5aVar = this.V;
        y5aVar.getClass();
        y5a.E();
        if (y5aVar.l0 == 5) {
            long max2 = Math.max(0L, Math.min(y5aVar.N, max));
            long max3 = Math.max(max2, Math.min(y5aVar.N, j));
            if (max3 - max2 >= Math.min(800L, y5aVar.N)) {
                y5aVar.S = max2;
                y5aVar.T = max3;
                sd4 sd4Var = y5aVar.e0;
                if (sd4Var != null) {
                    sd4Var.l1(max2);
                }
                y5aVar.d.getClass();
                y5aVar.v();
            }
        }
    }

    public final Bitmap k(Bitmap bitmap) {
        e36 e36Var = this.I;
        if (e36Var.getWidth() > 0 && e36Var.getHeight() > 0) {
            Matrix matrix = this.P;
            e36Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.Q;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / e36Var.getWidth();
                float height = bitmap.getHeight() / e36Var.getHeight();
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
        y5a y5aVar = this.V;
        if (y5aVar == null || !y5aVar.b()) {
            return;
        }
        this.I1 = true;
        this.l2 = z2;
        boolean z3 = z && !z2;
        this.m2 = z3;
        this.n2 = z3 ? Math.min(0.0f, this.f.f()) : Float.NaN;
        this.e0 = null;
        H(z ? 0 : 6);
        lmd lmdVar = this.c0;
        if (lmdVar != null) {
            lmdVar.d(true);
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
        x5a x5aVar;
        if (this.V == null || (x5aVar = this.a0) == null || x5aVar.a != 5) {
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
            y5a y5aVar = this.V;
            long j = (long) (f * this.a0.b);
            y5aVar.getClass();
            y5a.E();
            if (y5aVar.l0 != 5 || y5aVar.e0 == null) {
                return;
            }
            long j2 = y5aVar.S;
            y5aVar.e0.l1(Math.max(j2, Math.min(Math.max(j2, y5aVar.T - 1), j)));
            y5aVar.d.getClass();
        }
    }

    public final die o(File file, long j, kmd kmdVar) {
        t5a t5aVar;
        die dieVar = new die();
        dieVar.a = -1L;
        dieVar.b = -1L;
        dieVar.r = j;
        dieVar.q = Math.max(1L, kmdVar == null ? file.length() : kmdVar.a);
        dieVar.s = true;
        y5a y5aVar = this.V;
        dieVar.n = (y5aVar == null || (t5aVar = y5aVar.x) == null) ? (byte) 30 : t5aVar.a;
        w5a w5aVar = this.W;
        short s = w5aVar == null ? (short) 480 : w5aVar.a;
        dieVar.h = s;
        dieVar.k = s;
        dieVar.i = s;
        dieVar.l = s;
        dieVar.o = file.getAbsolutePath();
        if (kmdVar != null) {
            dieVar.x = kmdVar.b;
            dieVar.y = kmdVar.c;
            dieVar.z = kmdVar.d;
            dieVar.A = kmdVar.e;
        }
        return dieVar;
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
            post(new x26(this, (byte) 0));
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
        g36 g36Var = this.x;
        ((FrameLayout.LayoutParams) g36Var.getLayoutParams()).topMargin = i3 - M;
        ImageView imageView = this.N;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).gravity = 49;
        ((FrameLayout.LayoutParams) imageView.getLayoutParams()).topMargin = ((C / 2) + i3) - an.M(24.0f);
        if (this.J0 != C) {
            this.J0 = C;
            int i5 = C + (M << 1);
            g36Var.getLayoutParams().width = i5;
            g36Var.getLayoutParams().height = i5;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x5a x5aVar;
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - getPaddingBottom()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T0 = (this.V == null || (x5aVar = this.a0) == null || !x5aVar.a() || this.Z0 || motionEvent.getPointerCount() != 1) ? false : true;
        }
        if (this.T0) {
            int pointerCount = motionEvent.getPointerCount();
            vje vjeVar = this.c2;
            if (pointerCount > 1) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                vjeVar.d(obtain);
                obtain.recycle();
                this.T0 = false;
                return true;
            }
            if (actionMasked != 1 || (vjeVar.K && vjeVar.L)) {
                vjeVar.d(motionEvent);
            } else {
                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                obtain2.setAction(3);
                vjeVar.d(obtain2);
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
        b6a.c(path, fArr, createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f, createBitmap.getWidth() / 2.0f);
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
            y5a y5aVar = this.V;
            if (y5aVar != null) {
                y5aVar.A();
                this.V = null;
            }
        } else {
            this.g0 = true;
            this.V.A();
        }
        lmd lmdVar = this.c0;
        if (lmdVar != null && !this.g0) {
            lmdVar.d(!this.n0);
            this.c0 = null;
        }
        setScreenFlashEnabled(false);
        MediaController.x().W(false);
        S();
    }

    public final void r() {
        x5a x5aVar;
        if (this.e0 == null || this.f0 || this.V == null || (x5aVar = this.a0) == null) {
            return;
        }
        int i = x5aVar.a;
        if (i == 5) {
            j();
        } else if (i != 3) {
            return;
        }
        y5a y5aVar = this.V;
        boolean z = this.m0;
        boolean z2 = !z;
        y5aVar.getClass();
        y5a.E();
        int i2 = y5aVar.l0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            y5aVar.o.b("finish requested: state=" + dd9.B(y5aVar.l0) + ", includeAudio=" + z2 + ", durationMs=" + y5aVar.o() + ", trim=" + y5aVar.S + ".." + y5aVar.T);
            y5aVar.G = z2;
            if (y5aVar.l0 == 3) {
                y5aVar.N = y5aVar.o();
                y5aVar.F = true;
                y5aVar.h();
                y5aVar.i.removeCallbacks(y5aVar.f0);
                y5aVar.F(7);
                boolean b0 = y5aVar.l.b0();
                y5aVar.J = b0;
                if (!b0) {
                    y5aVar.l(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                y5aVar.C();
                y5aVar.F(7);
                y5aVar.j.execute(new mz7(y5aVar, y5aVar.c0, y5aVar.s() || z, y5aVar.d0, z2, y5aVar.s() ? 1 : 2, y5aVar.b0));
            }
            z3 = true;
        }
        this.f0 = z3;
    }

    public final void s() {
        if (this.G0) {
            vje vjeVar = this.c2;
            tje tjeVar = vjeVar.M;
            if (vjeVar.x) {
                vjeVar.x = false;
                vjeVar.removeCallbacks(tjeVar);
                vjeVar.postDelayed(tjeVar, 2000L);
                vjeVar.invalidate();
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
            this.i0.addUpdateListener(new z26(this, (byte) 3));
            this.i0.start();
        }
    }

    @Override // o36
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // o36
    public void setIsMessageTransition(boolean z) {
        this.x.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        tqd tqdVar = this.K;
        tqdVar.setAlpha(0.0f);
        ChatActivityEnterView.u9 = new WeakReference(tqdVar);
        g36 g36Var = this.x;
        g36Var.setAlpha(0.0f);
        g36Var.setScaleX(0.1f);
        g36Var.setScaleY(0.1f);
        g36Var.setTranslationX(0.0f);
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
            lk4.g(e, true);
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
        this.Q2.setInterpolator(c93.h);
        this.Q2.start();
    }

    public final boolean u() {
        y5a y5aVar;
        n4a n4aVar;
        if (this.c1 <= 0.001f && this.i1 <= 0.001f) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        return (uptimeMillis >= this.Q1 || !((y5aVar = this.V) == null || (n4aVar = y5aVar.l.v) == null || !n4aVar.J1)) && !this.O1 && uptimeMillis >= this.P1;
    }

    public final void v() {
        q();
        g36 g36Var = this.x;
        g36Var.setTranslationX(0.0f);
        this.B0 = 0.0f;
        f0();
        g36Var.setImageReceiver(null);
        MediaController.x().Z();
    }

    public final void w() {
        if (this.r0) {
            this.r0 = false;
            f36 f36Var = this.J;
            f36Var.invalidate();
            f36Var.animate().cancel();
            f36Var.animate().alpha(0.0f).setDuration(110L).setInterpolator(c93.j).start();
        }
    }

    public final void x(boolean z) {
        if (this.P0) {
            this.P0 = false;
            f36 f36Var = this.J;
            f36Var.animate().cancel();
            if (z) {
                f36Var.animate().alpha(0.0f).setStartDelay(0L).setDuration(100L).setInterpolator(c93.j).start();
            } else {
                f36Var.setAlpha(0.0f);
            }
        }
    }

    public final boolean y() {
        if (x3a.G(getContext())) {
            return true;
        }
        y5a y5aVar = this.V;
        if (y5aVar == null) {
            return false;
        }
        x3a x3aVar = y5aVar.l;
        int i = x3aVar.s1;
        if (!x3aVar.m0 || x3aVar.o0) {
            return i != 0 && i <= x3aVar.e;
        }
        return true;
    }

    public final boolean z() {
        x5a x5aVar = this.a0;
        if (x5aVar == null) {
            return false;
        }
        int i = x5aVar.a;
        return i == 4 || i == 5 || i == 6;
    }
}
