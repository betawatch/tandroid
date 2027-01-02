// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.webrtc.RendererCommon;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fq8 extends FrameLayout implements VoIPService.StateListener {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public final float M;
    public final float N;
    private final Path O;
    public final Camera P;
    public final Matrix Q;
    public final Matrix R;
    public final boolean S;
    public final sq T;
    public final sq U;
    public final gi7 V;
    public final gi7 W;
    public boolean a;
    public final GestureDetector a0;
    public final ks5 b;
    public ValueAnimator b0;
    public final dq8 c;
    public final rve d;
    public final pvf[] e;
    public final fvf f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public fq8(Context context, float f, float f2) {
        super(context);
        this.h = 1;
        this.y = -1;
        this.H = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        this.O = new Path();
        this.P = new Camera();
        this.Q = new Matrix();
        this.R = new Matrix();
        this.T = new sq(80, 80);
        this.U = new sq(80, 80);
        this.V = new gi7(true, -10497967, -16730994, -5649306, -10833593);
        this.W = new gi7(true, -16735258, -14061833, -15151390, -12602625);
        this.M = f;
        this.N = f2;
        this.e = new pvf[3];
        gtf gtfVar = (gtf) this;
        this.a0 = new GestureDetector(context, new cq8(gtfVar));
        ks5 ks5Var = new ks5((byte) 18, context, gtfVar);
        this.b = ks5Var;
        ks5Var.setClickable(true);
        addView(ks5Var, f2i.c(-1.0f, -1));
        fvf fvfVar = new fvf(context, false, false);
        this.f = fvfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        evf evfVar = fvfVar.d;
        evfVar.setScalingType(scalingType);
        fvfVar.e0 = (byte) 1;
        fvfVar.g0 = true;
        evfVar.setAlpha(0.0f);
        evfVar.setRotateTextureWithScreen(true);
        evfVar.setUseCameraRotation(true);
        addView(fvfVar, f2i.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new ye0(false));
        aVar.setBackgroundColor(0);
        fwe.l(aVar, 1, eve.Qg, null);
        aVar.setOccupyStatusBar(true);
        byte b = 9;
        aVar.setActionBarMenuOnItemClick(new yk8(gtfVar, b));
        addView(aVar);
        dq8 dq8Var = new dq8(gtfVar, getContext());
        this.c = dq8Var;
        dq8Var.setMaxLines(1);
        dq8Var.setEllipsize(null);
        dq8Var.setMinWidth(pm.M(64.0f));
        dq8Var.setTag(-1);
        dq8Var.setTextSize(1, 14.0f);
        int i = eve.Wg;
        fwe.X(dq8Var, i, null);
        dq8Var.setGravity(17);
        dq8Var.setTypeface(pm.o());
        dq8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        dq8Var.setContentDescription(md6.M0(2131742586, null));
        int M = pm.M(8.0f);
        int p = im2.p(eve.v0(null, i, false), 76);
        dq8Var.setForeground(eve.h0(M, M, M, M, 0, p, p));
        dq8Var.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
        dq8Var.setOnClickListener(new cl8(gtfVar, b));
        addView(dq8Var, f2i.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        rve rveVar = new rve((byte) 12, context, gtfVar);
        this.d = rveVar;
        rveVar.setClipChildren(false);
        addView(rveVar, f2i.e(-1, 64, 80));
        int i2 = 0;
        while (i2 < this.e.length) {
            String M0 = i2 == 0 ? md6.M0(2131742605, null) : i2 == 1 ? md6.M0(2131742751, null) : md6.M0(2131742839, null);
            this.e[i2] = new pvf(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(pm.M(16.0f), 0, pm.M(10.0f), 0);
            this.d.addView(this.e[i2], f2i.o(-2, -1));
            this.e[i2].setOnClickListener(new v0(gtfVar, i2, (byte) 20));
            i2++;
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new eq8());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        ks5 ks5Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new gi7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.screencast_big);
        frameLayout.addView(imageView, f2i.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(md6.M0(2131742569, null));
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        ks5Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(R.drawable.icplaceholder);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        ks5Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ux1(gtfVar, f, f2, (byte) 8));
        ofFloat.addListener(new yp8(gtfVar, (byte) 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new x46(gtfVar, (byte) 28));
        q33 q33Var = q33.f;
        ofFloat.setInterpolator(q33Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(q33Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(pm.M(53.0f));
        this.c.setTranslationX((f - (pm.q.x / 2.0f)) + pm.M(8.0f) + pm.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.S = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.a || this.H != 1.0f) {
            return;
        }
        gtf gtfVar = (gtf) this;
        byte b = 0;
        gtfVar.c0.w.W = false;
        gtfVar.c0.w.invalidate();
        byte b2 = 1;
        this.a = true;
        b();
        ktf ktfVar = gtfVar.c0;
        ktfVar.r0 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        ktfVar.x0.setLockOnScreen(false);
        byte b3 = 2;
        if (z2) {
            ktfVar.q0 = true;
            if (sharedInstance != null && !z) {
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.switchToSpeaker();
            }
            if (sharedInstance != null) {
                ktfVar.m(ktfVar.f, sharedInstance, true);
            }
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        ktfVar.t0 = ktfVar.s0;
        ktfVar.y();
        if (gtfVar.c0.p0 && z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new aq8(this, b));
            ofFloat.setInterpolator(q33.f);
            ofFloat.setStartDelay(60L);
            ofFloat.setDuration(350L);
            ofFloat.addListener(new bq8(this, (byte) 2));
            ofFloat.start();
            this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
        } else if (z2) {
            animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(q33.f).setListener(new bq8(this, (byte) 0));
        } else {
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat2.addUpdateListener(new aq8(this, b2));
            ofFloat2.addListener(new bq8(this, (byte) 1));
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new aq8(this, b3));
            q33 q33Var = q33.f;
            ofFloat2.setInterpolator(q33Var);
            ofFloat2.setDuration(320L);
            ofFloat2.start();
            ofFloat3.setInterpolator(q33Var);
            ofFloat3.setDuration(320L);
            ofFloat3.start();
            this.d.setAlpha(1.0f);
            this.d.setScaleY(1.0f);
            this.d.setScaleX(1.0f);
            this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
            this.c.animate().translationY(pm.M(53.0f)).translationX((this.M - (pm.q.x / 2.0f)) + pm.M(8.0f) + pm.M(26.0f)).setDuration(192L).start();
            animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
        }
        invalidate();
    }

    public final void b() {
        fvf fvfVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = fvfVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), fvfVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "cthumb" + this.h + ".jpg"));
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                        View findViewWithTag = this.b.findViewWithTag("image_stab");
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void c(int i, boolean z) {
        int i2;
        ValueAnimator ofFloat;
        if (this.w == i || (i2 = this.x) == i) {
            return;
        }
        fvf fvfVar = this.f;
        if (!z) {
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            fvfVar.setVisibility(0);
            this.n = false;
            this.h = 1;
            d(true, false);
            return;
        }
        if (i2 == 0) {
            if (this.h != i) {
                this.h = i;
                this.n = false;
                d(true, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().switchCamera();
                }
            } else {
                d(false, false);
                fvfVar.animate().alpha(1.0f).setDuration(250L).start();
            }
        } else if (i == 0) {
            this.b.findViewWithTag("screencast_stub").setVisibility(0);
            b();
            d(false, false);
            fvfVar.animate().alpha(0.0f).setDuration(250L).start();
        } else {
            b();
            this.h = i;
            this.n = false;
            d(true, false);
            fvfVar.animate().alpha(0.0f).setDuration(250L).start();
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().switchCamera();
            }
        }
        int i3 = this.x;
        if (i > i3) {
            this.y = i3;
            this.x = i3 + 1;
            ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
            this.b0 = ofFloat;
        } else {
            this.y = i3;
            this.x = i3 - 1;
            this.w = i;
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.b0 = ofFloat;
        }
        ofFloat.addUpdateListener(new aq8(this, (byte) 3));
        this.b0.addListener(new so(this, i, (byte) 6));
        this.b0.setInterpolator(q33.f);
        this.b0.setDuration(350L);
        this.b0.start();
    }

    public final void d(boolean z, boolean z2) {
        Bitmap bitmap;
        ImageView imageView = (ImageView) this.b.findViewWithTag("image_stab");
        if (!z) {
            imageView.setVisibility(8);
            return;
        }
        try {
            bitmap = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "cthumb" + this.h + ".jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap == null || bitmap.getPixel(0, 0) == 0) {
            imageView.setImageResource(R.drawable.icplaceholder);
        } else {
            imageView.setImageBitmap(bitmap);
        }
        if (!z2) {
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(250L).start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.H < 1.0f) {
            Point point = pm.q;
            int i = point.x;
            int i2 = point.y + pm.m + pm.n;
            float M = pm.M(28.0f) - (pm.M(28.0f) * this.H);
            this.O.reset();
            Path path = this.O;
            float M2 = this.M + pm.M(33.5f);
            float M3 = this.N + pm.M(26.6f);
            float M4 = pm.M(26.0f);
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(M2, M3, M4, direction);
            int M5 = pm.M(52.0f);
            int M6 = pm.M(52.0f);
            int Y1 = pm.Y1(this.H, M5, i);
            int Y12 = pm.Y1(this.H, M6, i2);
            float M7 = this.K - ((1.0f - this.H) * pm.M(20.0f));
            float M8 = this.L - ((1.0f - this.H) * pm.M(51.0f));
            this.O.addRoundRect(M7, M8, M7 + Y1, M8 + Y12, M, M, direction);
            canvas.clipPath(this.O);
        }
        if (this.J > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f = this.J;
            int i3 = (int) (floatingViewLocation[0] * f);
            int i4 = (int) (floatingViewLocation[1] * f);
            int i5 = floatingViewLocation[2];
            float A = vd4.A(1.0f, f, r5 - i5, i5) / pm.q.x;
            this.O.reset();
            this.O.addRoundRect(0.0f, 0.0f, getWidth() * A, getHeight() * A, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
            canvas.translate(i3, i4);
            canvas.clipPath(this.O);
            canvas.scale(A, A);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i = this.w;
        pvf[] pvfVarArr = this.e;
        pvf pvfVar = pvfVarArr[i];
        pvf pvfVar2 = i < pvfVarArr.length - 1 ? pvfVarArr[i + 1] : null;
        float measuredWidth = (pvfVar.getMeasuredWidth() / 2) + pvfVar.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (pvfVar2 != null) {
            measuredWidth2 -= (((pvfVar2.getMeasuredWidth() / 2) + pvfVar2.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= pvfVarArr.length) {
                break;
            }
            int i3 = this.w;
            float f2 = 0.9f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.s;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f = 1.0f - f4;
                    f2 = 1.0f - (f3 * 0.1f);
                } else {
                    f = 0.7f + f4;
                    f2 = 0.9f + (f3 * 0.1f);
                }
            }
            pvfVarArr[i2].setAlpha(f);
            pvfVarArr[i2].setScaleX(f2);
            pvfVarArr[i2].setScaleY(f2);
            pvfVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            pvfVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                pvfVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                pvfVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                pvfVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                pvfVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
            }
        }
    }

    public int[] getFloatingViewLocation() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
        if (this.n) {
            return;
        }
        this.n = true;
        if (this.x != 0) {
            this.f.animate().alpha(1.0f).setDuration(250L).start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.f.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = pm.M(80.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
