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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class cv8 extends FrameLayout implements VoIPService.StateListener {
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
    public final wp Q;
    public final wp R;
    public final em7 S;
    public final em7 T;
    public final GestureDetector U;
    public ValueAnimator V;
    public boolean a;
    public final p66 b;
    public final av8 c;
    public final gwb d;
    public final quc[] e;
    public final guc f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public cv8(Context context, float f, float f2) {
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
        this.Q = new wp(80, 80);
        this.R = new wp(80, 80);
        this.S = new em7(true, -10497967, -16730994, -5649306, -10833593);
        this.T = new em7(true, -16735258, -14061833, -15151390, -12602625);
        this.J = f;
        this.K = f2;
        this.e = new quc[3];
        gsc gscVar = (gsc) this;
        this.U = new GestureDetector(context, new zu8(gscVar));
        p66 p66Var = new p66((byte) 15, context, gscVar);
        this.b = p66Var;
        p66Var.setClickable(true);
        addView(p66Var, n0f.c(-1.0f, -1));
        guc gucVar = new guc(context, false, false);
        this.f = gucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        fuc fucVar = gucVar.d;
        fucVar.setScalingType(scalingType);
        gucVar.b0 = (byte) 1;
        gucVar.d0 = true;
        fucVar.setAlpha(0.0f);
        fucVar.setRotateTextureWithScreen(true);
        fucVar.setUseCameraRotation(true);
        addView(gucVar, n0f.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new je0(false));
        aVar.setBackgroundColor(0);
        qwb.l(aVar, 1, svb.Wg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new qu8(gscVar, (byte) 2));
        addView(aVar);
        av8 av8Var = new av8(gscVar, getContext());
        this.c = av8Var;
        av8Var.setMaxLines(1);
        av8Var.setEllipsize(null);
        av8Var.setMinWidth(ul.M(64.0f));
        av8Var.setTag(-1);
        av8Var.setTextSize(1, 14.0f);
        int i = svb.ch;
        qwb.X(av8Var, i, null);
        av8Var.setGravity(17);
        av8Var.setTypeface(ul.o());
        av8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        av8Var.setContentDescription(fg6.M0(2131742834, null));
        int M = ul.M(8.0f);
        int o = qo2.o(svb.x0(null, i, false), 76);
        av8Var.setForeground(svb.i0(M, M, M, M, 0, o, o));
        av8Var.setPadding(0, ul.M(12.0f), 0, ul.M(12.0f));
        av8Var.setOnClickListener(new gu8(gscVar, (byte) 3));
        addView(av8Var, n0f.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        gwb gwbVar = new gwb((byte) 11, context, gscVar);
        this.d = gwbVar;
        gwbVar.setClipChildren(false);
        addView(gwbVar, n0f.e(-1, 64, 80));
        int i2 = 0;
        while (i2 < this.e.length) {
            String M0 = i2 == 0 ? fg6.M0(2131742853, null) : i2 == 1 ? fg6.M0(2131742999, null) : fg6.M0(2131743087, null);
            this.e[i2] = new quc(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(ul.M(16.0f), 0, ul.M(10.0f), 0);
            this.d.addView(this.e[i2], n0f.o(-2, -1));
            this.e[i2].setOnClickListener(new w0(gscVar, i2, (byte) 20));
            i2++;
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new bv8());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        p66 p66Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new em7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.screencast_big);
        frameLayout.addView(imageView, n0f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(fg6.M0(2131742817, null));
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.o());
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        p66Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(R.drawable.icplaceholder);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        p66Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new nz1(gscVar, f, f2, (byte) 5));
        ofFloat.addListener(new m58(gscVar, (byte) 25));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ud6(gscVar, (byte) 22));
        n63 n63Var = n63.f;
        ofFloat.setInterpolator(n63Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(n63Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(ul.M(53.0f));
        this.c.setTranslationX((f - (ul.q.x / 2.0f)) + ul.M(8.0f) + ul.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.P = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.a || this.E != 1.0f) {
            return;
        }
        gsc gscVar = (gsc) this;
        byte b = 0;
        gscVar.W.w.T = false;
        gscVar.W.w.invalidate();
        byte b2 = 1;
        this.a = true;
        b();
        msc mscVar = gscVar.W;
        mscVar.o0 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        mscVar.u0.setLockOnScreen(false);
        byte b3 = 2;
        if (z2) {
            mscVar.n0 = true;
            if (sharedInstance != null && !z) {
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.switchToSpeaker();
            }
            if (sharedInstance != null) {
                mscVar.m(mscVar.f, sharedInstance, true);
            }
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        mscVar.q0 = mscVar.p0;
        mscVar.y();
        if (gscVar.W.m0 && z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new xu8(this, b));
            ofFloat.setInterpolator(n63.f);
            ofFloat.setStartDelay(60L);
            ofFloat.setDuration(350L);
            ofFloat.addListener(new yu8(this, (byte) 2));
            ofFloat.start();
            this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
        } else if (z2) {
            animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(n63.f).setListener(new yu8(this, (byte) 0));
        } else {
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat2.addUpdateListener(new xu8(this, b2));
            ofFloat2.addListener(new yu8(this, (byte) 1));
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat3.addUpdateListener(new xu8(this, b3));
            n63 n63Var = n63.f;
            ofFloat2.setInterpolator(n63Var);
            ofFloat2.setDuration(320L);
            ofFloat2.start();
            ofFloat3.setInterpolator(n63Var);
            ofFloat3.setDuration(320L);
            ofFloat3.start();
            this.d.setAlpha(1.0f);
            this.d.setScaleY(1.0f);
            this.d.setScaleX(1.0f);
            this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
            this.c.animate().translationY(ul.M(53.0f)).translationX((this.J - (ul.q.x / 2.0f)) + ul.M(8.0f) + ul.M(26.0f)).setDuration(192L).start();
            animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
        }
        invalidate();
    }

    public final void b() {
        guc gucVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = gucVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), gucVar.d.getMatrix(), true);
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
        guc gucVar = this.f;
        if (!z) {
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            gucVar.setVisibility(0);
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
                gucVar.animate().alpha(1.0f).setDuration(250L).start();
            }
        } else if (i == 0) {
            this.b.findViewWithTag("screencast_stub").setVisibility(0);
            b();
            d(false, false);
            gucVar.animate().alpha(0.0f).setDuration(250L).start();
        } else {
            b();
            this.h = i;
            this.n = false;
            d(true, false);
            gucVar.animate().alpha(0.0f).setDuration(250L).start();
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
        ofFloat.addUpdateListener(new xu8(this, (byte) 3));
        this.V.addListener(new vn(this, i, (byte) 6));
        this.V.setInterpolator(n63.f);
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
            Point point = ul.q;
            int i = point.x;
            int i2 = point.y + ul.m + ul.n;
            float M = ul.M(28.0f) - (ul.M(28.0f) * this.E);
            this.L.reset();
            Path path = this.L;
            float M2 = this.J + ul.M(33.5f);
            float M3 = this.K + ul.M(26.6f);
            float M4 = ul.M(26.0f);
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(M2, M3, M4, direction);
            int M5 = ul.M(52.0f);
            int M6 = ul.M(52.0f);
            int W1 = ul.W1(this.E, M5, i);
            int W12 = ul.W1(this.E, M6, i2);
            float M7 = this.H - ((1.0f - this.E) * ul.M(20.0f));
            float M8 = this.I - ((1.0f - this.E) * ul.M(51.0f));
            this.L.addRoundRect(M7, M8, M7 + W1, M8 + W12, M, M, direction);
            canvas.clipPath(this.L);
        }
        if (this.G > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f = this.G;
            int i3 = (int) (floatingViewLocation[0] * f);
            int i4 = (int) (floatingViewLocation[1] * f);
            int i5 = floatingViewLocation[2];
            float A = xg4.A(1.0f, f, r5 - i5, i5) / ul.q.x;
            this.L.reset();
            this.L.addRoundRect(0.0f, 0.0f, getWidth() * A, getHeight() * A, ul.M(6.0f), ul.M(6.0f), Path.Direction.CW);
            canvas.translate(i3, i4);
            canvas.clipPath(this.L);
            canvas.scale(A, A);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        int i = this.w;
        quc[] qucVarArr = this.e;
        quc qucVar = qucVarArr[i];
        quc qucVar2 = i < qucVarArr.length - 1 ? qucVarArr[i + 1] : null;
        float measuredWidth = (qucVar.getMeasuredWidth() / 2) + qucVar.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (qucVar2 != null) {
            measuredWidth2 -= (((qucVar2.getMeasuredWidth() / 2) + qucVar2.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= qucVarArr.length) {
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
            qucVarArr[i2].setAlpha(f);
            qucVarArr[i2].setScaleX(f2);
            qucVarArr[i2].setScaleY(f2);
            qucVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            qucVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                qucVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                qucVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                qucVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                qucVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(ul.M(64.0f), TLObject.FLAG_30), 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = ul.M(80.0f) + i;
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
