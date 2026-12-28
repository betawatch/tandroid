// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class bc1 extends e {
    public boolean H;
    public xxa I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public ac1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public f98 Z;
    public ae3 a;
    public zg0 a0;
    public zb1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public xxa f0;
    public float g0;
    public TextView h;
    public RectF h0;
    public final o1 i0;
    public float j0;
    public long k0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public bc1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.H = false;
        this.I = null;
        this.J = 0.0f;
        this.K = new PointF[4];
        this.L = new PointF[4];
        this.M = new PointF[4];
        this.N = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.K[i2] = new PointF(-1.0f, -1.0f);
            this.L[i2] = new PointF(-1.0f, -1.0f);
            this.M[i2] = new PointF(-1.0f, -1.0f);
            this.N[i2] = new PointF(-1.0f, -1.0f);
        }
        this.O = new RectF();
        this.P = new RectF();
        this.Q = 0L;
        this.U = 0;
        this.V = 0;
        this.Y = false;
        this.Z = null;
        this.a0 = null;
        this.d0 = 0.0f;
        this.e0 = 0.0f;
        this.g0 = 0.0f;
        this.i0 = new o1(this, (byte) 13);
        this.j0 = 0.0f;
        this.k0 = 0L;
        this.b0 = i;
        if (n0()) {
            Utilities.e.b(new tb1(this, (byte) 7));
        }
        int o = fna.o();
        if (o == 0) {
            this.X = (byte) 8;
        } else if (o != 1) {
            this.X = (byte) 40;
        } else {
            this.X = (byte) 24;
        }
    }

    public static Bitmap m0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        colorMatrix2.preConcat(colorMatrix);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static Bitmap o0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void q0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static xb1 r0(Activity activity, int i, ac1 ac1Var) {
        if (activity == null) {
            return null;
        }
        xb1 xb1Var = new xb1(activity, new jr5[]{new ActionBarLayout(activity, false)}, i, ac1Var);
        xb1Var.w0(false);
        nm.n3(xb1Var, false);
        nm.t3(xb1Var, -16777216, false, null);
        xb1Var.w0(false);
        xb1Var.getWindow().addFlags(512);
        xb1Var.show();
        return xb1Var;
    }

    public static PointF[] s0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.H;
        a aVar = this.actionBar;
        byte b = this.b0;
        a38 a38Var = null;
        if (z) {
            aVar.M(-1, false);
            this.actionBar.L(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            cke.l(aVar, 1, aje.t6, null);
            cke.l(this.actionBar, 3, aje.o8, null);
            cke.l(this.actionBar, 5, aje.u8, null);
        } else {
            aVar.M(aje.v0(null, aje.t6, false), false);
            this.actionBar.L(aje.v0(null, aje.o8, false), false);
            this.actionBar.setTitleColor(aje.v0(null, aje.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!nm.S1() && !n0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                cke.h(aje.r8, aVar2.N0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        yb1 yb1Var = new yb1(this, context);
        yb1Var.setOnTouchListener(new q8((byte) 20));
        this.fragmentView = yb1Var;
        if (n0()) {
            this.fragmentView.postDelayed(new tb1(this, (byte) 6), 450L);
        } else {
            l0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = aje.X5;
            cke.h(i, null, aVar3);
            cke.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.M(-1, false);
            this.actionBar.L(587202559, false);
            yb1Var.setBackgroundColor(-16777216);
            yb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(ki6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(ad6.c());
        paint2.setColor(ro2.p(-1, 40));
        zb1 zb1Var = new zb1(context, paint2);
        this.b = zb1Var;
        zb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        yb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(aje.v0(null, aje.x6, false));
        } else {
            cke.X(textView, aje.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        yb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(ki6.M0(2131747035, null));
            this.c.setText(ki6.M0(2131747034, null));
            cke.X(this.b, aje.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b == 1 || b == 3) {
                this.b.setText(ki6.M0(2131753839, null));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753842, null));
                String[] strArr = {ki6.M0(2131753847, null), ki6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new jm((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new h3f(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new a3f(nm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(nm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(nm.M(10.0f), 0, nm.M(10.0f), nm.M(10.0f));
            a38Var = null;
            this.h.setText(ki6.M0(2131753841, null));
            yb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(R.drawable.qr_flashlight);
            this.w.setBackgroundDrawable(aje.I(nm.M(60.0f), 587202559));
            yb1Var.addView(this.w);
            this.w.setOnClickListener(new o81(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            a38Var = ((LaunchActivity) parentActivity).z1;
        }
        if (a38Var != null && this.a == null) {
            ae3 ae3Var = new ae3((Object) a38Var, (byte) 28);
            a38Var.b.add(ae3Var);
            a38Var.a();
            this.a = ae3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (n0()) {
            return arrayList;
        }
        arrayList.add(new eke(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x6));
        return arrayList;
    }

    public final void l0() {
        TextView textView;
        if (this.fragmentView == null || !CameraView.isCameraAllowed()) {
            return;
        }
        CameraController.getInstance().initCamera(null);
        CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
        this.d = cameraView;
        cameraView.setUseMaxPreview(true);
        this.d.setOptimizeForBarcode(true);
        this.d.setDelegate(new ag0(this, (byte) 29));
        ((ViewGroup) this.fragmentView).addView(this.d, 0, nqh.c(-1.0f, -1));
        if (this.b0 != 0 || (textView = this.h) == null) {
            return;
        }
        this.d.addView(textView);
    }

    public final boolean n0() {
        byte b = this.b0;
        return b == 1 || b == 2 || b == 3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 != -1 || i != 11 || intent == null || intent.getData() == null) {
            return;
        }
        try {
            Point f1 = nm.f1();
            w37 t0 = t0(null, 0, 0, 0, xt5.H(null, intent.getData(), f1.x, f1.y, true));
            if (t0 != null) {
                ac1 ac1Var = this.R;
                if (ac1Var != null) {
                    ac1Var.D((String) t0.b);
                }
                finishFragment();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        CameraView cameraView = this.d;
        if (cameraView != null) {
            cameraView.destroy(false, null);
            this.d = null;
        }
        this.e.quitSafely();
        ae3 ae3Var = this.a;
        if (ae3Var != null) {
            a38 a38Var = (a38) ae3Var.b;
            if (a38Var.b.remove(ae3Var)) {
                a38Var.a();
            }
            this.a = null;
        }
        zg0 zg0Var = this.a0;
        if (zg0Var != null) {
            zg0Var.d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x001c, code lost:
    
        if (r6 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0022, code lost:
    
        if (r6 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0025, code lost:
    
        if (r5 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x002d, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.b) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0035, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.c) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x003d, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.e) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0041, code lost:
    
        if (r5.k == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        if (r5.h != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0049, code lost:
    
        if (r5.o == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x004d, code lost:
    
        if (r5.n == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x004f, code lost:
    
        r15.S = true;
        org.telegram.messenger.camera.CameraController.getInstance().stopPreview(r15.d.getCameraSession());
        nm.h3(new z11(r15, r5, 14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0024, code lost:
    
        r5 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(Bitmap bitmap) {
        to7 to7Var;
        o1 o1Var = this.i0;
        if (this.d != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Size previewSize = this.d.getPreviewSize();
                to7 to7Var2 = null;
                byte b = this.b0;
                if (b == 0) {
                    try {
                        to7Var = MrzRecognizer.j(bitmap);
                    } catch (Exception unused) {
                    }
                } else {
                    int min = (int) (Math.min(previewSize.getWidth(), previewSize.getHeight()) / 1.5f);
                    w37 t0 = t0(previewSize, (previewSize.getWidth() - min) / 2, (previewSize.getHeight() - min) / 2, min, bitmap);
                    boolean z = this.S;
                    if (z) {
                        this.V++;
                    }
                    if (t0 != null) {
                        this.U = 0;
                        String str = (String) t0.b;
                        this.W = str;
                        if (!z) {
                            this.S = true;
                            this.Y = this.R.U(str, new tb1(this, (byte) 0));
                            this.T = SystemClock.elapsedRealtime();
                            nm.h3(new tb1(this, (byte) 1));
                        }
                        nm.h3(new z11(this, t0, (byte) 12));
                    } else if (z) {
                        int i = this.U + 1;
                        this.U = i;
                        if (i > 4 && !this.Y) {
                            this.S = false;
                            this.V = 0;
                            this.W = null;
                            nm.h3(new tb1(this, (byte) 1));
                            nm.i3(o1Var, 500L);
                            return;
                        }
                    }
                    if (((this.V == 0 && t0 != null && ((RectF) t0.c) == null && !this.Y) || (SystemClock.elapsedRealtime() - this.T > 1000 && !this.Y)) && this.W != null) {
                        CameraView cameraView = this.d;
                        if (cameraView != null && cameraView.getCameraSession() != null && b != 3) {
                            CameraController.getInstance().stopPreview(this.d.getCameraSession());
                        }
                        nm.h3(new z11(this, this.W, (byte) 13));
                        if (b == 3) {
                            nm.h3(new tb1(this, (byte) 2));
                        }
                    } else if (this.S) {
                        this.f.postDelayed(new tb1(this, (byte) 3), Math.max(16L, (1000 / this.X) - ((long) this.j0)));
                    }
                }
            } catch (Throwable unused2) {
                nm.h3(new tb1(this, (byte) 8));
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            float f = this.j0;
            long j = this.k0;
            float f2 = (f * j) + elapsedRealtime2;
            long j2 = j + 1;
            this.k0 = j2;
            this.j0 = f2 / j2;
            this.k0 = Math.max(j2, 30L);
            if (this.S) {
                return;
            }
            nm.i3(o1Var, 500L);
            return;
        }
        return;
        to7Var = MrzRecognizer.i(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v25, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final w37 t0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        w37 w37Var;
        w37 w37Var2;
        int i4;
        int i5;
        ip6 ip6Var;
        ?? r3;
        ?? r2;
        bl2 bl2Var;
        w37 w37Var3 = null;
        try {
            RectF rectF = new RectF();
            zg0 zg0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (zg0Var == null || !zg0Var.b.k()) {
                    w37Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            ip6Var = new la9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            pn8 pn8Var = new pn8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            ip6Var = pn8Var;
                        }
                        wa7 u = this.Z.u(new v37(new w37(ip6Var)));
                        mm9[] mm9VarArr = (mm9[]) u.c;
                        String str = (String) u.b;
                        if (mm9VarArr.length == 0) {
                            r3 = null;
                            rectF = null;
                        } else {
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            for (mm9 mm9Var : mm9VarArr) {
                                float f5 = mm9Var.a;
                                float f6 = mm9Var.b;
                                f2 = Math.min(f2, f5);
                                f = Math.max(f, mm9Var.a);
                                f4 = Math.min(f4, f6);
                                f3 = Math.max(f3, f6);
                            }
                            rectF.set(f2, f4, f, f3);
                            if (mm9VarArr.length == 4) {
                                r3 = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    mm9 mm9Var2 = mm9VarArr[i7];
                                    r3[i7] = new PointF(mm9Var2.a / i4, mm9Var2.b / i5);
                                }
                            } else {
                                r3 = null;
                            }
                        }
                        r2 = str;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        w37 w37Var4 = w37Var2;
                        r3 = w37Var4;
                        r2 = w37Var4;
                    }
                } else {
                    if (bitmap != null) {
                        bl2Var = new bl2((byte) 12);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        bl2Var.d = bitmap;
                        qe0 qe0Var = (qe0) bl2Var.b;
                        qe0Var.a = width;
                        qe0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        bl2Var = new bl2((byte) 12);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap == null) {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                        if (wrap.capacity() < width2 * height2) {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                        bl2Var.c = wrap;
                        qe0 qe0Var2 = (qe0) bl2Var.b;
                        qe0Var2.a = width2;
                        qe0Var2.b = height2;
                        i4 = size.getWidth();
                        i5 = size.getWidth();
                    }
                    SparseArray h = this.a0.h(bl2Var);
                    if (h.size() > 0) {
                        yg0 yg0Var = (yg0) h.valueAt(0);
                        String str2 = yg0Var.b;
                        Point[] pointArr = yg0Var.e;
                        r3 = s0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            w37Var2 = null;
                            r2 = str2;
                        } else {
                            int length = pointArr.length;
                            float f7 = Float.MIN_VALUE;
                            float f8 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                w37 w37Var5 = w37Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f8 = Math.min(f8, point.y);
                                f7 = Math.max(f7, point.y);
                                i6++;
                                w37Var3 = w37Var5;
                            }
                            w37Var2 = w37Var3;
                            rectF.set(f2, f8, f, f7);
                            r2 = str2;
                        }
                    } else {
                        w37Var2 = null;
                        if (bitmap != null) {
                            Bitmap m0 = m0(bitmap);
                            bitmap.recycle();
                            bl2 bl2Var2 = new bl2((byte) 12);
                            int width3 = m0.getWidth();
                            int height3 = m0.getHeight();
                            bl2Var2.d = m0;
                            qe0 qe0Var3 = (qe0) bl2Var2.b;
                            qe0Var3.a = width3;
                            qe0Var3.b = height3;
                            i4 = m0.getWidth();
                            i5 = m0.getHeight();
                            SparseArray h2 = this.a0.h(bl2Var2);
                            if (h2.size() > 0) {
                                yg0 yg0Var2 = (yg0) h2.valueAt(0);
                                String str3 = yg0Var2.b;
                                Point[] pointArr2 = yg0Var2.e;
                                r3 = s0(pointArr2, i4, i5);
                                if (pointArr2.length == 0) {
                                    rectF = null;
                                    r2 = str3;
                                } else {
                                    int length2 = pointArr2.length;
                                    float f9 = Float.MIN_VALUE;
                                    float f10 = Float.MAX_VALUE;
                                    while (i6 < length2) {
                                        Point point2 = pointArr2[i6];
                                        f2 = Math.min(f2, point2.x);
                                        f = Math.max(f, point2.x);
                                        f10 = Math.min(f10, point2.y);
                                        f9 = Math.max(f9, point2.y);
                                        i6++;
                                    }
                                    rectF.set(f2, f10, f, f9);
                                    r2 = str3;
                                }
                            } else {
                                Bitmap o0 = o0(m0);
                                m0.recycle();
                                bl2 bl2Var3 = new bl2((byte) 12);
                                int width4 = o0.getWidth();
                                int height4 = o0.getHeight();
                                bl2Var3.d = o0;
                                qe0 qe0Var4 = (qe0) bl2Var3.b;
                                qe0Var4.a = width4;
                                qe0Var4.b = height4;
                                int width5 = m0.getWidth();
                                int height5 = m0.getHeight();
                                SparseArray h3 = this.a0.h(bl2Var3);
                                if (h3.size() > 0) {
                                    yg0 yg0Var3 = (yg0) h3.valueAt(0);
                                    String str4 = yg0Var3.b;
                                    Point[] pointArr3 = yg0Var3.e;
                                    PointF[] s0 = s0(pointArr3, width5, height5);
                                    if (pointArr3.length == 0) {
                                        rectF = null;
                                    } else {
                                        int length3 = pointArr3.length;
                                        float f11 = Float.MIN_VALUE;
                                        float f12 = Float.MAX_VALUE;
                                        while (i6 < length3) {
                                            Point point3 = pointArr3[i6];
                                            f2 = Math.min(f2, point3.x);
                                            f = Math.max(f, point3.x);
                                            f12 = Math.min(f12, point3.y);
                                            f11 = Math.max(f11, point3.y);
                                            i6++;
                                        }
                                        rectF.set(f2, f12, f, f11);
                                    }
                                    r3 = s0;
                                    i5 = height5;
                                    r2 = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        w37 w37Var42 = w37Var2;
                        r3 = w37Var42;
                        r2 = w37Var42;
                    }
                }
                if (TextUtils.isEmpty(r2)) {
                    nm.h3(new tb1(this, (byte) 8));
                    return w37Var2;
                }
                if (this.b0 == 2 && !r2.startsWith("tg://login?token=")) {
                    nm.h3(new tb1(this, (byte) 8));
                    return w37Var2;
                }
                w37 w37Var6 = new w37((byte) 14);
                if (rectF != null) {
                    float M = nm.M(25.0f);
                    float M2 = nm.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i4;
                    float f14 = i5;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                w37Var6.d = r3;
                w37Var6.c = rectF;
                w37Var6.b = r2;
                return w37Var6;
            } catch (Throwable unused) {
                nm.h3(new tb1(this, (byte) 8));
                return w37Var;
            }
        } catch (Throwable unused2) {
            w37Var = w37Var3;
        }
    }

    public final void u0() {
        if (this.h0 == null) {
            this.h0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, r1) / 1.5f);
        float f = width;
        float height = this.fragmentView.getHeight();
        this.h0.set(((width - min) / 2.0f) / f, ((r1 - min) / 2.0f) / height, ((width + min) / 2.0f) / f, ((r1 + min) / 2.0f) / height);
    }
}
