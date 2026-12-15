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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r extends lx5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final dx5 E;
    public boolean E0;
    public final cx5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final mo4 H;
    public int H0;
    public final mo4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final oo4 K;
    public boolean K0;
    public final int[] L;
    public final ax5 L0;
    public final Matrix M;
    public final wl4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public fy9 Q;
    public dy9 R;
    public ey9 S;
    public xx9 T;
    public lub U;
    public xoc V;
    public fx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final hx5 f;
    public final db9 f0;
    public db9 g0;
    public final int h;
    public db9 h0;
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
    public final ex5 w;
    public Bitmap w0;
    public final ix9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, hx5 hx5Var, yxb yxbVar, boolean z) {
        super(context);
        this.h = dlc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new ax5(this, (byte) 0);
        this.M0 = new wl4((Object) this, (byte) 11);
        this.f = hx5Var;
        this.n = hx5Var.getClassGuid();
        this.r = hx5Var.z();
        this.s = hx5Var.getFragmentView();
        setWillNotDraw(false);
        oo4 oo4Var = new oo4(context, null, this, null);
        this.K = oo4Var;
        oo4Var.o = 0.5f;
        oo4Var.n = oo4.f(0.5f);
        oo4Var.g();
        addView(oo4Var.b, h3f.e(-1, -1, rv7.D1));
        ex5 ex5Var = new ex5(this, context);
        this.w = ex5Var;
        ix9 ix9Var = new ix9(context);
        this.x = ix9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        dx5 dx5Var = new dx5(b, context, this);
        final byte b2 = 1;
        dx5Var.setOpaque(true);
        dx5Var.setClickable(true);
        dx5Var.setCameraDistance(bm.M(8000.0f));
        byte b3 = 6;
        dx5Var.setOutlineProvider(new sj(b3));
        dx5Var.setClipToOutline(true);
        this.E = dx5Var;
        frameLayout.addView(dx5Var, h3f.e(-1, -1, rv7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        cx5 cx5Var = new cx5(this, context, paint);
        this.F = cx5Var;
        cx5Var.setOutlineProvider(new sj((byte) 5));
        cx5Var.setClipToOutline(true);
        frameLayout.addView(cx5Var, h3f.e(-1, -1, rv7.D1));
        ix9Var.addView(frameLayout, h3f.d(-1, -1.0f, rv7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        ex5Var.addView(ix9Var, h3f.e(-1, -1, rv7.D1));
        int i = bm.v;
        addView(ex5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(oo4Var.c, h3f.e(-1, -1, rv7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, h3f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        mo4 mo4Var = new mo4(context);
        this.H = mo4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        mo4Var.setScaleType(scaleType);
        mo4Var.setContentDescription(hi6.M0(2131754747, null));
        linearLayout.addView(mo4Var, h3f.o(44, 44));
        mo4Var.setOnClickListener(new View.OnClickListener(this) { // from class: bx5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ey9 ey9Var;
                xx9 xx9Var;
                ey9 ey9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        fy9 fy9Var = rVar.Q;
                        if (fy9Var != null && (ey9Var = rVar.S) != null && (xx9Var = rVar.T) != null && ey9Var.a == 3 && !ey9Var.f && !rVar.q0) {
                            yx9 yx9Var = xx9Var.a;
                            yx9 yx9Var2 = yx9.a;
                            if (yx9Var == yx9Var2) {
                                yx9Var2 = yx9.b;
                            }
                            fy9Var.getClass();
                            fy9.v();
                            int i3 = fy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (fy9Var.s != yx9Var2) {
                                    fy9Var.m.b("camera facing requested: " + fy9Var.s + " -> " + yx9Var2 + ", state=" + ps9.A(fy9Var.b0));
                                    fy9Var.s = yx9Var2;
                                    int i4 = fy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        fy9Var.e();
                                        mw9 mw9Var = fy9Var.l;
                                        mw9Var.E = yx9Var2;
                                        Handler handler = mw9Var.n;
                                        if (!mw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new dk9(mw9Var, yx9Var2, (byte) 26));
                                        }
                                        fy9Var.z = z2;
                                    }
                                    fy9Var.n();
                                    fy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        fy9 fy9Var2 = rVar.Q;
                        if (fy9Var2 != null && (ey9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ey9Var2.g;
                            mw9 mw9Var2 = fy9Var2.l;
                            fy9.v();
                            if (fy9Var2.b0 == 3 && !fy9Var2.z && (i2 = fy9Var2.c0) != 1) {
                                fy9Var2.x = z3;
                                if (i2 == 3) {
                                    fy9Var2.w(z3);
                                    mw9Var2.T(false);
                                } else {
                                    fy9Var2.w(false);
                                    mw9Var2.T(z3);
                                }
                                fy9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        mo4 mo4Var2 = new mo4(context);
        this.I = mo4Var2;
        mo4Var2.setScaleType(scaleType);
        linearLayout.addView(mo4Var2, h3f.o(44, 44));
        mo4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bx5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ey9 ey9Var;
                xx9 xx9Var;
                ey9 ey9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        fy9 fy9Var = rVar.Q;
                        if (fy9Var != null && (ey9Var = rVar.S) != null && (xx9Var = rVar.T) != null && ey9Var.a == 3 && !ey9Var.f && !rVar.q0) {
                            yx9 yx9Var = xx9Var.a;
                            yx9 yx9Var2 = yx9.a;
                            if (yx9Var == yx9Var2) {
                                yx9Var2 = yx9.b;
                            }
                            fy9Var.getClass();
                            fy9.v();
                            int i3 = fy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (fy9Var.s != yx9Var2) {
                                    fy9Var.m.b("camera facing requested: " + fy9Var.s + " -> " + yx9Var2 + ", state=" + ps9.A(fy9Var.b0));
                                    fy9Var.s = yx9Var2;
                                    int i4 = fy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        fy9Var.e();
                                        mw9 mw9Var = fy9Var.l;
                                        mw9Var.E = yx9Var2;
                                        Handler handler = mw9Var.n;
                                        if (!mw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new dk9(mw9Var, yx9Var2, (byte) 26));
                                        }
                                        fy9Var.z = z2;
                                    }
                                    fy9Var.n();
                                    fy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        fy9 fy9Var2 = rVar.Q;
                        if (fy9Var2 != null && (ey9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !ey9Var2.g;
                            mw9 mw9Var2 = fy9Var2.l;
                            fy9.v();
                            if (fy9Var2.b0 == 3 && !fy9Var2.z && (i2 = fy9Var2.c0) != 1) {
                                fy9Var2.x = z3;
                                if (i2 == 3) {
                                    fy9Var2.w(z3);
                                    mw9Var2.T(false);
                                } else {
                                    fy9Var2.w(false);
                                    mw9Var2.T(z3);
                                }
                                fy9Var2.o();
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
        db9 db9Var = new db9(R.raw.roundcamera_flip, M, M);
        this.f0 = db9Var;
        db9Var.setCallback(mo4Var);
        db9Var.I(db9Var.e[0] - 1);
        mo4Var.setImageDrawable(db9Var);
        A();
        if (!z) {
            oo4Var.a(mo4Var);
            oo4Var.a(mo4Var2);
        } else if (yxbVar != null && !yxbVar.a()) {
            mo4Var.setInvert(0.6f);
            mo4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, h3f.e(48, 48, 17));
        dx5Var.setOnTouchListener(new c7(this, b3));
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
        ey9 ey9Var;
        fy9 fy9Var = this.Q;
        if (fy9Var == null || (ey9Var = this.S) == null) {
            return 0L;
        }
        return ey9Var.a == 3 ? fy9Var.j() : ey9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            ax5 ax5Var = this.L0;
            if (z) {
                tj2.d().a(30, ax5Var);
            } else {
                tj2.d().g(ax5Var);
            }
            if (this.d != z) {
                this.d = z;
                jx5 jx5Var = this.c;
                if (jx5Var == null || (ws1Var = ((gw1) ((xi9) jx5Var).a).a0) == null) {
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
        oo4 oo4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            oo4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            oo4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        ey9 ey9Var = this.S;
        int i = this.P;
        mo4 mo4Var = this.I;
        if (ey9Var == null || !ey9Var.g) {
            if (this.g0 == null) {
                db9 db9Var = new db9(R.raw.roundcamera_flash_on, i, i);
                this.g0 = db9Var;
                db9Var.setCallback(mo4Var);
            }
            mo4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            db9 db9Var2 = new db9(R.raw.roundcamera_flash_off, i, i);
            this.h0 = db9Var2;
            db9Var2.setCallback(mo4Var);
        }
        mo4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ws1 ws1Var;
        ey9 ey9Var = this.S;
        if (ey9Var != null) {
            long j = ey9Var.d;
            if (ey9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + ey9Var.b) - ey9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                jx5 jx5Var = this.c;
                if (jx5Var == null || (ws1Var = ((gw1) ((xi9) jx5Var).a).a0) == null || !ws1Var.Y1) {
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
        ey9 ey9Var;
        xoc xocVar;
        if (this.Q == null || (ey9Var = this.S) == null || (xocVar = this.V) == null) {
            return;
        }
        long j = ey9Var.b;
        long max = Math.max(0L, xocVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        fy9 fy9Var = this.Q;
        fy9Var.getClass();
        fy9.v();
        if (fy9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(fy9Var.J, max));
            long max3 = Math.max(max2, Math.min(fy9Var.J, j));
            if (max3 - max2 >= Math.min(800L, fy9Var.J)) {
                fy9Var.L = max2;
                fy9Var.M = max3;
                q94 q94Var = fy9Var.X;
                if (q94Var != null) {
                    q94Var.k1(max2);
                }
                fy9Var.d.getClass();
                fy9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        dx5 dx5Var = this.E;
        if (dx5Var.getWidth() > 0 && dx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            dx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / dx5Var.getWidth();
                float height = bitmap.getHeight() / dx5Var.getHeight();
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
        fy9 fy9Var;
        if (p() || (fy9Var = this.Q) == null || !fy9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        lub lubVar = this.U;
        if (lubVar != null) {
            lubVar.d(true);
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

    @Override // lx5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // lx5
    public ix5 getCameraContainer() {
        return this.w;
    }

    @Override // lx5
    public RectF getCameraRect() {
        dx5 dx5Var = this.E;
        int[] iArr = this.L;
        dx5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], dx5Var.getWidth() + r2, dx5Var.getHeight() + iArr[1]);
    }

    @Override // lx5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // lx5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // lx5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        ey9 ey9Var;
        if (this.Q == null || (ey9Var = this.S) == null || ey9Var.a != 5) {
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
            fy9 fy9Var = this.Q;
            long j = (long) (f * this.S.b);
            fy9Var.getClass();
            fy9.v();
            if (fy9Var.b0 != 5 || fy9Var.X == null) {
                return;
            }
            long j2 = fy9Var.L;
            fy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, fy9Var.M - 1), j)));
            fy9Var.d.getClass();
        }
    }

    public final xoc i(File file, long j, kub kubVar) {
        ay9 ay9Var;
        xoc xocVar = new xoc();
        xocVar.a = -1L;
        xocVar.b = -1L;
        xocVar.r = j;
        xocVar.q = Math.max(1L, kubVar == null ? file.length() : kubVar.a);
        xocVar.s = true;
        fy9 fy9Var = this.Q;
        xocVar.n = (fy9Var == null || (ay9Var = fy9Var.v) == null) ? (byte) 30 : ay9Var.a;
        dy9 dy9Var = this.R;
        short s = dy9Var == null ? (short) 480 : dy9Var.a;
        xocVar.h = s;
        xocVar.k = s;
        xocVar.i = s;
        xocVar.l = s;
        xocVar.o = file.getAbsolutePath();
        if (kubVar != null) {
            xocVar.w = kubVar.b;
            xocVar.x = kubVar.c;
            xocVar.y = kubVar.d;
            xocVar.z = kubVar.e;
        }
        return xocVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            fy9 fy9Var = this.Q;
            if (fy9Var != null) {
                fy9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        lub lubVar = this.U;
        if (lubVar != null && !this.b0) {
            lubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        ey9 ey9Var;
        if (this.W == null || this.a0 || this.Q == null || (ey9Var = this.S) == null) {
            return;
        }
        int i = ey9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        fy9 fy9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        fy9Var.getClass();
        fy9.v();
        int i2 = fy9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            fy9Var.m.b("finish requested: state=" + ps9.A(fy9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + fy9Var.j() + ", trim=" + fy9Var.L + ".." + fy9Var.M);
            fy9Var.C = z2;
            if (fy9Var.b0 == 3) {
                fy9Var.J = fy9Var.j();
                fy9Var.B = true;
                fy9Var.e();
                fy9Var.i.removeCallbacks(fy9Var.Y);
                fy9Var.x(7);
                boolean Y = fy9Var.l.Y();
                fy9Var.F = Y;
                if (!Y) {
                    fy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                fy9Var.t();
                fy9Var.x(7);
                fy9Var.j.execute(new rx9(fy9Var, fy9Var.V, fy9Var.l() || z, fy9Var.W, z2, fy9Var.l() ? 1 : 2, fy9Var.U));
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
            this.d0.addUpdateListener(new zw5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        ex5 ex5Var = this.w;
        ex5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        ex5Var.setTranslationY(0.0f + this.y0);
        ex5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            cx5 cx5Var = this.F;
            cx5Var.animate().cancel();
            if (z) {
                cx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                cx5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            cx5 cx5Var = this.F;
            cx5Var.invalidate();
            cx5Var.animate().cancel();
            cx5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            ex5 ex5Var = this.w;
            ex5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            ex5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        oo4 oo4Var = this.K;
        oo4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        oo4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        fy9 fy9Var;
        ey9 ey9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (fy9Var = this.Q) == null || (ey9Var = this.S) == null) {
            return;
        }
        if (ey9Var.a == 3) {
            r();
        } else if (ey9Var.e) {
            fy9Var.p();
        }
    }

    public final boolean p() {
        fy9 fy9Var;
        if (this.W == null || !this.a0 || (fy9Var = this.Q) == null) {
            return false;
        }
        fy9.v();
        int i = fy9Var.b0;
        new ey9(i, fy9Var.J, fy9Var.K, fy9Var.r, fy9Var.A, fy9Var.z, fy9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            bg4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        ey9 ey9Var;
        if (this.Q == null || (ey9Var = this.S) == null || ey9Var.a != 3) {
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
        rv7.f(this.h).k(rv7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // lx5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // lx5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        ex5 ex5Var = this.w;
        ex5Var.setAlpha(0.0f);
        ex5Var.setScaleX(0.1f);
        ex5Var.setScaleY(0.1f);
        ex5Var.setTranslationX(0.0f);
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
            bg4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        dx5 dx5Var = this.E;
        if (!dx5Var.isAvailable() || (bitmap = dx5Var.getBitmap(rv7.J2, rv7.J2)) == null) {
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
                rv7.f(this.h).k(rv7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new fx5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(rv7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        cx5 cx5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                cx5Var.setImageBitmap(bitmap);
            } else {
                cx5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            cx5Var.animate().cancel();
            cx5Var.setAlpha(1.0f);
            cx5Var.invalidate();
        }
        this.U = new lub(this.h, this.r);
        this.R = (dy9) ssd.b.a();
        wx9 wx9Var = new wx9(getContext(), this.E);
        wx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        wx9Var.d = (yx9) ssd.g.a();
        wx9Var.e = this.R;
        wx9Var.h = ssd.e.a();
        wx9Var.f = (zx9) ssd.c.a();
        wx9Var.g = (ay9) ssd.d.a();
        wx9Var.i = ssd.f.a();
        wx9Var.j = this.r;
        wl4 wl4Var = this.M0;
        wx9Var.k = wl4Var;
        lub lubVar = this.U;
        wx9Var.l = lubVar;
        wx9Var.m = new z55((Object) this, (byte) 13);
        if (wx9Var.d == null) {
            prb.b("Initial camera is required");
            return;
        }
        if (wx9Var.e == null) {
            prb.b("Output resolution is required");
            return;
        }
        if (wx9Var.h <= 0) {
            prb.b("Video bitrate is required");
            return;
        }
        if (wx9Var.f == null) {
            prb.b("Camera resolution is required");
            return;
        }
        if (wx9Var.g == null) {
            prb.b("Frame rate is required");
            return;
        }
        if (wl4Var == null) {
            prb.b("Session listener is required");
            return;
        }
        if (lubVar == null) {
            prb.b("Output listener is required");
            return;
        }
        this.Q = new fy9(wx9Var);
        MediaController.y().W(true);
        fy9 fy9Var = this.Q;
        fy9Var.getClass();
        fy9.v();
        if (fy9Var.b0 == 1) {
            try {
                fy9Var.m.b("start requested");
                fy9Var.c(true);
                fy9Var.x(2);
                fy9Var.l.X(fy9Var.V, 0L, fy9Var.s);
            } catch (Exception e) {
                fy9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        gx5 gx5Var = this.a;
        if (gx5Var != null) {
            ((om1) gx5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        ex5 ex5Var = this.w;
        if (z && !this.n0) {
            ex5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            ex5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new zw5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(ex5Var, (Property<ex5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(ex5Var, (Property<ex5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ex5Var, (Property<ex5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(ex5Var, (Property<ex5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new px4((Object) this, (byte) 12));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            rv7.e().k(rv7.m1, 512);
        }
    }

    public final void y() {
        ey9 ey9Var;
        fy9 fy9Var = this.Q;
        if (fy9Var == null || (ey9Var = this.S) == null) {
            return;
        }
        int i = ey9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            fy9.v();
            if (fy9Var.b0 != 5 || fy9Var.M - fy9Var.L >= fy9Var.r) {
                return;
            }
            fy9Var.R++;
            fy9Var.E = false;
            fy9Var.m.b("resume requested: trim=" + fy9Var.L + ".." + fy9Var.M + ", sourceDurationMs=" + fy9Var.J);
            fy9Var.t();
            fy9Var.x(6);
            fy9Var.j.execute(new ih7((Object) fy9Var, fy9Var.l(), (Object) fy9Var.V, (Object) fy9Var.U, (Object) fy9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        xx9 xx9Var;
        ey9 ey9Var = this.S;
        boolean z = false;
        boolean z2 = (ey9Var == null || ey9Var.a != 3 || ey9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (xx9Var = this.T) != null && xx9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
