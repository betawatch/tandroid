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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r extends cs5 {
    public static final /* synthetic */ int N0 = 0;
    public float A0;
    public float B0;
    public int C0;
    public int D0;
    public final ur5 E;
    public boolean E0;
    public final tr5 F;
    public boolean F0;
    public final LinearLayout G;
    public float G0;
    public final ll4 H;
    public int H0;
    public final ll4 I;
    public long I0;
    public final ImageView J;
    public boolean J0;
    public final nl4 K;
    public boolean K0;
    public final int[] L;
    public final rr5 L0;
    public final Matrix M;
    public final hk4 M0;
    public final float[] N;
    public final Paint O;
    public final int P;
    public tr9 Q;
    public rr9 R;
    public sr9 S;
    public lr9 T;
    public wmb U;
    public fhc V;
    public wr5 W;
    public boolean a0;
    public boolean b0;
    public AnimatorSet c0;
    public ValueAnimator d0;
    public ValueAnimator e0;
    public final yr5 f;
    public final j49 f0;
    public j49 g0;
    public final int h;
    public j49 h0;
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
    public final vr5 w;
    public Bitmap w0;
    public final vq9 x;
    public long x0;
    public final FrameLayout y;
    public float y0;
    public float z0;

    public r(Context context, yr5 yr5Var, kqb kqbVar, boolean z) {
        super(context);
        this.h = pdc.t0;
        this.L = new int[2];
        this.M = new Matrix();
        this.N = new float[9];
        this.O = new Paint(3);
        this.C0 = -1;
        this.D0 = -1;
        this.G0 = Float.NaN;
        final byte b = 0;
        this.L0 = new rr5(this, (byte) 0);
        this.M0 = new hk4((Object) this, (byte) 9);
        this.f = yr5Var;
        this.n = yr5Var.getClassGuid();
        this.r = yr5Var.y();
        this.s = yr5Var.getFragmentView();
        setWillNotDraw(false);
        nl4 nl4Var = new nl4(context, null, this, null);
        this.K = nl4Var;
        nl4Var.o = 0.5f;
        nl4Var.n = nl4.f(0.5f);
        nl4Var.g();
        addView(nl4Var.b, que.e(-1, -1, ep7.D1));
        vr5 vr5Var = new vr5(this, context);
        this.w = vr5Var;
        vq9 vq9Var = new vq9(context);
        this.x = vq9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        ur5 ur5Var = new ur5(b, context, this);
        final byte b2 = 1;
        ur5Var.setOpaque(true);
        ur5Var.setClickable(true);
        ur5Var.setCameraDistance(gl.M(8000.0f));
        byte b3 = 6;
        ur5Var.setOutlineProvider(new xi(b3));
        ur5Var.setClipToOutline(true);
        this.E = ur5Var;
        frameLayout.addView(ur5Var, que.e(-1, -1, ep7.D1));
        Paint paint = new Paint(1);
        paint.setColor(671088640);
        tr5 tr5Var = new tr5(this, context, paint);
        this.F = tr5Var;
        tr5Var.setOutlineProvider(new xi((byte) 5));
        tr5Var.setClipToOutline(true);
        frameLayout.addView(tr5Var, que.e(-1, -1, ep7.D1));
        vq9Var.addView(frameLayout, que.d(-1, -1.0f, ep7.D1, 14.0f, 14.0f, 14.0f, 14.0f));
        vr5Var.addView(vq9Var, que.e(-1, -1, ep7.D1));
        int i = gl.v;
        addView(vr5Var, new FrameLayout.LayoutParams(i, i, 17));
        addView(nl4Var.c, que.e(-1, -1, ep7.D1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        addView(linearLayout, que.d(-2, 56.0f, 83, 1.0f, 0.0f, 0.0f, 0.0f));
        ll4 ll4Var = new ll4(context);
        this.H = ll4Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ll4Var.setScaleType(scaleType);
        ll4Var.setContentDescription(sc6.M0(2131754747, null));
        linearLayout.addView(ll4Var, que.o(44, 44));
        ll4Var.setOnClickListener(new View.OnClickListener(this) { // from class: sr5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sr9 sr9Var;
                lr9 lr9Var;
                sr9 sr9Var2;
                int i2;
                byte b4 = b;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        tr9 tr9Var = rVar.Q;
                        if (tr9Var != null && (sr9Var = rVar.S) != null && (lr9Var = rVar.T) != null && sr9Var.a == 3 && !sr9Var.f && !rVar.q0) {
                            mr9 mr9Var = lr9Var.a;
                            mr9 mr9Var2 = mr9.a;
                            if (mr9Var == mr9Var2) {
                                mr9Var2 = mr9.b;
                            }
                            tr9Var.getClass();
                            tr9.v();
                            int i3 = tr9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (tr9Var.s != mr9Var2) {
                                    tr9Var.m.b("camera facing requested: " + tr9Var.s + " -> " + mr9Var2 + ", state=" + ck9.A(tr9Var.b0));
                                    tr9Var.s = mr9Var2;
                                    int i4 = tr9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        tr9Var.e();
                                        yp9 yp9Var = tr9Var.l;
                                        yp9Var.E = mr9Var2;
                                        Handler handler = yp9Var.n;
                                        if (!yp9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ep9(yp9Var, mr9Var2, (byte) 4));
                                        }
                                        tr9Var.z = z2;
                                    }
                                    tr9Var.n();
                                    tr9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        tr9 tr9Var2 = rVar.Q;
                        if (tr9Var2 != null && (sr9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !sr9Var2.g;
                            yp9 yp9Var2 = tr9Var2.l;
                            tr9.v();
                            if (tr9Var2.b0 == 3 && !tr9Var2.z && (i2 = tr9Var2.c0) != 1) {
                                tr9Var2.x = z3;
                                if (i2 == 3) {
                                    tr9Var2.w(z3);
                                    yp9Var2.S(false);
                                } else {
                                    tr9Var2.w(false);
                                    yp9Var2.S(z3);
                                }
                                tr9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ll4 ll4Var2 = new ll4(context);
        this.I = ll4Var2;
        ll4Var2.setScaleType(scaleType);
        linearLayout.addView(ll4Var2, que.o(44, 44));
        ll4Var2.setOnClickListener(new View.OnClickListener(this) { // from class: sr5
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                sr9 sr9Var;
                lr9 lr9Var;
                sr9 sr9Var2;
                int i2;
                byte b4 = b2;
                boolean z2 = true;
                r rVar = this.b;
                switch (b4) {
                    case 0:
                        tr9 tr9Var = rVar.Q;
                        if (tr9Var != null && (sr9Var = rVar.S) != null && (lr9Var = rVar.T) != null && sr9Var.a == 3 && !sr9Var.f && !rVar.q0) {
                            mr9 mr9Var = lr9Var.a;
                            mr9 mr9Var2 = mr9.a;
                            if (mr9Var == mr9Var2) {
                                mr9Var2 = mr9.b;
                            }
                            tr9Var.getClass();
                            tr9.v();
                            int i3 = tr9Var.b0;
                            if (i3 != 7 && i3 != 8 && i3 != 9 && i3 != 10) {
                                if (tr9Var.s != mr9Var2) {
                                    tr9Var.m.b("camera facing requested: " + tr9Var.s + " -> " + mr9Var2 + ", state=" + ck9.A(tr9Var.b0));
                                    tr9Var.s = mr9Var2;
                                    int i4 = tr9Var.b0;
                                    if (i4 == 3 || i4 == 2) {
                                        tr9Var.e();
                                        yp9 yp9Var = tr9Var.l;
                                        yp9Var.E = mr9Var2;
                                        Handler handler = yp9Var.n;
                                        if (!yp9Var.U || handler == null) {
                                            z2 = false;
                                        } else {
                                            handler.post(new ep9(yp9Var, mr9Var2, (byte) 4));
                                        }
                                        tr9Var.z = z2;
                                    }
                                    tr9Var.n();
                                    tr9Var.o();
                                }
                                rVar.f0.H(0);
                                rVar.f0.start();
                                break;
                            }
                        }
                        break;
                    default:
                        tr9 tr9Var2 = rVar.Q;
                        if (tr9Var2 != null && (sr9Var2 = rVar.S) != null && rVar.T != null) {
                            boolean z3 = !sr9Var2.g;
                            yp9 yp9Var2 = tr9Var2.l;
                            tr9.v();
                            if (tr9Var2.b0 == 3 && !tr9Var2.z && (i2 = tr9Var2.c0) != 1) {
                                tr9Var2.x = z3;
                                if (i2 == 3) {
                                    tr9Var2.w(z3);
                                    yp9Var2.S(false);
                                } else {
                                    tr9Var2.w(false);
                                    yp9Var2.S(z3);
                                }
                                tr9Var2.o();
                                rVar.A();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        int M = gl.M(z ? 24.0f : 28.0f);
        this.P = M;
        j49 j49Var = new j49(R.raw.roundcamera_flip, M, M);
        this.f0 = j49Var;
        j49Var.setCallback(ll4Var);
        j49Var.H(j49Var.e[0] - 1);
        ll4Var.setImageDrawable(j49Var);
        A();
        if (!z) {
            nl4Var.a(ll4Var);
            nl4Var.a(ll4Var2);
        } else if (kqbVar != null && !kqbVar.a()) {
            ll4Var.setInvert(0.6f);
            ll4Var2.setInvert(0.6f);
        }
        ImageView imageView = new ImageView(context);
        this.J = imageView;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.video_mute);
        imageView.setAlpha(0.0f);
        addView(imageView, que.e(48, 48, 17));
        ur5Var.setOnTouchListener(new a7(this, b3));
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
        sr9 sr9Var;
        tr9 tr9Var = this.Q;
        if (tr9Var == null || (sr9Var = this.S) == null) {
            return 0L;
        }
        return sr9Var.a == 3 ? tr9Var.j() : sr9Var.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingUiFrameClockActive(boolean z) {
        pr1 pr1Var;
        if (z != this.J0) {
            this.J0 = z;
            this.I0 = 0L;
            rr5 rr5Var = this.L0;
            if (z) {
                rh2.d().a(30, rr5Var);
            } else {
                rh2.d().g(rr5Var);
            }
            if (this.d != z) {
                this.d = z;
                as5 as5Var = this.c;
                if (as5Var == null || (pr1Var = ((cv1) ((wj6) as5Var).b).a0) == null) {
                    return;
                }
                pr1Var.setRoundVideoUiFrameClockActive(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScreenFlashEnabled(boolean z) {
        Activity parentActivity = this.f.getParentActivity();
        if (parentActivity == null) {
            parentActivity = gl.X(getContext());
        }
        if (parentActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = parentActivity.getWindow().getAttributes();
        float f = this.G0;
        nl4 nl4Var = this.K;
        if (z) {
            if (Float.isNaN(f)) {
                this.G0 = attributes.screenBrightness;
            }
            attributes.screenBrightness = 1.0f;
            nl4Var.c(null);
        } else {
            if (!Float.isNaN(f)) {
                attributes.screenBrightness = this.G0;
                this.G0 = Float.NaN;
            }
            nl4Var.d();
        }
        parentActivity.getWindow().setAttributes(attributes);
    }

    public final void A() {
        sr9 sr9Var = this.S;
        int i = this.P;
        ll4 ll4Var = this.I;
        if (sr9Var == null || !sr9Var.g) {
            if (this.g0 == null) {
                j49 j49Var = new j49(R.raw.roundcamera_flash_on, i, i);
                this.g0 = j49Var;
                j49Var.setCallback(ll4Var);
            }
            ll4Var.setImageDrawable(this.g0);
            return;
        }
        if (this.h0 == null) {
            j49 j49Var2 = new j49(R.raw.roundcamera_flash_off, i, i);
            this.h0 = j49Var2;
            j49Var2.setCallback(ll4Var);
        }
        ll4Var.setImageDrawable(this.h0);
    }

    public final void B() {
        pr1 pr1Var;
        sr9 sr9Var = this.S;
        if (sr9Var != null) {
            long j = sr9Var.d;
            if (sr9Var.a == 3) {
                long min = Math.min(j, (SystemClock.elapsedRealtime() + sr9Var.b) - sr9Var.c);
                this.x0 = min;
                this.x.setProgress(min / j);
                as5 as5Var = this.c;
                if (as5Var == null || (pr1Var = ((cv1) ((wj6) as5Var).b).a0) == null || !pr1Var.Y1) {
                    return;
                }
                pr1Var.X1 = min;
                hz1 hz1Var = pr1Var.Z0;
                if (hz1Var != null && hz1Var.r) {
                    hz1Var.h = min;
                    hz1Var.invalidate();
                }
                cz1 cz1Var = pr1Var.a2;
                if (cz1Var != null && cz1Var.f) {
                    if (!cz1Var.e) {
                        long j2 = cz1Var.h;
                        if (j2 >= 0) {
                            if (!cz1Var.c) {
                                cz1Var.a = cz1.a(Math.max(0L, min - j2));
                            }
                            cz1Var.invalidate();
                        }
                    }
                    cz1Var.h = min;
                    cz1Var.a = 1.0f;
                    cz1Var.invalidate();
                }
                ChatActivityEnterView.SlideTextView slideTextView = pr1Var.Z1;
                if (slideTextView == null || !slideTextView.H || slideTextView.n == 1.0f) {
                    return;
                }
                slideTextView.invalidate();
            }
        }
    }

    public final void d() {
        sr9 sr9Var;
        fhc fhcVar;
        if (this.Q == null || (sr9Var = this.S) == null || (fhcVar = this.V) == null) {
            return;
        }
        long j = sr9Var.b;
        long max = Math.max(0L, fhcVar.a);
        long j2 = this.V.b;
        if (j2 >= 0) {
            j = Math.min(j, j2);
        }
        tr9 tr9Var = this.Q;
        tr9Var.getClass();
        tr9.v();
        if (tr9Var.b0 == 5) {
            long max2 = Math.max(0L, Math.min(tr9Var.J, max));
            long max3 = Math.max(max2, Math.min(tr9Var.J, j));
            if (max3 - max2 >= Math.min(800L, tr9Var.J)) {
                tr9Var.L = max2;
                tr9Var.M = max3;
                b74 b74Var = tr9Var.X;
                if (b74Var != null) {
                    b74Var.k1(max2);
                }
                tr9Var.d.getClass();
                tr9Var.o();
            }
        }
    }

    public final Bitmap e(Bitmap bitmap) {
        ur5 ur5Var = this.E;
        if (ur5Var.getWidth() > 0 && ur5Var.getHeight() > 0) {
            Matrix matrix = this.M;
            ur5Var.getTransform(matrix);
            if (!matrix.isIdentity()) {
                float[] fArr = this.N;
                matrix.getValues(fArr);
                float width = bitmap.getWidth() / ur5Var.getWidth();
                float height = bitmap.getHeight() / ur5Var.getHeight();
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
        tr9 tr9Var;
        if (p() || (tr9Var = this.Q) == null || !tr9Var.a()) {
            return;
        }
        this.W = null;
        s(z ? 0 : 6);
        wmb wmbVar = this.U;
        if (wmbVar != null) {
            wmbVar.d(true);
        }
        this.U = null;
        MediaController.z().c0(false);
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

    @Override // cs5
    public View getButtonsLayout() {
        return this.G;
    }

    @Override // cs5
    public zr5 getCameraContainer() {
        return this.w;
    }

    @Override // cs5
    public RectF getCameraRect() {
        ur5 ur5Var = this.E;
        int[] iArr = this.L;
        ur5Var.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], ur5Var.getWidth() + r2, ur5Var.getHeight() + iArr[1]);
    }

    @Override // cs5
    public View getMuteImageView() {
        return this.J;
    }

    @Override // cs5
    public Paint getPaint() {
        return this.x.getPaint();
    }

    @Override // cs5
    public TextureView getTextureView() {
        return this.E;
    }

    public final void h(float f, int i) {
        sr9 sr9Var;
        if (this.Q == null || (sr9Var = this.S) == null || sr9Var.a != 5) {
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
            tr9 tr9Var = this.Q;
            long j = (long) (f * this.S.b);
            tr9Var.getClass();
            tr9.v();
            if (tr9Var.b0 != 5 || tr9Var.X == null) {
                return;
            }
            long j2 = tr9Var.L;
            tr9Var.X.k1(Math.max(j2, Math.min(Math.max(j2, tr9Var.M - 1), j)));
            tr9Var.d.getClass();
        }
    }

    public final fhc i(File file, long j, vmb vmbVar) {
        or9 or9Var;
        fhc fhcVar = new fhc();
        fhcVar.a = -1L;
        fhcVar.b = -1L;
        fhcVar.r = j;
        fhcVar.q = Math.max(1L, vmbVar == null ? file.length() : vmbVar.a);
        fhcVar.s = true;
        tr9 tr9Var = this.Q;
        fhcVar.n = (tr9Var == null || (or9Var = tr9Var.v) == null) ? (byte) 30 : or9Var.a;
        rr9 rr9Var = this.R;
        short s = rr9Var == null ? (short) 480 : rr9Var.a;
        fhcVar.h = s;
        fhcVar.k = s;
        fhcVar.i = s;
        fhcVar.l = s;
        fhcVar.o = file.getAbsolutePath();
        if (vmbVar != null) {
            fhcVar.w = vmbVar.b;
            fhcVar.x = vmbVar.c;
            fhcVar.y = vmbVar.d;
            fhcVar.z = vmbVar.e;
        }
        return fhcVar;
    }

    public final void j() {
        setRecordingUiFrameClockActive(false);
        g();
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.Q == null || !p()) {
            tr9 tr9Var = this.Q;
            if (tr9Var != null) {
                tr9Var.s();
                this.Q = null;
            }
        } else {
            this.b0 = true;
            this.Q.s();
        }
        wmb wmbVar = this.U;
        if (wmbVar != null && !this.b0) {
            wmbVar.d(!this.m0);
            this.U = null;
        }
        setScreenFlashEnabled(false);
        MediaController.z().c0(false);
        x();
    }

    public final void k() {
        sr9 sr9Var;
        if (this.W == null || this.a0 || this.Q == null || (sr9Var = this.S) == null) {
            return;
        }
        int i = sr9Var.a;
        if (i == 5) {
            d();
        } else if (i != 3) {
            return;
        }
        tr9 tr9Var = this.Q;
        boolean z = this.l0;
        boolean z2 = !z;
        tr9Var.getClass();
        tr9.v();
        int i2 = tr9Var.b0;
        boolean z3 = false;
        if (i2 == 3 || i2 == 5) {
            tr9Var.m.b("finish requested: state=" + ck9.A(tr9Var.b0) + ", includeAudio=" + z2 + ", durationMs=" + tr9Var.j() + ", trim=" + tr9Var.L + ".." + tr9Var.M);
            tr9Var.C = z2;
            if (tr9Var.b0 == 3) {
                tr9Var.J = tr9Var.j();
                tr9Var.B = true;
                tr9Var.e();
                tr9Var.i.removeCallbacks(tr9Var.Y);
                tr9Var.x(7);
                boolean W = tr9Var.l.W();
                tr9Var.F = W;
                if (!W) {
                    tr9Var.h(new IllegalStateException("Unable to stop the camera segment"));
                }
            } else {
                tr9Var.t();
                tr9Var.x(7);
                tr9Var.j.execute(new fr9(tr9Var, tr9Var.V, tr9Var.l() || z, tr9Var.W, z2, tr9Var.l() ? 1 : 2, tr9Var.U));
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
            this.d0.addUpdateListener(new qr5(this, (byte) 1));
            this.d0.start();
        }
    }

    public final void m() {
        j();
        vr5 vr5Var = this.w;
        vr5Var.setTranslationX(0.0f);
        this.z0 = 0.0f;
        vr5Var.setTranslationY(0.0f + this.y0);
        vr5Var.setImageReceiver(null);
        MediaController.z().f0();
    }

    public final void n(boolean z) {
        if (this.p0) {
            this.p0 = false;
            tr5 tr5Var = this.F;
            tr5Var.animate().cancel();
            if (z) {
                tr5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            } else {
                tr5Var.setAlpha(0.0f);
            }
        }
    }

    public final void o() {
        if (this.o0) {
            this.o0 = false;
            tr5 tr5Var = this.F;
            tr5Var.invalidate();
            tr5Var.animate().cancel();
            tr5Var.animate().alpha(0.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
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
        int i3 = ((float) (View.MeasureSpec.getSize(i2) - getPaddingBottom())) > ((float) View.MeasureSpec.getSize(i)) * 1.3f ? gl.v : gl.u;
        if (this.H0 != i3) {
            this.H0 = i3;
            vr5 vr5Var = this.w;
            vr5Var.getLayoutParams().width = gl.M(28.0f) + i3;
            vr5Var.getLayoutParams().height = gl.M(28.0f) + i3;
            ((FrameLayout.LayoutParams) this.J.getLayoutParams()).topMargin = (i3 / 2) - gl.M(24.0f);
        }
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30);
        nl4 nl4Var = this.K;
        nl4Var.b.measure(makeMeasureSpec, makeMeasureSpec2);
        nl4Var.c.measure(makeMeasureSpec, makeMeasureSpec2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return motionEvent.getAction() != 0 || motionEvent.getY() <= ((float) (getMeasuredHeight() - getPaddingBottom()));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        tr9 tr9Var;
        sr9 sr9Var;
        super.onWindowVisibilityChanged(i);
        if (i == 0 || (tr9Var = this.Q) == null || (sr9Var = this.S) == null) {
            return;
        }
        if (sr9Var.a == 3) {
            r();
        } else if (sr9Var.e) {
            tr9Var.p();
        }
    }

    public final boolean p() {
        tr9 tr9Var;
        if (this.W == null || !this.a0 || (tr9Var = this.Q) == null) {
            return false;
        }
        tr9.v();
        int i = tr9Var.b0;
        new sr9(i, tr9Var.J, tr9Var.K, tr9Var.r, tr9Var.A, tr9Var.z, tr9Var.x);
        return i == 7;
    }

    public final void q() {
        if (this.q0 && this.t0 && this.r0 && this.s0) {
            this.q0 = false;
            yc4.b("RoundVideo camera flip completed: elapsedMs=" + getCameraFlipElapsedMs());
            z();
        }
    }

    public final void r() {
        sr9 sr9Var;
        if (this.Q == null || (sr9Var = this.S) == null || sr9Var.a != 3) {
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
        ep7.f(this.h).k(ep7.n2, Integer.valueOf(this.n), Integer.valueOf(i));
    }

    @Override // cs5
    public void setInternalPadding(int i) {
        setPadding(0, 0, 0, i);
    }

    @Override // cs5
    public void setIsMessageTransition(boolean z) {
        this.w.getClass();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.G.setAlpha(0.0f);
        vr5 vr5Var = this.w;
        vr5Var.setAlpha(0.0f);
        vr5Var.setScaleX(0.1f);
        vr5Var.setScaleY(0.1f);
        vr5Var.setTranslationX(0.0f);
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
            yc4.g(e, true);
        }
    }

    public final void t(boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ur5 ur5Var = this.E;
        if (!ur5Var.isAvailable() || (bitmap = ur5Var.getBitmap(ep7.J2, ep7.J2)) == null) {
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
                ep7.f(this.h).k(ep7.t2, Integer.valueOf(this.n), Boolean.TRUE, Integer.valueOf((int) currentDurationMs));
                f(false);
                return;
            }
            if (this.S.a == 3) {
                s(5);
            }
            this.j0 = false;
            this.W = new wr5(i2, i3, j, j2, z);
            k();
        }
    }

    public final void v() {
        if (this.Q != null) {
            return;
        }
        setVisibility(0);
        this.x.getPaint().setAlpha(ep7.d4);
        this.m0 = false;
        this.l0 = false;
        this.W = null;
        this.a0 = false;
        this.i0 = false;
        this.k0 = false;
        this.x0 = 0L;
        this.x.setProgress(0.0f);
        tr5 tr5Var = this.F;
        if (!this.o0) {
            if (this.w0 == null) {
                try {
                    this.w0 = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "icthumb.jpg").getAbsolutePath());
                } catch (Throwable unused) {
                }
            }
            Bitmap bitmap = this.w0;
            if (bitmap != null) {
                tr5Var.setImageBitmap(bitmap);
            } else {
                tr5Var.setImageResource(R.drawable.icplaceholder);
            }
            this.o0 = true;
            tr5Var.animate().cancel();
            tr5Var.setAlpha(1.0f);
            tr5Var.invalidate();
        }
        this.U = new wmb(this.h, this.r);
        this.R = (rr9) mkd.d.a();
        kr9 kr9Var = new kr9(getContext(), this.E);
        kr9Var.c = new File(org.telegram.messenger.a.h(), "cache");
        kr9Var.d = (mr9) mkd.i.a();
        kr9Var.e = this.R;
        kr9Var.h = mkd.g.a();
        kr9Var.f = (nr9) mkd.e.a();
        kr9Var.g = (or9) mkd.f.a();
        im0 im0Var = mkd.h;
        im0Var.a();
        kr9Var.i = im0Var.d;
        kr9Var.j = this.r;
        hk4 hk4Var = this.M0;
        kr9Var.k = hk4Var;
        wmb wmbVar = this.U;
        kr9Var.l = wmbVar;
        kr9Var.m = new b15((Object) this, (byte) 13);
        if (kr9Var.d == null) {
            wtb.i("Initial camera is required");
            return;
        }
        if (kr9Var.e == null) {
            wtb.i("Output resolution is required");
            return;
        }
        if (kr9Var.h <= 0) {
            wtb.i("Video bitrate is required");
            return;
        }
        if (kr9Var.f == null) {
            wtb.i("Camera resolution is required");
            return;
        }
        if (kr9Var.g == null) {
            wtb.i("Frame rate is required");
            return;
        }
        if (hk4Var == null) {
            wtb.i("Session listener is required");
            return;
        }
        if (wmbVar == null) {
            wtb.i("Output listener is required");
            return;
        }
        this.Q = new tr9(kr9Var);
        MediaController.z().c0(true);
        tr9 tr9Var = this.Q;
        tr9Var.getClass();
        tr9.v();
        if (tr9Var.b0 == 1) {
            try {
                tr9Var.m.b("start requested");
                tr9Var.c(true);
                tr9Var.x(2);
                tr9Var.l.V(tr9Var.V, 0L, tr9Var.s);
            } catch (Exception e) {
                tr9Var.h(e);
            }
        }
        w(true);
    }

    public final void w(boolean z) {
        float f;
        float f2;
        xr5 xr5Var = this.a;
        if (xr5Var != null) {
            ((gl1) xr5Var).b.sd.a(z, true);
        }
        AnimatorSet animatorSet = this.c0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.c0.cancel();
        }
        MediaController.z().s0(z);
        vr5 vr5Var = this.w;
        if (z && !this.n0) {
            vr5Var.setTranslationX(0.0f);
            float measuredHeight = getMeasuredHeight() * 0.5f;
            this.z0 = measuredHeight;
            vr5Var.setTranslationY(measuredHeight + this.y0);
        }
        this.n0 = z;
        View view = this.s;
        if (view != null) {
            view.invalidate();
        }
        float M = (z || Math.max(getCurrentDurationMs(), this.x0) <= 300) ? 0.0f : gl.M(24.0f) - (getMeasuredWidth() * 0.5f);
        if (z) {
            f2 = 0.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.addUpdateListener(new qr5(this, (byte) 0));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c0 = animatorSet2;
        float[] fArr = {z ? 1.0f : 0.0f};
        LinearLayout linearLayout = this.G;
        Property property = View.ALPHA;
        byte b = 3;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, fArr), ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) property, z ? 1.0f : 0.0f), ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) View.SCALE_X, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) View.SCALE_Y, z ? 1.0f : 0.1f), ObjectAnimator.ofFloat(vr5Var, (Property<vr5, Float>) View.TRANSLATION_X, M), ObjectAnimator.ofFloat(this.J, (Property<ImageView, Float>) property, (this.l0 && z) ? 1.0f : 0.0f), ofFloat);
        this.c0.setDuration(180L);
        this.c0.setInterpolator(new DecelerateInterpolator());
        if (z) {
            setTranslationX(0.0f);
        } else {
            this.c0.addListener(new yd5(this, b));
        }
        this.c0.start();
    }

    public final void x() {
        if (this.F0) {
            this.F0 = false;
            ep7.e().k(ep7.k1, 512);
        }
    }

    public final void y() {
        sr9 sr9Var;
        tr9 tr9Var = this.Q;
        if (tr9Var == null || (sr9Var = this.S) == null) {
            return;
        }
        int i = sr9Var.a;
        if (i == 3) {
            r();
            return;
        }
        if (i == 5) {
            tr9.v();
            if (tr9Var.b0 != 5 || tr9Var.M - tr9Var.L >= tr9Var.r) {
                return;
            }
            tr9Var.R++;
            tr9Var.E = false;
            tr9Var.m.b("resume requested: trim=" + tr9Var.L + ".." + tr9Var.M + ", sourceDurationMs=" + tr9Var.J);
            tr9Var.t();
            tr9Var.x(6);
            tr9Var.j.execute(new dc7((Object) tr9Var, tr9Var.l(), (Object) tr9Var.V, (Object) tr9Var.U, (Object) tr9Var.W, (byte) 18));
            this.V = null;
            this.j0 = true;
            this.k0 = false;
        }
    }

    public final void z() {
        lr9 lr9Var;
        sr9 sr9Var = this.S;
        boolean z = false;
        boolean z2 = (sr9Var == null || sr9Var.a != 3 || sr9Var.f || this.q0) ? false : true;
        this.H.setEnabled(z2);
        if (z2 && (lr9Var = this.T) != null && lr9Var.b != 1) {
            z = true;
        }
        this.I.setEnabled(z);
        A();
    }
}
