package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Property;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r extends mx5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ex5 E;
    public boolean E0;
    public final dx5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final no4 H;
    public int H0;
    public final no4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final po4 K;
    public boolean K0;
    public final int[] L;
    public final bx5 L0;
    public final Matrix M;
    public final xl4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public gy9 Q;
    public ey9 R;
    public fy9 S;
    public yx9 T;
    public nub U;
    public zoc V;
    public gx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final ix5 f;
    public final eb9 f0;
    public eb9 g0;
    public final int h;
    public eb9 h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final int n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final boolean r;
    public boolean r0;
    public final View s;
    public boolean s0;
    public boolean t0;
    public long u0;
    public int v0;
    public final fx5 w;
    public Bitmap w0;
    public final jx9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, ix5 ix5Var, ayb aybVar, boolean z) {
        super(context);
        this.h = glc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new bx5(this, (byte) 0);
        this.M0 = new xl4((Object) this, (byte) 11);
        this.f = ix5Var;
        this.n = ix5Var.getClassGuid();
        this.r = ix5Var.z();
        this.s = ix5Var.getFragmentView();
        setWillNotDraw(false);
        po4 po4Var = new po4(context, null, this, null);
        this.K = po4Var;
        po4Var.o = 0.5f;
        po4Var.n = po4.f(0.5f);
        po4Var.g();
        addView(po4Var.b, j3f.e(-1, -1, sv7.D1));
        fx5 fx5Var = new fx5(this, context);
        this.w = fx5Var;
        jx9 jx9Var = new jx9(context);
        this.x = jx9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ex5 ex5Var = new ex5(b, context, this);
        final byte b2 = 1;
        ex5Var.setOpaque(true);
        ex5Var.setClickable(true);
        ex5Var.setCameraDistance(bm.M(8000.0f));
        byte b3 = 6;
        ex5Var.setOutlineProvider(new sj(b3));
        ex5Var.setClipToOutline(true);
        this.E = ex5Var;
        frameLayout.addView(ex5Var, j3f.e(-1, -1, sv7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        dx5 dx5Var = new dx5(this, context, paint);
        this.F = dx5Var;
        dx5Var.setOutlineProvider(new sj((byte) 5));
        dx5Var.setClipToOutline(true);
        frameLayout.addView(dx5Var, j3f.e(-1, -1, sv7.D1));
        jx9Var.addView(frameLayout, j3f.d(-1, -1.0f, sv7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        fx5Var.addView(jx9Var, j3f.e(-1, -1, sv7.D1));
        int i = bm.v;
        addView(fx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(po4Var.c, j3f.e(-1, -1, sv7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, j3f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        no4 no4Var = new no4(context);
        this.H = no4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        no4Var.setScaleType(scaleType);
        no4Var.setContentDescription(ii6.M0(2131754747, null));
        linearLayout.addView(no4Var, j3f.o(44, 44));
        no4Var.setOnClickListener(new View.OnClickListener(this) { // from class: cx5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fy9 fy9Var;
                yx9 yx9Var;
                fy9 fy9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        gy9 gy9Var = rVar.Q;
                        if (gy9Var != null && (fy9Var = rVar.S) != null && (yx9Var = rVar.T) != null && fy9Var.a == 3 && !fy9Var.f && !rVar.q0) {
                            zx9 zx9Var = yx9Var.a;
                            zx9 zx9Var2 = zx9.a;
                            if (zx9Var == zx9Var2) {
                                zx9Var2 = zx9.b;
                            }
                            gy9Var.getClass();
                            gy9.v();
                            int i3 = gy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (gy9Var.s != zx9Var2) {
                                    gy9Var.m.b("camera facing requested: " + gy9Var.s + " -> " + zx9Var2 + ", state=" + qs9.A(gy9Var.b0));
                                    gy9Var.s = zx9Var2;
                                    int i4 = gy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        gy9Var.e();
                                        nw9 nw9Var = gy9Var.l;
                                        nw9Var.E = zx9Var2;
                                        Handler handler = nw9Var.n;
                                        if (!nw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ek9(nw9Var, zx9Var2, (byte) 26));
                                        }
                                        gy9Var.z = z2;
                                    }
                                    gy9Var.n();
                                    gy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        gy9 gy9Var2 = rVar.Q;
                        if (gy9Var2 != null && (fy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !fy9Var2.g;
                            nw9 nw9Var2 = gy9Var2.l;
                            gy9.v();
                            if (gy9Var2.b0 == 3 && !gy9Var2.z && (i2 = gy9Var2.c0) != 1) {
                                gy9Var2.x = z3;
                                if (i2 == 3) {
                                    gy9Var2.w(z3);
                                    nw9Var2.T(false);
                                } else {
                                    gy9Var2.w(false);
                                    nw9Var2.T(z3);
                                }
                                gy9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        no4 no4Var2 = new no4(context);
        this.I = no4Var2;
        no4Var2.setScaleType(scaleType);
        linearLayout.addView(no4Var2, j3f.o(44, 44));
        no4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: cx5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fy9 fy9Var;
                yx9 yx9Var;
                fy9 fy9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        gy9 gy9Var = rVar.Q;
                        if (gy9Var != null && (fy9Var = rVar.S) != null && (yx9Var = rVar.T) != null && fy9Var.a == 3 && !fy9Var.f && !rVar.q0) {
                            zx9 zx9Var = yx9Var.a;
                            zx9 zx9Var2 = zx9.a;
                            if (zx9Var == zx9Var2) {
                                zx9Var2 = zx9.b;
                            }
                            gy9Var.getClass();
                            gy9.v();
                            int i3 = gy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (gy9Var.s != zx9Var2) {
                                    gy9Var.m.b("camera facing requested: " + gy9Var.s + " -> " + zx9Var2 + ", state=" + qs9.A(gy9Var.b0));
                                    gy9Var.s = zx9Var2;
                                    int i4 = gy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        gy9Var.e();
                                        nw9 nw9Var = gy9Var.l;
                                        nw9Var.E = zx9Var2;
                                        Handler handler = nw9Var.n;
                                        if (!nw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ek9(nw9Var, zx9Var2, (byte) 26));
                                        }
                                        gy9Var.z = z2;
                                    }
                                    gy9Var.n();
                                    gy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        gy9 gy9Var2 = rVar.Q;
                        if (gy9Var2 != null && (fy9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !fy9Var2.g;
                            nw9 nw9Var2 = gy9Var2.l;
                            gy9.v();
                            if (gy9Var2.b0 == 3 && !gy9Var2.z && (i2 = gy9Var2.c0) != 1) {
                                gy9Var2.x = z3;
                                if (i2 == 3) {
                                    gy9Var2.w(z3);
                                    nw9Var2.T(false);
                                } else {
                                    gy9Var2.w(false);
                                    nw9Var2.T(z3);
                                }
                                gy9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        int M = bm.M(z ? 24.0f : 28.0f);
        this.P = M;
        eb9 eb9Var = new eb9(R.raw.roundcamera_flip, M, M);
        this.f0 = eb9Var;
        eb9Var.setCallback(no4Var);
        eb9Var.I(eb9Var.e[0] - 1);
        no4Var.setImageDrawable(eb9Var);
        A();
        if (!z) {
            po4Var.a(no4Var);
            po4Var.a(no4Var2);
        } else if (aybVar != null && !aybVar.a()) {
            no4Var.setInvert(0.6f);
            no4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, j3f.e(48, 48, 17));
        ex5Var.setOnTouchListener(new c7(this, b3));
        super.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getCameraFlipElapsedMs() {
        if (this.u0 == 0) {
            return 0L;
        }
        return Math.max(0L, SystemClock.elapsedRealtime() - this.u0);
    }

    private long getCurrentDurationMs() {
        fy9 fy9Var;
        gy9 gy9Var = this.Q;
        if (gy9Var == null || (fy9Var = this.S) == null) {
            return 0L;
        }
        return fy9Var.a == 3 ? gy9Var.j() : fy9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            bx5 bx5Var = this.L0;
            if (z) {
                tj2.d().a(30, bx5Var);
            } else {
                tj2.d().g(bx5Var);
            }
            if (this.d != z) {
                this.d = z;
                kx5 kx5Var = this.c;
                if (kx5Var == null || (ws1Var = ((gw1) ((yi9) kx5Var).a).a0) == null) {
                    return;
                }
                ws1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = bm.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        po4 po4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            po4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            po4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        fy9 fy9Var = this.S;
        int i = this.P;
        no4 no4Var = this.I;
        if (fy9Var == null || !fy9Var.g) {
            if (this.g0 == null) {
                eb9 eb9Var = new eb9(R.raw.roundcamera_flash_on, i, i);
                this.g0 = eb9Var;
                eb9Var.setCallback(no4Var);
            }
            no4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            eb9 eb9Var2 = new eb9(R.raw.roundcamera_flash_off, i, i);
            this.h0 = eb9Var2;
            eb9Var2.setCallback(no4Var);
        }
        no4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ws1 ws1Var;
        fy9 fy9Var = this.S;
        if (fy9Var != null) {
            long j = fy9Var.d;
            if (fy9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + fy9Var.b) - fy9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                kx5 kx5Var = this.c;
                if (kx5Var == null || (ws1Var = ((gw1) ((yi9) kx5Var).a).a0) == null || !ws1Var.Y1) {
                    return;
                }
                ws1Var.X1 = min;
                l02 l02Var = ws1Var.Z0;
                if (l02Var != null && l02Var.r) {
                    l02Var.h = min;
                    l02Var.invalidate();
                }
                g02 g02Var = ws1Var.a2;
                if (g02Var != null && g02Var.f) {
                    if (!g02Var.e) {
                        long j2 = g02Var.h;
                        if (j2 >= 0) {
                            if (!g02Var.c) {
                                g02Var.a = g02.a(Math.max(0L, min - j2));
                            }
                            g02Var.invalidate();
                        }
                    }
                    g02Var.h = min;
                    g02Var.a = 1.0f;
                    g02Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = ws1Var.Z1;
                if (slideTextView == null || !slideTextView.H || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void d() {
        fy9 fy9Var;
        zoc zocVar;
        if (this.Q == null || (fy9Var = this.S) == null || (zocVar = this.V) == null) {
            return;
        }
        long j = fy9Var.b;
        long max = Math.max(0L, zocVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        gy9 gy9Var = this.Q;
        gy9Var.getClass();
        gy9.v();
        if (gy9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(gy9Var.J, max));
            long max3 = Math.max(max2, Math.min(gy9Var.J, j));
            if (max3 - max2 >= Math.min(800L, gy9Var.J)) {
                gy9Var.L = max2;
                gy9Var.M = max3;
                r94 r94Var = gy9Var.X;
                if (r94Var != null) {
                    r94Var.k1(max2);
                }
                gy9Var.d.getClass();
                gy9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ex5 ex5Var = this.E;
        if (ex5Var.getWidth() > 0 && ex5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ex5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ex5Var.getWidth();
                float height = bitmap.getHeight() / ex5Var.getHeight();
                fArr[1] = (width / height) * fArr[1];
                fArr[2] = fArr[2] * width;
                fArr[3] = (height / width) * fArr[3];
                fArr[5] = fArr[5] * height;
                fArr[6] = fArr[6] / width;
                fArr[7] = fArr[7] / height;
                matrix.setValues(fArr);
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                new Canvas(createBitmap).drawBitmap(bitmap, matrix, this.O);
                bitmap.recycle();
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void f(boolean z) {
        gy9 gy9Var;
        if (p() || (gy9Var = this.Q) == null || !gy9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        nub nubVar = this.U;
        if (nubVar != null) {
            nubVar.d(true);
        }
        this.U = null;
        MediaController.y().W(false);
        w(false);
    }

    public final void g() {
        if (this.q0 || this.e0 != null) {
            this.v0++;
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.e0.cancel();
                this.e0 = null;
            }
            FrameLayout frameLayout = this.y;
            frameLayout.animate().cancel();
            frameLayout.animate().setListener(null);
            frameLayout.setRotationY(0.0f);
            this.q0 = false;
            this.r0 = false;
            this.s0 = false;
            this.t0 = false;
            n(false);
        }
    }

    @Override // mx5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // mx5
    public jx5 getCameraContainer() {
        return this.w;
    }

    @Override // mx5
    public RectF getCameraRect() {
        ex5 ex5Var = this.E;
        int[] iArr = this.L;
        ex5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], ex5Var.getWidth() + r2, ex5Var.getHeight() + iArr[1]);
    }

    @Override // mx5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // mx5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // mx5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        fy9 fy9Var;
        if (this.Q == null || (fy9Var = this.S) == null || fy9Var.a != 5) {
            return;
        }
        d();
        if (i == 0) {
            this.Q.r();
            return;
        }
        if (i == 1) {
            this.Q.p();
            return;
        }
        if (i == 2) {
            gy9 gy9Var = this.Q;
            long j = (long) (f * this.S.b);
            gy9Var.getClass();
            gy9.v();
            if (gy9Var.b0 != 5 || gy9Var.X == null) {
                return;
            }
            long j2 = gy9Var.L;
            gy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, gy9Var.M - 1), j)));
            gy9Var.d.getClass();
        }
    }

    public final zoc i(File file, long j, mub mubVar) {
        by9 by9Var;
        zoc zocVar = new zoc();
        zocVar.a = -1L;
        zocVar.b = -1L;
        zocVar.r = j;
        zocVar.q = Math.max(1L, mubVar == null ? file.length() : mubVar.a);
        zocVar.s = true;
        gy9 gy9Var = this.Q;
        zocVar.n = (gy9Var == null || (by9Var = gy9Var.v) == null) ? (byte) 30 : by9Var.a;
        ey9 ey9Var = this.R;
        short s = ey9Var == null ? (short) 480 : ey9Var.a;
        zocVar.h = s;
        zocVar.k = s;
        zocVar.i = s;
        zocVar.l = s;
        zocVar.o = file.getAbsolutePath();
        if (mubVar != null) {
            zocVar.w = mubVar.b;
            zocVar.x = mubVar.c;
            zocVar.y = mubVar.d;
            zocVar.z = mubVar.e;
        }
        return zocVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            gy9 gy9Var = this.Q;
            if (gy9Var != null) {
                gy9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        nub nubVar = this.U;
        if (nubVar != null && !this.b0) {
            nubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        fy9 fy9Var;
        if (this.W == null || this.a0 || this.Q == null || (fy9Var = this.S) == null) {
            return;
        }
        int i = fy9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        gy9 gy9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        gy9Var.getClass();
        gy9.v();
        int i2 = gy9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            gy9Var.m.b("finish requested: state=" + qs9.A(gy9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + gy9Var.j() + ", trim=" + gy9Var.L + ".." + gy9Var.M);
            gy9Var.C = z2;
            if (gy9Var.b0 == 3) {
                gy9Var.J = gy9Var.j();
                gy9Var.B = true;
                gy9Var.e();
                gy9Var.i.removeCallbacks(gy9Var.Y);
                gy9Var.x(7);
                boolean Y = gy9Var.l.Y();
                gy9Var.F = Y;
                if (!Y) {
                    gy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                gy9Var.t();
                gy9Var.x(7);
                gy9Var.j.execute(new sx9(gy9Var, gy9Var.V, gy9Var.l() || z, gy9Var.W, z2, gy9Var.l() ? 1 : 2, gy9Var.U));
            }
            z3 = true;
        }
        this.a0 = z3;
    }

    public final void l() {
        if (this.E0) {
            this.E0 = false;
            this.C0 = -1;
            this.D0 = -1;
            if (this.Q == null) {
                return;
            }
            ValueAnimator valueAnimator = this.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.B0, 0.0f);
            this.d0 = ofFloat;
            ofFloat.setDuration(350L);
            this.d0.addUpdateListener(new ax5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        fx5 fx5Var = this.w;
        fx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        fx5Var.setTranslationY(0.0f + this.y0);
        fx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            dx5 dx5Var = this.F;
            dx5Var.animate().cancel();
            if (z) {
                dx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                dx5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            dx5 dx5Var = this.F;
            dx5Var.invalidate();
            dx5Var.animate().cancel();
            dx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
        }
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

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ((float) (View.MeasureSpec.getSize(i2) - getPaddingBottom())) > ((float) View.MeasureSpec.getSize(i)) * 1.3f ? bm.v : bm.u;
        if (this.H0 != i3) {
            this.H0 = i3;
            fx5 fx5Var = this.w;
            fx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            fx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        po4 po4Var = this.K;
        po4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        po4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        gy9 gy9Var;
        fy9 fy9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (gy9Var = this.Q) == null || (fy9Var = this.S) == null) {
            return;
        }
        if (fy9Var.a == 3) {
            r();
        } else if (fy9Var.e) {
            gy9Var.p();
        }
    }

    public final boolean p() {
        gy9 gy9Var;
        if (this.W == null || !this.a0 || (gy9Var = this.Q) == null) {
            return false;
        }
        gy9.v();
        int i = gy9Var.b0;
        new fy9(i, gy9Var.J, gy9Var.K, gy9Var.r, gy9Var.A, gy9Var.z, gy9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            cg4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        fy9 fy9Var;
        if (this.Q == null || (fy9Var = this.S) == null || fy9Var.a != 3) {
            return;
        }
        s(2);
        this.Q.q();
    }

    public final void s(int i) {
        if (this.k0 && i == 2) {
            return;
        }
        this.k0 = true;
        sv7.f(this.h).k(sv7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // mx5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // mx5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        fx5 fx5Var = this.w;
        fx5Var.setAlpha(0.0f);
        fx5Var.setScaleX(0.1f);
        fx5Var.setScaleY(0.1f);
        fx5Var.setTranslationX(0.0f);
        ImageView imageView = this.J;
        imageView.setAlpha(0.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
        this.x.getPaint().setAlpha(0);
        try {
            Activity activity = (Activity) getContext();
            if (i == 0) {
                activity.getWindow().addFlags(128);
            } else {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ex5 ex5Var = this.E;
        if (!ex5Var.isAvailable() || (bitmap = ex5Var.getBitmap(sv7.J2, sv7.J2)) == null) {
            return;
        }
        try {
            if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0 || bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() / 2) == 0) {
                if (bitmap != bitmap2) {
                    return;
                } else {
                    return;
                }
            }
            bitmap = e(bitmap);
            Utilities.stackBlurBitmap(bitmap, 15);
            Bitmap bitmap3 = this.w0;
            this.w0 = bitmap;
            if (bitmap3 != null && bitmap3 != bitmap && !bitmap3.isRecycled()) {
                bitmap3.recycle();
            }
            if (z) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "icthumb.jpg"));
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Throwable unused) {
                }
            }
            if (bitmap != this.w0) {
                bitmap.recycle();
            }
        } finally {
            if (bitmap != this.w0) {
                bitmap.recycle();
            }
        }
    }

    public final void u(int i, int i2, int i3, long j, long j2, boolean z) {
        if (this.Q == null || this.S == null) {
            return;
        }
        if (i == 3) {
            r();
            return;
        }
        if ((i == 1 || i == 4) && this.W == null) {
            long currentDurationMs = getCurrentDurationMs();
            if (currentDurationMs < 800) {
                sv7.f(this.h).k(sv7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new gx5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(sv7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        dx5 dx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                dx5Var.setImageBitmap(bitmap);
            } else {
                dx5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            dx5Var.animate().cancel();
            dx5Var.setAlpha(1.0f);
            dx5Var.invalidate();
        }
        this.U = new nub(this.h, this.r);
        this.R = (ey9) usd.b.a();
        xx9 xx9Var = new xx9(getContext(), this.E);
        xx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        xx9Var.d = (zx9) usd.g.a();
        xx9Var.e = this.R;
        xx9Var.h = usd.e.a();
        xx9Var.f = (ay9) usd.c.a();
        xx9Var.g = (by9) usd.d.a();
        xx9Var.i = usd.f.a();
        xx9Var.j = this.r;
        xl4 xl4Var = this.M0;
        xx9Var.k = xl4Var;
        nub nubVar = this.U;
        xx9Var.l = nubVar;
        xx9Var.m = new a65((Object) this, (byte) 13);
        if (xx9Var.d == null) {
            trb.b("Initial camera is required");
            return;
        }
        if (xx9Var.e == null) {
            trb.b("Output resolution is required");
            return;
        }
        if (xx9Var.h <= 0) {
            trb.b("Video bitrate is required");
            return;
        }
        if (xx9Var.f == null) {
            trb.b("Camera resolution is required");
            return;
        }
        if (xx9Var.g == null) {
            trb.b("Frame rate is required");
            return;
        }
        if (xl4Var == null) {
            trb.b("Session listener is required");
            return;
        }
        if (nubVar == null) {
            trb.b("Output listener is required");
            return;
        }
        this.Q = new gy9(xx9Var);
        MediaController.y().W(true);
        gy9 gy9Var = this.Q;
        gy9Var.getClass();
        gy9.v();
        if (gy9Var.b0 == 1) {
            try {
                gy9Var.m.b("start requested");
                gy9Var.c(true);
                gy9Var.x(2);
                gy9Var.l.X(gy9Var.V, 0L, gy9Var.s);
            } catch (Exception e) {
                gy9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        hx5 hx5Var = this.a;
        if (hx5Var != null) {
            ((om1) hx5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        fx5 fx5Var = this.w;
        if (z && !this.n0) {
            fx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            fx5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.x0) <= 300) ? 0.0f : bm.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 0.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new ax5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(fx5Var, (Property<fx5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(fx5Var, (Property<fx5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(fx5Var, (Property<fx5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(fx5Var, (Property<fx5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new qx4((Object) this, (byte) 12));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            sv7.e().k(sv7.m1, 512);
        }
    }

    public final void y() {
        fy9 fy9Var;
        gy9 gy9Var = this.Q;
        if (gy9Var == null || (fy9Var = this.S) == null) {
            return;
        }
        int i = fy9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            gy9.v();
            if (gy9Var.b0 != 5 || gy9Var.M - gy9Var.L >= gy9Var.r) {
                return;
            }
            gy9Var.R++;
            gy9Var.E = false;
            gy9Var.m.b("resume requested: trim=" + gy9Var.L + ".." + gy9Var.M + ", sourceDurationMs=" + gy9Var.J);
            gy9Var.t();
            gy9Var.x(6);
            gy9Var.j.execute(new jh7((Object) gy9Var, gy9Var.l(), (Object) gy9Var.V, (Object) gy9Var.U, (Object) gy9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        yx9 yx9Var;
        fy9 fy9Var = this.S;
        boolean z = false;
        boolean z2 = (fy9Var == null || fy9Var.a != 3 || fy9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (yx9Var = this.T) != null && yx9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
