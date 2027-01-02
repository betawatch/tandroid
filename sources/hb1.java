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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class hb1 extends e {
    public boolean H;
    public eoa I;
    public float J;
    public final PointF[] K;
    public final PointF[] L;
    public final PointF[] M;
    public final PointF[] N;
    public final RectF O;
    public final RectF P;
    public long Q;
    public gb1 R;
    public boolean S;
    public long T;
    public int U;
    public int V;
    public String W;
    public final byte X;
    public boolean Y;
    public i88 Z;
    public kg4 a;
    public sg0 a0;
    public fb1 b;
    public final byte b0;
    public TextView c;
    public ValueAnimator c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public float e0;
    public Handler f;
    public eoa f0;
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
    public hb1(int i) {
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
        if (l0()) {
            Utilities.e.b(new za1(this, (byte) 7));
        }
        int o = yda.o();
        if (o == 0) {
            this.X = (byte) 8;
        } else if (o != 1) {
            this.X = (byte) 40;
        } else {
            this.X = (byte) 24;
        }
    }

    public static Bitmap k0(Bitmap bitmap) {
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

    public static Bitmap m0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void p0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static db1 r0(Activity activity, int i, gb1 gb1Var) {
        if (activity == null) {
            return null;
        }
        db1 db1Var = new db1(activity, new hm5[]{new ActionBarLayout(activity, false)}, i, gb1Var);
        db1Var.w0(false);
        pm.n3(db1Var, false);
        pm.t3(db1Var, -16777216, false, null);
        db1Var.w0(false);
        db1Var.getWindow().addFlags(512);
        db1Var.show();
        return db1Var;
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
        rx7 rx7Var = null;
        if (z) {
            aVar.M(-1, false);
            this.actionBar.L(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            fwe.l(aVar, 1, eve.t6, null);
            fwe.l(this.actionBar, 3, eve.o8, null);
            fwe.l(this.actionBar, 5, eve.u8, null);
        } else {
            aVar.M(eve.v0(null, eve.t6, false), false);
            this.actionBar.L(eve.v0(null, eve.o8, false), false);
            this.actionBar.setTitleColor(eve.v0(null, eve.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!pm.S1() && !l0()) {
            a aVar2 = this.actionBar;
            if (aVar2.M && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                fwe.h(eve.r8, aVar2.N0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        eb1 eb1Var = new eb1(this, context);
        eb1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = eb1Var;
        if (l0()) {
            this.fragmentView.postDelayed(new za1(this, (byte) 6), 450L);
        } else {
            j0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = eve.X5;
            fwe.h(i, null, aVar3);
            fwe.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.M(-1, false);
            this.actionBar.L(587202559, false);
            eb1Var.setBackgroundColor(-16777216);
            eb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(md6.M0(2131753839, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(n76.c());
        paint2.setColor(im2.p(-1, 40));
        fb1 fb1Var = new fb1(context, paint2);
        this.b = fb1Var;
        fb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        eb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(eve.v0(null, eve.x6, false));
        } else {
            fwe.X(textView, eve.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        eb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(md6.M0(2131747002, null));
            this.c.setText(md6.M0(2131747001, null));
            fwe.X(this.b, eve.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b == 1 || b == 3) {
                this.b.setText(md6.M0(2131753839, null));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131753842, null));
                String[] strArr = {md6.M0(2131753847, null), md6.M0(2131753837, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new lm((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new dff(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new wef(pm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(pm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(10.0f));
            rx7Var = null;
            this.h.setText(md6.M0(2131753841, null));
            eb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(R.drawable.qr_flashlight);
            this.w.setBackgroundDrawable(eve.I(pm.M(60.0f), 587202559));
            eb1Var.addView(this.w);
            this.w.setOnClickListener(new x71(this, (byte) 4));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            rx7Var = ((LaunchActivity) parentActivity).z1;
        }
        if (rx7Var != null && this.a == null) {
            kg4 kg4Var = new kg4(rx7Var);
            rx7Var.b.add(kg4Var);
            rx7Var.a();
            this.a = kg4Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (l0()) {
            return arrayList;
        }
        arrayList.add(new hwe(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x6));
        return arrayList;
    }

    public final void j0() {
        TextView textView;
        if (this.fragmentView == null || !CameraView.isCameraAllowed()) {
            return;
        }
        CameraController.getInstance().initCamera(null);
        CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
        this.d = cameraView;
        cameraView.setUseMaxPreview(true);
        this.d.setOptimizeForBarcode(true);
        this.d.setDelegate(new tf0(this, (byte) 29));
        ((ViewGroup) this.fragmentView).addView(this.d, 0, f2i.c(-1.0f, -1));
        if (this.b0 != 0 || (textView = this.h) == null) {
            return;
        }
        this.d.addView(textView);
    }

    public final boolean l0() {
        byte b = this.b0;
        return b == 1 || b == 2 || b == 3;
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
        pm.h3(new k11(r15, r5, 14));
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
    public final void n0(Bitmap bitmap) {
        dj7 dj7Var;
        o1 o1Var = this.i0;
        if (this.d != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Size previewSize = this.d.getPreviewSize();
                dj7 dj7Var2 = null;
                byte b = this.b0;
                if (b == 0) {
                    try {
                        dj7Var = MrzRecognizer.j(bitmap);
                    } catch (Exception unused) {
                    }
                } else {
                    int min = (int) (Math.min(previewSize.getWidth(), previewSize.getHeight()) / 1.5f);
                    yy6 t0 = t0(previewSize, (previewSize.getWidth() - min) / 2, (previewSize.getHeight() - min) / 2, min, bitmap);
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
                            this.Y = this.R.q0(str, new za1(this, (byte) 0));
                            this.T = SystemClock.elapsedRealtime();
                            pm.h3(new za1(this, (byte) 1));
                        }
                        pm.h3(new k11(this, t0, (byte) 12));
                    } else if (z) {
                        int i = this.U + 1;
                        this.U = i;
                        if (i > 4 && !this.Y) {
                            this.S = false;
                            this.V = 0;
                            this.W = null;
                            pm.h3(new za1(this, (byte) 1));
                            pm.i3(o1Var, 500L);
                            return;
                        }
                    }
                    if (((this.V == 0 && t0 != null && ((RectF) t0.c) == null && !this.Y) || (SystemClock.elapsedRealtime() - this.T > 1000 && !this.Y)) && this.W != null) {
                        CameraView cameraView = this.d;
                        if (cameraView != null && cameraView.getCameraSession() != null && b != 3) {
                            CameraController.getInstance().stopPreview(this.d.getCameraSession());
                        }
                        pm.h3(new k11(this, this.W, (byte) 13));
                        if (b == 3) {
                            pm.h3(new za1(this, (byte) 2));
                        }
                    } else if (this.S) {
                        this.f.postDelayed(new za1(this, (byte) 3), Math.max(16L, (1000 / this.X) - ((long) this.j0)));
                    }
                }
            } catch (Throwable unused2) {
                pm.h3(new za1(this, (byte) 8));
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
            pm.i3(o1Var, 500L);
            return;
        }
        return;
        dj7Var = MrzRecognizer.i(bitmap);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 != -1 || i != 11 || intent == null || intent.getData() == null) {
            return;
        }
        try {
            Point f1 = pm.f1();
            yy6 t0 = t0(null, 0, 0, 0, uo5.H(null, intent.getData(), f1.x, f1.y, true));
            if (t0 != null) {
                gb1 gb1Var = this.R;
                if (gb1Var != null) {
                    gb1Var.J((String) t0.b);
                }
                finishFragment();
            }
        } catch (Throwable th) {
            xc4.g(th, true);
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
        kg4 kg4Var = this.a;
        if (kg4Var != null) {
            rx7 rx7Var = (rx7) kg4Var.a;
            if (rx7Var.b.remove(kg4Var)) {
                rx7Var.a();
            }
            this.a = null;
        }
        sg0 sg0Var = this.a0;
        if (sg0Var != null) {
            sg0Var.l();
        }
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
    public final yy6 t0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        yy6 yy6Var;
        yy6 yy6Var2;
        int i4;
        int i5;
        ik6 ik6Var;
        ?? r3;
        ?? r2;
        qg2 qg2Var;
        yy6 yy6Var3 = null;
        try {
            RectF rectF = new RectF();
            sg0 sg0Var = this.a0;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (sg0Var == null || !sg0Var.b.k()) {
                    yy6Var2 = null;
                    if (this.Z != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            ik6Var = new j39(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            th8 th8Var = new th8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            ik6Var = th8Var;
                        }
                        lu6 R = this.Z.R(new xy6(new yy6(ik6Var)));
                        xe9[] xe9VarArr = (xe9[]) R.b;
                        String str = (String) R.c;
                        if (xe9VarArr.length == 0) {
                            r3 = null;
                            rectF = null;
                        } else {
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            for (xe9 xe9Var : xe9VarArr) {
                                float f5 = xe9Var.a;
                                float f6 = xe9Var.b;
                                f2 = Math.min(f2, f5);
                                f = Math.max(f, xe9Var.a);
                                f4 = Math.min(f4, f6);
                                f3 = Math.max(f3, f6);
                            }
                            rectF.set(f2, f4, f, f3);
                            if (xe9VarArr.length == 4) {
                                r3 = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    xe9 xe9Var2 = xe9VarArr[i7];
                                    r3[i7] = new PointF(xe9Var2.a / i4, xe9Var2.b / i5);
                                }
                            } else {
                                r3 = null;
                            }
                        }
                        r2 = str;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        yy6 yy6Var4 = yy6Var2;
                        r3 = yy6Var4;
                        r2 = yy6Var4;
                    }
                } else {
                    if (bitmap != null) {
                        qg2Var = new qg2((byte) 16);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        qg2Var.d = bitmap;
                        ke0 ke0Var = (ke0) qg2Var.b;
                        ke0Var.a = width;
                        ke0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        qg2Var = new qg2((byte) 16);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap == null) {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                        if (wrap.capacity() < width2 * height2) {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                        qg2Var.c = wrap;
                        ke0 ke0Var2 = (ke0) qg2Var.b;
                        ke0Var2.a = width2;
                        ke0Var2.b = height2;
                        i4 = size.getWidth();
                        i5 = size.getWidth();
                    }
                    SparseArray q = this.a0.q(qg2Var);
                    if (q.size() > 0) {
                        rg0 rg0Var = (rg0) q.valueAt(0);
                        String str2 = rg0Var.b;
                        Point[] pointArr = rg0Var.e;
                        r3 = s0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            yy6Var2 = null;
                            r2 = str2;
                        } else {
                            int length = pointArr.length;
                            float f7 = Float.MIN_VALUE;
                            float f8 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                yy6 yy6Var5 = yy6Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f8 = Math.min(f8, point.y);
                                f7 = Math.max(f7, point.y);
                                i6++;
                                yy6Var3 = yy6Var5;
                            }
                            yy6Var2 = yy6Var3;
                            rectF.set(f2, f8, f, f7);
                            r2 = str2;
                        }
                    } else {
                        yy6Var2 = null;
                        if (bitmap != null) {
                            Bitmap k0 = k0(bitmap);
                            bitmap.recycle();
                            qg2 qg2Var2 = new qg2((byte) 16);
                            int width3 = k0.getWidth();
                            int height3 = k0.getHeight();
                            qg2Var2.d = k0;
                            ke0 ke0Var3 = (ke0) qg2Var2.b;
                            ke0Var3.a = width3;
                            ke0Var3.b = height3;
                            i4 = k0.getWidth();
                            i5 = k0.getHeight();
                            SparseArray q2 = this.a0.q(qg2Var2);
                            if (q2.size() > 0) {
                                rg0 rg0Var2 = (rg0) q2.valueAt(0);
                                String str3 = rg0Var2.b;
                                Point[] pointArr2 = rg0Var2.e;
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
                                Bitmap m0 = m0(k0);
                                k0.recycle();
                                qg2 qg2Var3 = new qg2((byte) 16);
                                int width4 = m0.getWidth();
                                int height4 = m0.getHeight();
                                qg2Var3.d = m0;
                                ke0 ke0Var4 = (ke0) qg2Var3.b;
                                ke0Var4.a = width4;
                                ke0Var4.b = height4;
                                int width5 = k0.getWidth();
                                int height5 = k0.getHeight();
                                SparseArray q3 = this.a0.q(qg2Var3);
                                if (q3.size() > 0) {
                                    rg0 rg0Var3 = (rg0) q3.valueAt(0);
                                    String str4 = rg0Var3.b;
                                    Point[] pointArr3 = rg0Var3.e;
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
                        yy6 yy6Var42 = yy6Var2;
                        r3 = yy6Var42;
                        r2 = yy6Var42;
                    }
                }
                if (TextUtils.isEmpty(r2)) {
                    pm.h3(new za1(this, (byte) 8));
                    return yy6Var2;
                }
                if (this.b0 == 2 && !r2.startsWith("tg://login?token=")) {
                    pm.h3(new za1(this, (byte) 8));
                    return yy6Var2;
                }
                yy6 yy6Var6 = new yy6((byte) 15);
                if (rectF != null) {
                    float M = pm.M(25.0f);
                    float M2 = pm.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i4;
                    float f14 = i5;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                yy6Var6.d = r3;
                yy6Var6.c = rectF;
                yy6Var6.b = r2;
                return yy6Var6;
            } catch (Throwable unused) {
                pm.h3(new za1(this, (byte) 8));
                return yy6Var;
            }
        } catch (Throwable unused2) {
            yy6Var = yy6Var3;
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
