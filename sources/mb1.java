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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class mb1 extends e {
    public boolean E;
    public nva F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public lb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public gw8 W;
    public yf0 X;
    public final byte Y;
    public ValueAnimator Z;
    public gj4 a;
    public float a0;
    public kb1 b;
    public float b0;
    public TextView c;
    public nva c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public RectF e0;
    public Handler f;
    public final p1 f0;
    public float g0;
    public TextView h;
    public long h0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public mb1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.E = false;
        this.F = null;
        this.G = 0.0f;
        this.H = new PointF[4];
        this.I = new PointF[4];
        this.J = new PointF[4];
        this.K = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.H[i2] = new PointF(-1.0f, -1.0f);
            this.I[i2] = new PointF(-1.0f, -1.0f);
            this.J[i2] = new PointF(-1.0f, -1.0f);
            this.K[i2] = new PointF(-1.0f, -1.0f);
        }
        this.L = new RectF();
        this.M = new RectF();
        this.N = 0L;
        this.R = 0;
        this.S = 0;
        this.V = false;
        this.W = null;
        this.X = null;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = new p1(this, (byte) 12);
        this.g0 = 0.0f;
        this.h0 = 0L;
        this.Y = i;
        if (f0()) {
            Utilities.e.b(new eb1(this, (byte) 7));
        }
        int o = mka.o();
        if (o == 0) {
            this.U = (byte) 8;
        } else if (o != 1) {
            this.U = (byte) 40;
        } else {
            this.U = (byte) 24;
        }
    }

    public static Bitmap e0(Bitmap bitmap) {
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

    public static Bitmap g0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void i0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static ib1 j0(Activity activity, int i, lb1 lb1Var) {
        if (activity == null) {
            return null;
        }
        ib1 ib1Var = new ib1(activity, new so5[]{new ActionBarLayout(activity, false)}, i, lb1Var);
        ib1Var.v0(false);
        pl.k3(ib1Var, false);
        pl.q3(ib1Var, -16777216, false, null);
        ib1Var.v0(false);
        ib1Var.getWindow().addFlags(512);
        ib1Var.show();
        return ib1Var;
    }

    public static PointF[] k0(Point[] pointArr, int i, int i2) {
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
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        dz7 dz7Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            uub.l(aVar, 1, wtb.z6, null);
            uub.l(this.actionBar, 3, wtb.u8, null);
            uub.l(this.actionBar, 5, wtb.A8, null);
        } else {
            aVar.L(wtb.w0(null, wtb.z6, false), false);
            this.actionBar.K(wtb.w0(null, wtb.u8, false), false);
            this.actionBar.setTitleColor(wtb.w0(null, wtb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!pl.Q1() && !f0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                uub.h(wtb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 17));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        jb1 jb1Var = new jb1(this, context);
        jb1Var.setOnTouchListener(new p8((byte) 21));
        this.fragmentView = jb1Var;
        if (f0()) {
            this.fragmentView.postDelayed(new eb1(this, (byte) 6), 450L);
        } else {
            d0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = wtb.d6;
            uub.h(i, null, aVar3);
            uub.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            jb1Var.setBackgroundColor(-16777216);
            jb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(qf6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(ea6.c());
        paint2.setColor(mo2.o(-1, 40));
        kb1 kb1Var = new kb1(context, paint2);
        this.b = kb1Var;
        kb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        jb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(wtb.w0(null, wtb.D6, false));
        } else {
            uub.X(textView, wtb.D6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        jb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(qf6.M0(2131747184, null));
            this.c.setText(qf6.M0(2131747183, null));
            uub.X(this.b, wtb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b == 1 || b == 3) {
                this.b.setText(qf6.M0(2131753870, null));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qf6.M0(2131753873, null));
                String[] strArr = {qf6.M0(2131753878, null), qf6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new ll((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new gec(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new zdc(pl.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(pl.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(pl.M(10.0f), 0, pl.M(10.0f), pl.M(10.0f));
            dz7Var = null;
            this.h.setText(qf6.M0(2131753872, null));
            jb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(R.drawable.qr_flashlight);
            this.w.setBackgroundDrawable(wtb.K(pl.M(60.0f), 587202559));
            jb1Var.addView(this.w);
            this.w.setOnClickListener(new s91(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            dz7Var = ((LaunchActivity) parentActivity).t1;
        }
        if (dz7Var != null && this.a == null) {
            gj4 gj4Var = new gj4((Object) dz7Var, (byte) 20);
            dz7Var.b.add(gj4Var);
            dz7Var.a();
            this.a = gj4Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final void d0() {
        TextView textView;
        if (this.fragmentView == null || !CameraView.isCameraAllowed()) {
            return;
        }
        CameraController.getInstance().initCamera(null);
        CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
        this.d = cameraView;
        cameraView.setUseMaxPreview(true);
        this.d.setOptimizeForBarcode(true);
        this.d.setDelegate(new bh0(this, (byte) 27));
        ((ViewGroup) this.fragmentView).addView(this.d, 0, sye.c(-1.0f, -1));
        if (this.Y != 0 || (textView = this.h) == null) {
            return;
        }
        this.d.addView(textView);
    }

    public final boolean f0() {
        byte b = this.Y;
        return b == 1 || b == 2 || b == 3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (f0()) {
            return arrayList;
        }
        arrayList.add(new wub(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D6));
        return arrayList;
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
    
        r15.P = true;
        org.telegram.messenger.camera.CameraController.getInstance().stopPreview(r15.d.getCameraSession());
        pl.e3(new y31(r15, r5, 11));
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
    public final void h0(Bitmap bitmap) {
        hm7 hm7Var;
        p1 p1Var = this.f0;
        if (this.d != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Size previewSize = this.d.getPreviewSize();
                hm7 hm7Var2 = null;
                byte b = this.Y;
                if (b == 0) {
                    try {
                        hm7Var = MrzRecognizer.j(bitmap);
                    } catch (Exception unused) {
                    }
                } else {
                    int min = (int) (Math.min(previewSize.getWidth(), previewSize.getHeight()) / 1.5f);
                    p17 l0 = l0(previewSize, (previewSize.getWidth() - min) / 2, (previewSize.getHeight() - min) / 2, min, bitmap);
                    boolean z = this.P;
                    if (z) {
                        this.S++;
                    }
                    if (l0 != null) {
                        this.R = 0;
                        String str = (String) l0.b;
                        this.T = str;
                        if (!z) {
                            this.P = true;
                            this.V = this.O.I(str, new eb1(this, (byte) 0));
                            this.Q = SystemClock.elapsedRealtime();
                            pl.e3(new eb1(this, (byte) 1));
                        }
                        pl.e3(new y31(this, l0, (byte) 9));
                    } else if (z) {
                        int i = this.R + 1;
                        this.R = i;
                        if (i > 4 && !this.V) {
                            this.P = false;
                            this.S = 0;
                            this.T = null;
                            pl.e3(new eb1(this, (byte) 1));
                            pl.f3(p1Var, 500L);
                            return;
                        }
                    }
                    if (((this.S == 0 && l0 != null && ((RectF) l0.c) == null && !this.V) || (SystemClock.elapsedRealtime() - this.Q > 1000 && !this.V)) && this.T != null) {
                        CameraView cameraView = this.d;
                        if (cameraView != null && cameraView.getCameraSession() != null && b != 3) {
                            CameraController.getInstance().stopPreview(this.d.getCameraSession());
                        }
                        pl.e3(new y31(this, this.T, (byte) 10));
                        if (b == 3) {
                            pl.e3(new eb1(this, (byte) 2));
                        }
                    } else if (this.P) {
                        this.f.postDelayed(new eb1(this, (byte) 3), Math.max(16L, (1000 / this.U) - ((long) this.g0)));
                    }
                }
            } catch (Throwable unused2) {
                pl.e3(new eb1(this, (byte) 8));
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            float f = this.g0;
            long j = this.h0;
            float f2 = (f * j) + elapsedRealtime2;
            long j2 = j + 1;
            this.h0 = j2;
            this.g0 = f2 / j2;
            this.h0 = Math.max(j2, 30L);
            if (this.P) {
                return;
            }
            pl.f3(p1Var, 500L);
            return;
        }
        return;
        hm7Var = MrzRecognizer.i(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r5v20, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r5v21, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final p17 l0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        p17 p17Var;
        RectF rectF;
        yf0 yf0Var;
        float f;
        float f2;
        int i4;
        p17 p17Var2;
        int i5;
        int i6;
        mm6 mm6Var;
        ?? r5;
        ?? r2;
        oo3 oo3Var;
        p17 p17Var3 = null;
        try {
            rectF = new RectF();
            yf0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            p17Var = p17Var3;
        }
        try {
            if (yf0Var == null || !yf0Var.b.k()) {
                p17Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        mm6Var = new h79(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width;
                    } else {
                        kk8 kk8Var = new kk8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        mm6Var = kk8Var;
                    }
                    oo3 j = this.W.j(new bj2((Object) new p17(mm6Var), (byte) 9));
                    vj9[] vj9VarArr = (vj9[]) j.b;
                    String str = (String) j.c;
                    if (vj9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        for (vj9 vj9Var : vj9VarArr) {
                            float f5 = vj9Var.a;
                            float f6 = vj9Var.b;
                            f2 = Math.min(f2, f5);
                            f = Math.max(f, vj9Var.a);
                            f4 = Math.min(f4, f6);
                            f3 = Math.max(f3, f6);
                        }
                        rectF.set(f2, f4, f, f3);
                        if (vj9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                vj9 vj9Var2 = vj9VarArr[i7];
                                r5[i7] = new PointF(vj9Var2.a / i5, vj9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    r2 = str;
                } else {
                    i5 = 1;
                    i6 = 1;
                    p17 p17Var4 = p17Var2;
                    r5 = p17Var4;
                    r2 = p17Var4;
                }
            } else {
                if (bitmap != null) {
                    oo3Var = new oo3((byte) 4);
                    int width2 = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    oo3Var.d = bitmap;
                    pd0 pd0Var = (pd0) oo3Var.b;
                    pd0Var.a = width2;
                    pd0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    oo3Var = new oo3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width3 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap == null) {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                    if (wrap.capacity() < width3 * height2) {
                        throw new IllegalArgumentException("Invalid image data size.");
                    }
                    oo3Var.c = wrap;
                    pd0 pd0Var2 = (pd0) oo3Var.b;
                    pd0Var2.a = width3;
                    pd0Var2.b = height2;
                    i5 = size.getWidth();
                    i6 = size.getWidth();
                }
                SparseArray h = this.X.h(oo3Var);
                if (h.size() > 0) {
                    xf0 xf0Var = (xf0) h.valueAt(0);
                    String str2 = xf0Var.b;
                    Point[] pointArr = xf0Var.e;
                    r5 = k0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        p17Var2 = null;
                        r2 = str2;
                    } else {
                        int length = pointArr.length;
                        float f7 = Float.MIN_VALUE;
                        float f8 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            p17 p17Var5 = p17Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f8 = Math.min(f8, point.y);
                            f7 = Math.max(f7, point.y);
                            i4++;
                            p17Var3 = p17Var5;
                        }
                        p17Var2 = p17Var3;
                        rectF.set(f2, f8, f, f7);
                        r2 = str2;
                    }
                } else {
                    p17Var2 = null;
                    if (bitmap != null) {
                        Bitmap e0 = e0(bitmap);
                        bitmap.recycle();
                        oo3 oo3Var2 = new oo3((byte) 4);
                        int width4 = e0.getWidth();
                        int height3 = e0.getHeight();
                        oo3Var2.d = e0;
                        pd0 pd0Var3 = (pd0) oo3Var2.b;
                        pd0Var3.a = width4;
                        pd0Var3.b = height3;
                        i5 = e0.getWidth();
                        i6 = e0.getHeight();
                        SparseArray h2 = this.X.h(oo3Var2);
                        if (h2.size() > 0) {
                            xf0 xf0Var2 = (xf0) h2.valueAt(0);
                            String str3 = xf0Var2.b;
                            Point[] pointArr2 = xf0Var2.e;
                            r5 = k0(pointArr2, i5, i6);
                            if (pointArr2.length == 0) {
                                rectF = null;
                                r2 = str3;
                            } else {
                                int length2 = pointArr2.length;
                                float f9 = Float.MIN_VALUE;
                                float f10 = Float.MAX_VALUE;
                                while (i4 < length2) {
                                    Point point2 = pointArr2[i4];
                                    f2 = Math.min(f2, point2.x);
                                    f = Math.max(f, point2.x);
                                    f10 = Math.min(f10, point2.y);
                                    f9 = Math.max(f9, point2.y);
                                    i4++;
                                }
                                rectF.set(f2, f10, f, f9);
                                r2 = str3;
                            }
                        } else {
                            Bitmap g0 = g0(e0);
                            e0.recycle();
                            oo3 oo3Var3 = new oo3((byte) 4);
                            int width5 = g0.getWidth();
                            int height4 = g0.getHeight();
                            oo3Var3.d = g0;
                            pd0 pd0Var4 = (pd0) oo3Var3.b;
                            pd0Var4.a = width5;
                            pd0Var4.b = height4;
                            int width6 = e0.getWidth();
                            int height5 = e0.getHeight();
                            SparseArray h3 = this.X.h(oo3Var3);
                            if (h3.size() > 0) {
                                xf0 xf0Var3 = (xf0) h3.valueAt(0);
                                String str4 = xf0Var3.b;
                                Point[] pointArr3 = xf0Var3.e;
                                r5 = k0(pointArr3, width6, height5);
                                if (pointArr3.length == 0) {
                                    rectF = null;
                                } else {
                                    int length3 = pointArr3.length;
                                    float f11 = Float.MIN_VALUE;
                                    float f12 = Float.MAX_VALUE;
                                    while (i4 < length3) {
                                        Point point3 = pointArr3[i4];
                                        f2 = Math.min(f2, point3.x);
                                        f = Math.max(f, point3.x);
                                        f12 = Math.min(f12, point3.y);
                                        f11 = Math.max(f11, point3.y);
                                        i4++;
                                    }
                                    rectF.set(f2, f12, f, f11);
                                }
                                i6 = height5;
                                r2 = str4;
                                i5 = width6;
                            } else {
                                i5 = width6;
                                i6 = height5;
                            }
                        }
                    }
                    p17 p17Var42 = p17Var2;
                    r5 = p17Var42;
                    r2 = p17Var42;
                }
            }
            if (TextUtils.isEmpty(r2)) {
                pl.e3(new eb1(this, (byte) 8));
                return p17Var2;
            }
            if (this.Y == 2 && !r2.startsWith("tg://login?token=")) {
                pl.e3(new eb1(this, (byte) 8));
                return p17Var2;
            }
            p17 p17Var6 = new p17((byte) 13);
            if (rectF != null) {
                float M = pl.M(25.0f);
                float M2 = pl.M(15.0f);
                rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                float f13 = i5;
                float f14 = i6;
                rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
            }
            p17Var6.d = r5;
            p17Var6.c = rectF;
            p17Var6.b = r2;
            return p17Var6;
        } catch (Throwable unused2) {
            pl.e3(new eb1(this, (byte) 8));
            return p17Var;
        }
    }

    public final void m0() {
        if (this.e0 == null) {
            this.e0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, r1) / 1.5f);
        float f = width;
        float height = this.fragmentView.getHeight();
        this.e0.set(((width - min) / 2.0f) / f, ((r1 - min) / 2.0f) / height, ((width + min) / 2.0f) / f, ((r1 + min) / 2.0f) / height);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 != -1 || i != 11 || intent == null || intent.getData() == null) {
            return;
        }
        try {
            Point d1 = pl.d1();
            p17 l0 = l0(null, 0, 0, 0, dr5.H(null, intent.getData(), d1.x, d1.y, true));
            if (l0 != null) {
                lb1 lb1Var = this.O;
                if (lb1Var != null) {
                    lb1Var.w((String) l0.b);
                }
                finishFragment();
            }
        } catch (Throwable th) {
            ve4.g(th, true);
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
        gj4 gj4Var = this.a;
        if (gj4Var != null) {
            dz7 dz7Var = (dz7) gj4Var.b;
            if (dz7Var.b.remove(gj4Var)) {
                dz7Var.a();
            }
            this.a = null;
        }
        yf0 yf0Var = this.X;
        if (yf0Var != null) {
            yf0Var.d();
        }
    }
}
