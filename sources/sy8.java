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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class sy8 extends FrameLayout implements VoIPService.StateListener {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public final float J;
    public final float K;
    private final Path L;
    public final Camera M;
    public final Matrix N;
    public final Matrix O;
    public final boolean P;
    public final eq Q;
    public final eq R;
    public final cp7 S;
    public final cp7 T;
    public final GestureDetector U;
    public ValueAnimator V;
    public boolean a;
    public final bm6 b;
    public final qy8 c;
    public final d1c d;
    public final n0d[] e;
    public final c0d f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public sy8(Context context, float f, float f2) {
        super(context);
        this.h = 1;
        this.y = -1;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.L = new Path();
        this.M = new Camera();
        this.N = new Matrix();
        this.O = new Matrix();
        this.Q = new eq(80, 80);
        this.R = new eq(80, 80);
        this.S = new cp7(true, -10497967, -16730994, -5649306, -10833593);
        this.T = new cp7(true, -16735258, -14061833, -15151390, -12602625);
        this.J = f;
        this.K = f2;
        this.e = new n0d[3];
        byc bycVar = (byc) this;
        this.U = new GestureDetector(context, new py8(bycVar));
        bm6 bm6Var = new bm6((byte) 14, context, bycVar);
        this.b = bm6Var;
        bm6Var.setClickable(true);
        addView(bm6Var, n6f.c(-1.0f, -1));
        c0d c0dVar = new c0d(context, false, false);
        this.f = c0dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        b0d b0dVar = c0dVar.d;
        b0dVar.setScalingType(scalingType);
        c0dVar.b0 = (byte) 1;
        c0dVar.d0 = true;
        b0dVar.setAlpha(0.0f);
        b0dVar.setRotateTextureWithScreen(true);
        b0dVar.setUseCameraRotation(true);
        addView(c0dVar, n6f.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new pe0(false));
        aVar.setBackgroundColor(0);
        r1c.l(aVar, 1, p0c.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new ey8(bycVar, (byte) 3));
        addView(aVar);
        qy8 qy8Var = new qy8(bycVar, getContext());
        this.c = qy8Var;
        qy8Var.setMaxLines(1);
        qy8Var.setEllipsize(null);
        qy8Var.setMinWidth(bm.M(64.0f));
        qy8Var.setTag(-1);
        qy8Var.setTextSize(1, 14.0f);
        int i = p0c.Wg;
        r1c.X(qy8Var, i, null);
        qy8Var.setGravity(17);
        qy8Var.setTypeface(bm.o());
        qy8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        qy8Var.setContentDescription(wi6.M0(2131742713, null));
        int M = bm.M(8.0f);
        int p = fp2.p(p0c.v0(null, i, false), 76);
        qy8Var.setForeground(p0c.h0(M, M, M, M, 0, p, p));
        qy8Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        qy8Var.setOnClickListener(new aw8(bycVar, (byte) 7));
        addView(qy8Var, n6f.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        d1c d1cVar = new d1c((byte) 10, context, bycVar);
        this.d = d1cVar;
        d1cVar.setClipChildren(false);
        addView(d1cVar, n6f.e(-1, 64, 80));
        int i2 = 0;
        while (i2 < this.e.length) {
            String M0 = i2 == 0 ? wi6.M0(2131742732, null) : i2 == 1 ? wi6.M0(2131742878, null) : wi6.M0(2131742966, null);
            this.e[i2] = new n0d(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(bm.M(16.0f), 0, bm.M(10.0f), 0);
            this.d.addView(this.e[i2], n6f.o(-2, -1));
            this.e[i2].setOnClickListener(new w0(bycVar, i2, (byte) 20));
            i2++;
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new ry8());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        bm6 bm6Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new cp7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.screencast_big);
        frameLayout.addView(imageView, n6f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(wi6.M0(2131742696, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, n6f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        bm6Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(R.drawable.icplaceholder);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        bm6Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gz1(bycVar, f, f2, (byte) 8));
        ofFloat.addListener(new t58(bycVar, (byte) 28));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new hg6(bycVar, (byte) 25));
        a73 a73Var = a73.f;
        ofFloat.setInterpolator(a73Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(a73Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(bm.M(53.0f));
        this.c.setTranslationX((f - (bm.q.x / 2.0f)) + bm.M(8.0f) + bm.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.P = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.a || this.E != 1.0f) {
            return;
        }
        byc bycVar = (byc) this;
        byte b = 0;
        bycVar.W.w.T = false;
        bycVar.W.w.invalidate();
        byte b2 = 1;
        this.a = true;
        b();
        hyc hycVar = bycVar.W;
        hycVar.o0 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        hycVar.u0.setLockOnScreen(false);
        byte b3 = 2;
        if (z2) {
            hycVar.n0 = true;
            if (sharedInstance != null && !z) {
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.switchToSpeaker();
            }
            if (sharedInstance != null) {
                hycVar.m(hycVar.f, sharedInstance, true);
            }
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        hycVar.q0 = hycVar.p0;
        hycVar.y();
        if (bycVar.W.m0 && z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ny8(this, b));
            ofFloat.setInterpolator(a73.f);
            ofFloat.setStartDelay(60L);
            ofFloat.setDuration(350L);
            ofFloat.addListener(new oy8(this, (byte) 2));
            ofFloat.start();
            this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
        } else if (z2) {
            animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(a73.f).setListener(new oy8(this, (byte) 0));
        } else {
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat2.addUpdateListener(new ny8(this, b2));
            ofFloat2.addListener(new oy8(this, (byte) 1));
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new ny8(this, b3));
            a73 a73Var = a73.f;
            ofFloat2.setInterpolator(a73Var);
            ofFloat2.setDuration(320L);
            ofFloat2.start();
            ofFloat3.setInterpolator(a73Var);
            ofFloat3.setDuration(320L);
            ofFloat3.start();
            this.d.setAlpha(1.0f);
            this.d.setScaleY(1.0f);
            this.d.setScaleX(1.0f);
            this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
            this.c.animate().translationY(bm.M(53.0f)).translationX((this.J - (bm.q.x / 2.0f)) + bm.M(8.0f) + bm.M(26.0f)).setDuration(192L).start();
            animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
        }
        invalidate();
    }

    public final void b() {
        c0d c0dVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = c0dVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), c0dVar.d.getMatrix(), true);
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
        c0d c0dVar = this.f;
        if (!z) {
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            c0dVar.setVisibility(0);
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
                c0dVar.animate().alpha(1.0f).setDuration(250L).start();
            }
        } else if (i == 0) {
            this.b.findViewWithTag("screencast_stub").setVisibility(0);
            b();
            d(false, false);
            c0dVar.animate().alpha(0.0f).setDuration(250L).start();
        } else {
            b();
            this.h = i;
            this.n = false;
            d(true, false);
            c0dVar.animate().alpha(0.0f).setDuration(250L).start();
            if (VoIPService.getSharedInstance() != null) {
                VoIPService.getSharedInstance().switchCamera();
            }
        }
        int i3 = this.x;
        if (i > i3) {
            this.y = i3;
            this.x = i3 + 1;
            ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
            this.V = ofFloat;
        } else {
            this.y = i3;
            this.x = i3 - 1;
            this.w = i;
            ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.V = ofFloat;
        }
        ofFloat.addUpdateListener(new ny8(this, (byte) 3));
        this.V.addListener(new eo(this, i, (byte) 6));
        this.V.setInterpolator(a73.f);
        this.V.setDuration(350L);
        this.V.start();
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
        if (this.E < 1.0f) {
            Point point = bm.q;
            int i = point.x;
            int i2 = point.y + bm.m + bm.n;
            float M = bm.M(28.0f) - (bm.M(28.0f) * this.E);
            this.L.reset();
            Path path = this.L;
            float M2 = this.J + bm.M(33.5f);
            float M3 = this.K + bm.M(26.6f);
            float M4 = bm.M(26.0f);
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(M2, M3, M4, direction);
            int M5 = bm.M(52.0f);
            int M6 = bm.M(52.0f);
            int Y1 = bm.Y1(this.E, M5, i);
            int Y12 = bm.Y1(this.E, M6, i2);
            float M7 = this.H - ((1.0f - this.E) * bm.M(20.0f));
            float M8 = this.I - ((1.0f - this.E) * bm.M(51.0f));
            this.L.addRoundRect(M7, M8, M7 + Y1, M8 + Y12, M, M, direction);
            canvas.clipPath(this.L);
        }
        if (this.G > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f = this.G;
            int i3 = (int) (floatingViewLocation[0] * f);
            int i4 = (int) (floatingViewLocation[1] * f);
            int i5 = floatingViewLocation[2];
            float z = ho4.z(1.0f, f, r5 - i5, i5) / bm.q.x;
            this.L.reset();
            this.L.addRoundRect(0.0f, 0.0f, getWidth() * z, getHeight() * z, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.translate(i3, i4);
            canvas.clipPath(this.L);
            canvas.scale(z, z);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i = this.w;
        n0d[] n0dVarArr = this.e;
        n0d n0dVar = n0dVarArr[i];
        n0d n0dVar2 = i < n0dVarArr.length - 1 ? n0dVarArr[i + 1] : null;
        float measuredWidth = (n0dVar.getMeasuredWidth() / 2) + n0dVar.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (n0dVar2 != null) {
            measuredWidth2 -= (((n0dVar2.getMeasuredWidth() / 2) + n0dVar2.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= n0dVarArr.length) {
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
            n0dVarArr[i2].setAlpha(f);
            n0dVarArr[i2].setScaleX(f2);
            n0dVarArr[i2].setScaleY(f2);
            n0dVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            n0dVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                n0dVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                n0dVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                n0dVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                n0dVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = bm.M(80.0f) + i;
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
