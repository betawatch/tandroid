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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r extends jx5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final bx5 E;
    public boolean E0;
    public final ax5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final ko4 H;
    public int H0;
    public final ko4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final mo4 K;
    public boolean K0;
    public final int[] L;
    public final yw5 L0;
    public final Matrix M;
    public final ul4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public cy9 Q;
    public ay9 R;
    public by9 S;
    public ux9 T;
    public eub U;
    public qoc V;
    public dx5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final fx5 f;
    public final ab9 f0;
    public ab9 g0;
    public final int h;
    public ab9 h0;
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
    public final cx5 w;
    public Bitmap w0;
    public final fx9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, fx5 fx5Var, rxb rxbVar, boolean z) {
        super(context);
        this.h = wkc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new yw5(this, (byte) 0);
        this.M0 = new ul4((Object) this, (byte) 11);
        this.f = fx5Var;
        this.n = fx5Var.getClassGuid();
        this.r = fx5Var.z();
        this.s = fx5Var.getFragmentView();
        setWillNotDraw(false);
        mo4 mo4Var = new mo4(context, null, this, null);
        this.K = mo4Var;
        mo4Var.o = 0.5f;
        mo4Var.n = mo4.f(0.5f);
        mo4Var.g();
        addView(mo4Var.b, x2f.e(-1, -1, ov7.D1));
        cx5 cx5Var = new cx5(this, context);
        this.w = cx5Var;
        fx9 fx9Var = new fx9(context);
        this.x = fx9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        bx5 bx5Var = new bx5(b, context, this);
        final byte b2 = 1;
        bx5Var.setOpaque(true);
        bx5Var.setClickable(true);
        bx5Var.setCameraDistance(bm.M(8000.0f));
        byte b3 = 6;
        bx5Var.setOutlineProvider(new sj(b3));
        bx5Var.setClipToOutline(true);
        this.E = bx5Var;
        frameLayout.addView(bx5Var, x2f.e(-1, -1, ov7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        ax5 ax5Var = new ax5(this, context, paint);
        this.F = ax5Var;
        ax5Var.setOutlineProvider(new sj((byte) 5));
        ax5Var.setClipToOutline(true);
        frameLayout.addView(ax5Var, x2f.e(-1, -1, ov7.D1));
        fx9Var.addView(frameLayout, x2f.d(-1, -1.0f, ov7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        cx5Var.addView(fx9Var, x2f.e(-1, -1, ov7.D1));
        int i = bm.v;
        addView(cx5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(mo4Var.c, x2f.e(-1, -1, ov7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
        addView(linearLayout, x2f.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ko4 ko4Var = new ko4(context);
        this.H = ko4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ko4Var.setScaleType(scaleType);
        ko4Var.setContentDescription(fi6.M0(2131754747, null));
        linearLayout.addView(ko4Var, x2f.o(44, 44));
        ko4Var.setOnClickListener(new View.OnClickListener(this) { // from class: zw5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                by9 by9Var;
                ux9 ux9Var;
                by9 by9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        cy9 cy9Var = rVar.Q;
                        if (cy9Var != null && (by9Var = rVar.S) != null && (ux9Var = rVar.T) != null && by9Var.a == 3 && !by9Var.f && !rVar.q0) {
                            vx9 vx9Var = ux9Var.a;
                            vx9 vx9Var2 = vx9.a;
                            if (vx9Var == vx9Var2) {
                                vx9Var2 = vx9.b;
                            }
                            cy9Var.getClass();
                            cy9.v();
                            int i3 = cy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cy9Var.s != vx9Var2) {
                                    cy9Var.m.b("camera facing requested: " + cy9Var.s + " -> " + vx9Var2 + ", state=" + ms9.A(cy9Var.b0));
                                    cy9Var.s = vx9Var2;
                                    int i4 = cy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cy9Var.e();
                                        jw9 jw9Var = cy9Var.l;
                                        jw9Var.E = vx9Var2;
                                        Handler handler = jw9Var.n;
                                        if (!jw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ak9(jw9Var, vx9Var2, (byte) 25));
                                        }
                                        cy9Var.z = z2;
                                    }
                                    cy9Var.n();
                                    cy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        cy9 cy9Var2 = rVar.Q;
                        if (cy9Var2 != null && (by9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !by9Var2.g;
                            jw9 jw9Var2 = cy9Var2.l;
                            cy9.v();
                            if (cy9Var2.b0 == 3 && !cy9Var2.z && (i2 = cy9Var2.c0) != 1) {
                                cy9Var2.x = z3;
                                if (i2 == 3) {
                                    cy9Var2.w(z3);
                                    jw9Var2.T(false);
                                } else {
                                    cy9Var2.w(false);
                                    jw9Var2.T(z3);
                                }
                                cy9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ko4 ko4Var2 = new ko4(context);
        this.I = ko4Var2;
        ko4Var2.setScaleType(scaleType);
        linearLayout.addView(ko4Var2, x2f.o(44, 44));
        ko4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: zw5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                by9 by9Var;
                ux9 ux9Var;
                by9 by9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        cy9 cy9Var = rVar.Q;
                        if (cy9Var != null && (by9Var = rVar.S) != null && (ux9Var = rVar.T) != null && by9Var.a == 3 && !by9Var.f && !rVar.q0) {
                            vx9 vx9Var = ux9Var.a;
                            vx9 vx9Var2 = vx9.a;
                            if (vx9Var == vx9Var2) {
                                vx9Var2 = vx9.b;
                            }
                            cy9Var.getClass();
                            cy9.v();
                            int i3 = cy9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (cy9Var.s != vx9Var2) {
                                    cy9Var.m.b("camera facing requested: " + cy9Var.s + " -> " + vx9Var2 + ", state=" + ms9.A(cy9Var.b0));
                                    cy9Var.s = vx9Var2;
                                    int i4 = cy9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        cy9Var.e();
                                        jw9 jw9Var = cy9Var.l;
                                        jw9Var.E = vx9Var2;
                                        Handler handler = jw9Var.n;
                                        if (!jw9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ak9(jw9Var, vx9Var2, (byte) 25));
                                        }
                                        cy9Var.z = z2;
                                    }
                                    cy9Var.n();
                                    cy9Var.o();
                                }
                                rVar.f0.I(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        cy9 cy9Var2 = rVar.Q;
                        if (cy9Var2 != null && (by9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !by9Var2.g;
                            jw9 jw9Var2 = cy9Var2.l;
                            cy9.v();
                            if (cy9Var2.b0 == 3 && !cy9Var2.z && (i2 = cy9Var2.c0) != 1) {
                                cy9Var2.x = z3;
                                if (i2 == 3) {
                                    cy9Var2.w(z3);
                                    jw9Var2.T(false);
                                } else {
                                    cy9Var2.w(false);
                                    jw9Var2.T(z3);
                                }
                                cy9Var2.o();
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
        ab9 ab9Var = new ab9(R.raw.roundcamera_flip, M, M);
        this.f0 = ab9Var;
        ab9Var.setCallback(ko4Var);
        ab9Var.I(ab9Var.e[0] - 1);
        ko4Var.setImageDrawable(ab9Var);
        A();
        if (!z) {
            mo4Var.a(ko4Var);
            mo4Var.a(ko4Var2);
        } else if (rxbVar != null && !rxbVar.a()) {
            ko4Var.setInvert(0.6f);
            ko4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, x2f.e(48, 48, 17));
        bx5Var.setOnTouchListener(new c7(this, b3));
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
        by9 by9Var;
        cy9 cy9Var = this.Q;
        if (cy9Var == null || (by9Var = this.S) == null) {
            return 0L;
        }
        return by9Var.a == 3 ? cy9Var.j() : by9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        ws1 ws1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            yw5 yw5Var = this.L0;
            if (z) {
                tj2.d().a(30, yw5Var);
            } else {
                tj2.d().g(yw5Var);
            }
            if (this.d != z) {
                this.d = z;
                hx5 hx5Var = this.c;
                if (hx5Var == null || (ws1Var = ((gw1) ((ui9) hx5Var).a).a0) == null) {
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
        mo4 mo4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            mo4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            mo4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        by9 by9Var = this.S;
        int i = this.P;
        ko4 ko4Var = this.I;
        if (by9Var == null || !by9Var.g) {
            if (this.g0 == null) {
                ab9 ab9Var = new ab9(R.raw.roundcamera_flash_on, i, i);
                this.g0 = ab9Var;
                ab9Var.setCallback(ko4Var);
            }
            ko4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            ab9 ab9Var2 = new ab9(R.raw.roundcamera_flash_off, i, i);
            this.h0 = ab9Var2;
            ab9Var2.setCallback(ko4Var);
        }
        ko4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        ws1 ws1Var;
        by9 by9Var = this.S;
        if (by9Var != null) {
            long j = by9Var.d;
            if (by9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + by9Var.b) - by9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                hx5 hx5Var = this.c;
                if (hx5Var == null || (ws1Var = ((gw1) ((ui9) hx5Var).a).a0) == null || !ws1Var.Y1) {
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
        by9 by9Var;
        qoc qocVar;
        if (this.Q == null || (by9Var = this.S) == null || (qocVar = this.V) == null) {
            return;
        }
        long j = by9Var.b;
        long max = Math.max(0L, qocVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        cy9 cy9Var = this.Q;
        cy9Var.getClass();
        cy9.v();
        if (cy9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(cy9Var.J, max));
            long max3 = Math.max(max2, Math.min(cy9Var.J, j));
            if (max3 - max2 >= Math.min(800L, cy9Var.J)) {
                cy9Var.L = max2;
                cy9Var.M = max3;
                o94 o94Var = cy9Var.X;
                if (o94Var != null) {
                    o94Var.k1(max2);
                }
                cy9Var.d.getClass();
                cy9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        bx5 bx5Var = this.E;
        if (bx5Var.getWidth() > 0 && bx5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            bx5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / bx5Var.getWidth();
                float height = bitmap.getHeight() / bx5Var.getHeight();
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
        cy9 cy9Var;
        if (p() || (cy9Var = this.Q) == null || !cy9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        eub eubVar = this.U;
        if (eubVar != null) {
            eubVar.d(true);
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

    @Override // jx5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // jx5
    public gx5 getCameraContainer() {
        return this.w;
    }

    @Override // jx5
    public RectF getCameraRect() {
        bx5 bx5Var = this.E;
        int[] iArr = this.L;
        bx5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], bx5Var.getWidth() + r2, bx5Var.getHeight() + iArr[1]);
    }

    @Override // jx5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // jx5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // jx5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        by9 by9Var;
        if (this.Q == null || (by9Var = this.S) == null || by9Var.a != 5) {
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
            cy9 cy9Var = this.Q;
            long j = (long) (f * this.S.b);
            cy9Var.getClass();
            cy9.v();
            if (cy9Var.b0 != 5 || cy9Var.X == null) {
                return;
            }
            long j2 = cy9Var.L;
            cy9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, cy9Var.M - 1), j)));
            cy9Var.d.getClass();
        }
    }

    public final qoc i(File file, long j, dub dubVar) {
        xx9 xx9Var;
        qoc qocVar = new qoc();
        qocVar.a = -1L;
        qocVar.b = -1L;
        qocVar.r = j;
        qocVar.q = Math.max(1L, dubVar == null ? file.length() : dubVar.a);
        qocVar.s = true;
        cy9 cy9Var = this.Q;
        qocVar.n = (cy9Var == null || (xx9Var = cy9Var.v) == null) ? (byte) 30 : xx9Var.a;
        ay9 ay9Var = this.R;
        short s = ay9Var == null ? (short) 480 : ay9Var.a;
        qocVar.h = s;
        qocVar.k = s;
        qocVar.i = s;
        qocVar.l = s;
        qocVar.o = file.getAbsolutePath();
        if (dubVar != null) {
            qocVar.w = dubVar.b;
            qocVar.x = dubVar.c;
            qocVar.y = dubVar.d;
            qocVar.z = dubVar.e;
        }
        return qocVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            cy9 cy9Var = this.Q;
            if (cy9Var != null) {
                cy9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        eub eubVar = this.U;
        if (eubVar != null && !this.b0) {
            eubVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.y().W(false);
        x();
    }

    public final void k() {
        by9 by9Var;
        if (this.W == null || this.a0 || this.Q == null || (by9Var = this.S) == null) {
            return;
        }
        int i = by9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        cy9 cy9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        cy9Var.getClass();
        cy9.v();
        int i2 = cy9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            cy9Var.m.b("finish requested: state=" + ms9.A(cy9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + cy9Var.j() + ", trim=" + cy9Var.L + ".." + cy9Var.M);
            cy9Var.C = z2;
            if (cy9Var.b0 == 3) {
                cy9Var.J = cy9Var.j();
                cy9Var.B = true;
                cy9Var.e();
                cy9Var.i.removeCallbacks(cy9Var.Y);
                cy9Var.x(7);
                boolean Y = cy9Var.l.Y();
                cy9Var.F = Y;
                if (!Y) {
                    cy9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                cy9Var.t();
                cy9Var.x(7);
                cy9Var.j.execute(new ox9(cy9Var, cy9Var.V, cy9Var.l() || z, cy9Var.W, z2, cy9Var.l() ? 1 : 2, cy9Var.U));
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
            this.d0.addUpdateListener(new xw5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        cx5 cx5Var = this.w;
        cx5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        cx5Var.setTranslationY(0.0f + this.y0);
        cx5Var.setImageReceiver(null);
        MediaController.y().Z();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            ax5 ax5Var = this.F;
            ax5Var.animate().cancel();
            if (z) {
                ax5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                ax5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            ax5 ax5Var = this.F;
            ax5Var.invalidate();
            ax5Var.animate().cancel();
            ax5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
            cx5 cx5Var = this.w;
            cx5Var.getLayoutParams().width = bm.M(28.0f) + i3;
            cx5Var.getLayoutParams().height = bm.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - bm.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        mo4 mo4Var = this.K;
        mo4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        mo4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        cy9 cy9Var;
        by9 by9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (cy9Var = this.Q) == null || (by9Var = this.S) == null) {
            return;
        }
        if (by9Var.a == 3) {
            r();
        } else if (by9Var.e) {
            cy9Var.p();
        }
    }

    public final boolean p() {
        cy9 cy9Var;
        if (this.W == null || !this.a0 || (cy9Var = this.Q) == null) {
            return false;
        }
        cy9.v();
        int i = cy9Var.b0;
        new by9(i, cy9Var.J, cy9Var.K, cy9Var.r, cy9Var.A, cy9Var.z, cy9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            zf4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        by9 by9Var;
        if (this.Q == null || (by9Var = this.S) == null || by9Var.a != 3) {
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
        ov7.f(this.h).k(ov7.p2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // jx5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // jx5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        cx5 cx5Var = this.w;
        cx5Var.setAlpha(0.0f);
        cx5Var.setScaleX(0.1f);
        cx5Var.setScaleY(0.1f);
        cx5Var.setTranslationX(0.0f);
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
            zf4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        bx5 bx5Var = this.E;
        if (!bx5Var.isAvailable() || (bitmap = bx5Var.getBitmap(ov7.J2, ov7.J2)) == null) {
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
                ov7.f(this.h).k(ov7.u2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new dx5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(ov7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        ax5 ax5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                ax5Var.setImageBitmap(bitmap);
            } else {
                ax5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            ax5Var.animate().cancel();
            ax5Var.setAlpha(1.0f);
            ax5Var.invalidate();
        }
        this.U = new eub(this.h, this.r);
        this.R = (ay9) isd.b.a();
        tx9 tx9Var = new tx9(getContext(), this.E);
        tx9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        tx9Var.d = (vx9) isd.g.a();
        tx9Var.e = this.R;
        tx9Var.h = isd.e.a();
        tx9Var.f = (wx9) isd.c.a();
        tx9Var.g = (xx9) isd.d.a();
        tx9Var.i = isd.f.a();
        tx9Var.j = this.r;
        ul4 ul4Var = this.M0;
        tx9Var.k = ul4Var;
        eub eubVar = this.U;
        tx9Var.l = eubVar;
        tx9Var.m = new x55((Object) this, (byte) 13);
        if (tx9Var.d == null) {
            irb.b("Initial camera is required");
            return;
        }
        if (tx9Var.e == null) {
            irb.b("Output resolution is required");
            return;
        }
        if (tx9Var.h <= 0) {
            irb.b("Video bitrate is required");
            return;
        }
        if (tx9Var.f == null) {
            irb.b("Camera resolution is required");
            return;
        }
        if (tx9Var.g == null) {
            irb.b("Frame rate is required");
            return;
        }
        if (ul4Var == null) {
            irb.b("Session listener is required");
            return;
        }
        if (eubVar == null) {
            irb.b("Output listener is required");
            return;
        }
        this.Q = new cy9(tx9Var);
        MediaController.y().W(true);
        cy9 cy9Var = this.Q;
        cy9Var.getClass();
        cy9.v();
        if (cy9Var.b0 == 1) {
            try {
                cy9Var.m.b("start requested");
                cy9Var.c(true);
                cy9Var.x(2);
                cy9Var.l.X(cy9Var.V, 0L, cy9Var.s);
            } catch (Exception e) {
                cy9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        ex5 ex5Var = this.a;
        if (ex5Var != null) {
            ((om1) ex5Var).b.Dd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.y().n0(z);
        cx5 cx5Var = this.w;
        if (z && !this.n0) {
            cx5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            cx5Var.setTranslationY(measuredHeight + this.y0);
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
        ofFloat.addUpdateListener(new xw5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(cx5Var, (Property<cx5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(cx5Var, (Property<cx5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(cx5Var, (Property<cx5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(cx5Var, (Property<cx5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new nx4((Object) this, (byte) 12));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            ov7.e().k(ov7.m1, 512);
        }
    }

    public final void y() {
        by9 by9Var;
        cy9 cy9Var = this.Q;
        if (cy9Var == null || (by9Var = this.S) == null) {
            return;
        }
        int i = by9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            cy9.v();
            if (cy9Var.b0 != 5 || cy9Var.M - cy9Var.L >= cy9Var.r) {
                return;
            }
            cy9Var.R++;
            cy9Var.E = false;
            cy9Var.m.b("resume requested: trim=" + cy9Var.L + ".." + cy9Var.M + ", sourceDurationMs=" + cy9Var.J);
            cy9Var.t();
            cy9Var.x(6);
            cy9Var.j.execute(new fh7((Object) cy9Var, cy9Var.l(), (Object) cy9Var.V, (Object) cy9Var.U, (Object) cy9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        ux9 ux9Var;
        by9 by9Var = this.S;
        boolean z = false;
        boolean z2 = (by9Var == null || by9Var.a != 3 || by9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (ux9Var = this.T) != null && ux9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
