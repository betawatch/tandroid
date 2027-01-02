// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e1b extends FrameLayout implements fq7 {
    public volatile boolean H;
    public b1b I;
    public float J;
    public boolean K;
    public b1b[] L;
    public volatile Bitmap M;
    public int N;
    public Bitmap O;
    public boolean P;
    public final TextView Q;
    public ValueAnimator R;
    public float S;
    public float T;
    public float U;
    public float V;
    public nue W;
    public int a;
    public int a0;
    public final un b;
    public int b0;
    public final un c;
    public boolean c0;
    public final Paint d;
    public c1b d0;
    public final Paint e;
    public final ave e0;
    public final Paint f;
    public n0b f0;
    public String g0;
    public final Paint h;
    public uq3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final t08 l0;
    public boolean m0;
    public final PathMeasure n;
    public final Matrix n0;
    private Path o0;
    private Path p0;
    public final RectF q0;
    private final Path r;
    public float r0;
    private final Path s;
    public float s0;
    public final ArrayList t0;
    public final Rect u0;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public e1b(ContextThemeWrapper contextThemeWrapper, ave aveVar) {
        super(contextThemeWrapper);
        this.a = -1;
        q33 q33Var = q33.h;
        this.b = new un(0.0f, (View) null, 0L, 420L, q33Var);
        this.c = new un(0.0f, (View) null, 0L, 420L, q33Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        this.n = new PathMeasure();
        this.r = new Path();
        this.s = new Path();
        this.w = new Path();
        this.x = new Path();
        this.J = 2.0f;
        this.i0 = new Matrix();
        this.n0 = new Matrix();
        this.q0 = new RectF();
        this.t0 = new ArrayList();
        this.u0 = new Rect();
        this.e0 = aveVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{pm.M(5.0f), pm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(pm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(jq7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, f2i.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(pm.M(20.0f)));
        float M = pm.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(pm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(pm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(pm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        t08 t08Var = new t08(contextThemeWrapper);
        this.l0 = t08Var;
        t08Var.setAlpha(0.0f);
        t08Var.setTranslationX(-pm.M(18.0f));
        t08Var.b(0.33f, 10.0f);
        t08Var.setBrushWeight(this.J);
        t08Var.setValueOverride(new dk8(this, (byte) 23));
        t08Var.setTranslationX(-pm.M(18.0f));
        t08Var.setAlpha(0.0f);
        addView(t08Var, f2i.c(-1.0f, -1));
    }

    public static void d(b1b b1bVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = b1bVar.e().getWidth();
        int height = b1bVar.e().getHeight();
        float max = Math.max(width, height) / (yda.o() == 2 ? 512.0f : 384.0f);
        if ((b1bVar.c / 90) % 2 != 0) {
            width = b1bVar.e().getHeight();
            height = b1bVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (b1bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(b1bVar.c, b1bVar.e().getWidth() / 2.0f, b1bVar.d.getHeight() / 2.0f);
            if ((b1bVar.c / 90) % 2 != 0) {
                float height2 = (b1bVar.e().getHeight() - b1bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(b1bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(b1bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        a1b a1bVar = null;
        a1b a1bVar2 = null;
        int i3 = 0;
        while (true) {
            if (i3 >= height3) {
                break;
            }
            int width2 = i3 / createBitmap.getWidth();
            float f7 = f4;
            int width3 = i3 - (createBitmap.getWidth() * width2);
            int i4 = iArr[i3];
            boolean z = i4 != 0;
            if (i4 == 0) {
                int i5 = i3 - 1;
                boolean z2 = i5 >= 0;
                f = f2;
                int i6 = i3 + 1;
                boolean z3 = i6 < height3;
                if (z2 && iArr[i5] != 0) {
                    a1bVar2 = new a1b(min, width3, width2);
                }
                if (a1bVar == null && z3 && iArr[i6] != 0) {
                    a1bVar = new a1b(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    a1bVar2 = new a1b(min, width3, width2);
                }
                if (a1bVar != null) {
                    arrayList.add(a1bVar);
                }
                if (a1bVar2 != null) {
                    arrayList2.add(a1bVar2);
                }
                a1bVar = null;
                a1bVar2 = null;
            }
            if (z5 && z) {
                a1bVar = new a1b(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        a1b a1bVar3 = null;
        a1b a1bVar4 = null;
        int i7 = 0;
        while (i7 < height3) {
            int height4 = i7 / createBitmap.getHeight();
            float f10 = f3;
            int height5 = i7 - (createBitmap.getHeight() * height4);
            boolean z6 = iArr[(createBitmap.getWidth() * height5) + height4] != 0;
            if (z6) {
                bitmap = createBitmap;
            } else {
                int width4 = (createBitmap.getWidth() * (height5 - 1)) + height4;
                bitmap = createBitmap;
                int width5 = (createBitmap.getWidth() * (height5 + 1)) + height4;
                boolean z7 = width4 >= 0;
                boolean z8 = width5 < height3;
                if (z7 && iArr[width4] != 0) {
                    a1bVar4 = new a1b(min, height4, height5);
                }
                if (a1bVar3 == null && z8 && iArr[width5] != 0) {
                    a1bVar3 = new a1b(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    a1bVar4 = new a1b(min, height4, height5);
                }
                if (a1bVar3 != null) {
                    arrayList3.add(a1bVar3);
                }
                if (a1bVar4 != null) {
                    arrayList4.add(a1bVar4);
                }
                a1bVar3 = null;
                a1bVar4 = null;
            }
            if (z10 && z6) {
                a1bVar3 = new a1b(min, height4, height5);
            }
            i7++;
            f3 = f10;
            createBitmap = bitmap;
        }
        float f11 = f3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Collections.reverse(arrayList2);
        Collections.reverse(arrayList3);
        linkedHashSet2.addAll(arrayList);
        linkedHashSet2.addAll(arrayList2);
        linkedHashSet.addAll(arrayList4);
        linkedHashSet.addAll(arrayList3);
        List k = k(new ArrayList(linkedHashSet));
        List k2 = k(new ArrayList(linkedHashSet2));
        Path path4 = new Path();
        int i8 = 0;
        while (true) {
            ArrayList arrayList5 = (ArrayList) k2;
            if (i8 >= arrayList5.size()) {
                break;
            }
            a1b a1bVar5 = (a1b) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) a1bVar5).x, ((Point) a1bVar5).y);
            } else {
                path4.lineTo(((Point) a1bVar5).x, ((Point) a1bVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = b1bVar.l;
                path.reset();
                path2 = b1bVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                b1bVar.j = f8 * min2;
                b1bVar.k = f11 * min2;
                path3 = b1bVar.l;
                path3.offset((-b1bVar.j) / f9, (-b1bVar.k) / f9);
                b1bVar.f();
                return;
            }
            a1b a1bVar6 = (a1b) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) a1bVar6).x, ((Point) a1bVar6).y);
            } else {
                path5.lineTo(((Point) a1bVar6).x, ((Point) a1bVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((a1b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            a1b a1bVar = (a1b) arrayList.get(i - 1);
            a1b a1bVar2 = (a1b) arrayList.get(i);
            i++;
            a1b a1bVar3 = (a1b) arrayList.get(i);
            int i2 = ((Point) a1bVar2).x;
            int i3 = ((Point) a1bVar).x;
            int i4 = ((Point) a1bVar3).y;
            int i5 = ((Point) a1bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) a1bVar3).x - i3) * (((Point) a1bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(a1bVar2);
            }
        }
        arrayList2.add((a1b) b50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final c1b c1bVar = this.d0;
        if (c1bVar != null) {
            final int i = yhf.w0;
            final byte b = 1;
            c1bVar.o = true;
            if (c1bVar.m != null) {
                i();
                c1bVar.m.a(c1bVar.b, c1bVar.e.document);
                pm.i3(new hja((byte) 7), 250L);
                return;
            }
            final byte b2 = 0;
            if (c1bVar.k != null) {
                dme dmeVar = new dme();
                dmeVar.sticker = ut6.d0(c1bVar.k, c1bVar.c).document;
                dmeVar.new_sticker = c1bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(dmeVar, new RequestDelegate(this) { // from class: w0b
                    public final /* synthetic */ e1b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 2;
                                final e1b e1bVar = this.b;
                                final int i2 = i;
                                final c1b c1bVar2 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar3 = c1bVar2;
                                        int i3 = i2;
                                        final e1b e1bVar2 = e1bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i3).N1(jpdVar, true);
                                                    if (!ut6.e0(i3).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar2.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            c1b c1bVar4 = c1bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            e1b e1bVar3 = e1bVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject3, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject3, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject3, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar2.n(bvbVar2);
                                                    e1bVar2.i();
                                                }
                                                aw1 aw1Var = c1bVar3.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i3).N1((jpd) tLObject3, true);
                                                    ut6.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar2.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar4 = c1bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar3 = e1bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar2.n(bvbVar2);
                                                    e1bVar2.i();
                                                }
                                                aw1 aw1Var2 = c1bVar3.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i3).N1(jpdVar2, true);
                                                    if (!ut6.e0(i3).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar2.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar4 = c1bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar3 = e1bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar2.n(bvbVar2);
                                                    e1bVar2.i();
                                                }
                                                aw1 aw1Var3 = c1bVar3.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final e1b e1bVar2 = this.b;
                                final int i3 = i;
                                final c1b c1bVar3 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar32 = c1bVar3;
                                        int i32 = i3;
                                        final e1b e1bVar22 = e1bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i32).N1(jpdVar, true);
                                                    if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar22.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            c1b c1bVar4 = c1bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e1b e1bVar3 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var = c1bVar32.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i32).N1((jpd) tLObject3, true);
                                                    ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar22.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar4 = c1bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar3 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var2 = c1bVar32.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i32).N1(jpdVar2, true);
                                                    if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar22.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar4 = c1bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar3 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar4.f.document;
                                                                    String str = c1bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar4.f.document;
                                                                    String str2 = c1bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar3.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar4.f.document, c1bVar4.l, Boolean.TRUE);
                                                                    e1bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var3 = c1bVar32.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 0;
                                final e1b e1bVar3 = this.b;
                                final int i4 = i;
                                final c1b c1bVar4 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar32 = c1bVar4;
                                        int i32 = i4;
                                        final e1b e1bVar22 = e1bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i32).N1(jpdVar, true);
                                                    if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar22.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var = c1bVar32.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i32).N1((jpd) tLObject3, true);
                                                    ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar22.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var2 = c1bVar32.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i32).N1(jpdVar2, true);
                                                    if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar22.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var3 = c1bVar32.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (c1bVar.d != null) {
                zle zleVar = new zle();
                zleVar.user_id = new l6c();
                zleVar.title = c1bVar.d.toString();
                zleVar.short_name = "";
                zleVar.stickers.add(c1bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(zleVar, new RequestDelegate(this) { // from class: w0b
                    public final /* synthetic */ e1b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (b) {
                            case 0:
                                final byte b3 = 2;
                                final e1b e1bVar = this.b;
                                final int i2 = i;
                                final c1b c1bVar2 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar32 = c1bVar2;
                                        int i32 = i2;
                                        final e1b e1bVar22 = e1bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i32).N1(jpdVar, true);
                                                    if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar22.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var = c1bVar32.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i32).N1((jpd) tLObject3, true);
                                                    ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar22.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var2 = c1bVar32.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i32).N1(jpdVar2, true);
                                                    if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar22.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var3 = c1bVar32.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final e1b e1bVar2 = this.b;
                                final int i3 = i;
                                final c1b c1bVar3 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar32 = c1bVar3;
                                        int i32 = i3;
                                        final e1b e1bVar22 = e1bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i32).N1(jpdVar, true);
                                                    if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar22.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var = c1bVar32.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i32).N1((jpd) tLObject3, true);
                                                    ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar22.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var2 = c1bVar32.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i32).N1(jpdVar2, true);
                                                    if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar22.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var3 = c1bVar32.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 0;
                                final e1b e1bVar3 = this.b;
                                final int i4 = i;
                                final c1b c1bVar4 = c1bVar;
                                pm.h3(new Runnable() { // from class: x0b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        bvb bvbVar2 = bvbVar;
                                        final c1b c1bVar32 = c1bVar4;
                                        int i32 = i4;
                                        final e1b e1bVar22 = e1bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof jpd) {
                                                    jpd jpdVar = (jpd) tLObject2;
                                                    ut6.e0(i32).N1(jpdVar, true);
                                                    if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var = e1bVar22.h0;
                                                    if (uq3Var != null) {
                                                        uq3Var.setProgress(1.0f);
                                                    }
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var = c1bVar32.n;
                                                if (aw1Var != null) {
                                                    aw1Var.a(Boolean.valueOf(z));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof jpd) {
                                                    ut6.e0(i32).N1((jpd) tLObject3, true);
                                                    ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    uq3 uq3Var2 = e1bVar22.h0;
                                                    if (uq3Var2 != null) {
                                                        uq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var2 = c1bVar32.n;
                                                if (aw1Var2 != null) {
                                                    aw1Var2.a(Boolean.valueOf(z3));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof jpd) {
                                                    jpd jpdVar2 = (jpd) tLObject4;
                                                    ut6.e0(i32).N1(jpdVar2, true);
                                                    if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                        ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    uq3 uq3Var3 = e1bVar22.h0;
                                                    if (uq3Var3 != null) {
                                                        uq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    pm.i3(new Runnable() { // from class: y0b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            c1b c1bVar42 = c1bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            e1b e1bVar32 = e1bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    jq7 f = jq7.f(yhf.w0);
                                                                    dsb dsbVar = c1bVar42.f.document;
                                                                    String str = c1bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                    e1bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    jq7 f2 = jq7.f(yhf.w0);
                                                                    dsb dsbVar2 = c1bVar42.f.document;
                                                                    String str2 = c1bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                    e1bVar32.i();
                                                                    break;
                                                                default:
                                                                    jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                    e1bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    e1bVar22.n(bvbVar2);
                                                    e1bVar22.i();
                                                }
                                                aw1 aw1Var3 = c1bVar32.n;
                                                if (aw1Var3 != null) {
                                                    aw1Var3.a(Boolean.valueOf(z2));
                                                    c1bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (c1bVar.h) {
                i();
                jq7.f(i).m(jq7.y3, Boolean.FALSE);
                pm.i3(new kqa(c1bVar, (byte) 16), 350L);
                aw1 aw1Var = c1bVar.n;
                if (aw1Var != null) {
                    aw1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (c1bVar.i == 0) {
                if (c1bVar.j != null) {
                    wle wleVar = new wle();
                    wleVar.stickerset = ut6.c0(c1bVar.j);
                    wleVar.sticker = c1bVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(wleVar, new RequestDelegate(this) { // from class: w0b
                        public final /* synthetic */ e1b b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final bvb bvbVar) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 2;
                                    final e1b e1bVar = this.b;
                                    final int i2 = i;
                                    final c1b c1bVar2 = c1bVar;
                                    pm.h3(new Runnable() { // from class: x0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            bvb bvbVar2 = bvbVar;
                                            final c1b c1bVar32 = c1bVar2;
                                            int i32 = i2;
                                            final e1b e1bVar22 = e1bVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof jpd) {
                                                        jpd jpdVar = (jpd) tLObject2;
                                                        ut6.e0(i32).N1(jpdVar, true);
                                                        if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var = e1bVar22.h0;
                                                        if (uq3Var != null) {
                                                            uq3Var.setProgress(1.0f);
                                                        }
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var2 = c1bVar32.n;
                                                    if (aw1Var2 != null) {
                                                        aw1Var2.a(Boolean.valueOf(z));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof jpd) {
                                                        ut6.e0(i32).N1((jpd) tLObject3, true);
                                                        ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uq3 uq3Var2 = e1bVar22.h0;
                                                        if (uq3Var2 != null) {
                                                            uq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var22 = c1bVar32.n;
                                                    if (aw1Var22 != null) {
                                                        aw1Var22.a(Boolean.valueOf(z3));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof jpd) {
                                                        jpd jpdVar2 = (jpd) tLObject4;
                                                        ut6.e0(i32).N1(jpdVar2, true);
                                                        if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var3 = e1bVar22.h0;
                                                        if (uq3Var3 != null) {
                                                            uq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var3 = c1bVar32.n;
                                                    if (aw1Var3 != null) {
                                                        aw1Var3.a(Boolean.valueOf(z2));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final e1b e1bVar2 = this.b;
                                    final int i3 = i;
                                    final c1b c1bVar3 = c1bVar;
                                    pm.h3(new Runnable() { // from class: x0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            bvb bvbVar2 = bvbVar;
                                            final c1b c1bVar32 = c1bVar3;
                                            int i32 = i3;
                                            final e1b e1bVar22 = e1bVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof jpd) {
                                                        jpd jpdVar = (jpd) tLObject2;
                                                        ut6.e0(i32).N1(jpdVar, true);
                                                        if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var = e1bVar22.h0;
                                                        if (uq3Var != null) {
                                                            uq3Var.setProgress(1.0f);
                                                        }
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var2 = c1bVar32.n;
                                                    if (aw1Var2 != null) {
                                                        aw1Var2.a(Boolean.valueOf(z));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof jpd) {
                                                        ut6.e0(i32).N1((jpd) tLObject3, true);
                                                        ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uq3 uq3Var2 = e1bVar22.h0;
                                                        if (uq3Var2 != null) {
                                                            uq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var22 = c1bVar32.n;
                                                    if (aw1Var22 != null) {
                                                        aw1Var22.a(Boolean.valueOf(z3));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof jpd) {
                                                        jpd jpdVar2 = (jpd) tLObject4;
                                                        ut6.e0(i32).N1(jpdVar2, true);
                                                        if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var3 = e1bVar22.h0;
                                                        if (uq3Var3 != null) {
                                                            uq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var3 = c1bVar32.n;
                                                    if (aw1Var3 != null) {
                                                        aw1Var3.a(Boolean.valueOf(z2));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 0;
                                    final e1b e1bVar3 = this.b;
                                    final int i4 = i;
                                    final c1b c1bVar4 = c1bVar;
                                    pm.h3(new Runnable() { // from class: x0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            bvb bvbVar2 = bvbVar;
                                            final c1b c1bVar32 = c1bVar4;
                                            int i32 = i4;
                                            final e1b e1bVar22 = e1bVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof jpd) {
                                                        jpd jpdVar = (jpd) tLObject2;
                                                        ut6.e0(i32).N1(jpdVar, true);
                                                        if (!ut6.e0(i32).E0(jpdVar.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var = e1bVar22.h0;
                                                        if (uq3Var != null) {
                                                            uq3Var.setProgress(1.0f);
                                                        }
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var2 = c1bVar32.n;
                                                    if (aw1Var2 != null) {
                                                        aw1Var2.a(Boolean.valueOf(z));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof jpd) {
                                                        ut6.e0(i32).N1((jpd) tLObject3, true);
                                                        ut6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        uq3 uq3Var2 = e1bVar22.h0;
                                                        if (uq3Var2 != null) {
                                                            uq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var22 = c1bVar32.n;
                                                    if (aw1Var22 != null) {
                                                        aw1Var22.a(Boolean.valueOf(z3));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof jpd) {
                                                        jpd jpdVar2 = (jpd) tLObject4;
                                                        ut6.e0(i32).N1(jpdVar2, true);
                                                        if (!ut6.e0(i32).E0(jpdVar2.set.id, true)) {
                                                            ut6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        uq3 uq3Var3 = e1bVar22.h0;
                                                        if (uq3Var3 != null) {
                                                            uq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        pm.i3(new Runnable() { // from class: y0b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                c1b c1bVar42 = c1bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                e1b e1bVar32 = e1bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        jq7 f = jq7.f(yhf.w0);
                                                                        dsb dsbVar = c1bVar42.f.document;
                                                                        String str = c1bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(jq7.y3, bool, tLObject32, dsbVar, str, bool);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        jq7 f2 = jq7.f(yhf.w0);
                                                                        dsb dsbVar2 = c1bVar42.f.document;
                                                                        String str2 = c1bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(jq7.y3, bool2, tLObject32, dsbVar2, str2, bool2);
                                                                        e1bVar32.i();
                                                                        break;
                                                                    default:
                                                                        jq7.f(yhf.w0).m(jq7.y3, Boolean.FALSE, tLObject32, c1bVar42.f.document, c1bVar42.l, Boolean.TRUE);
                                                                        e1bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        e1bVar22.n(bvbVar2);
                                                        e1bVar22.i();
                                                    }
                                                    aw1 aw1Var3 = c1bVar32.n;
                                                    if (aw1Var3 != null) {
                                                        aw1Var3.a(Boolean.valueOf(z2));
                                                        c1bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            u6a.B(i).t0(c1bVar.f.document, null, c1bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            uq3 uq3Var = this.h0;
            if (uq3Var != null) {
                uq3Var.setProgress(1.0f);
            }
            pm.i3(new ff7(this, i, (byte) 25), 450L);
            aw1 aw1Var2 = c1bVar.n;
            if (aw1Var2 != null) {
                aw1Var2.a(Boolean.TRUE);
                c1bVar.n = null;
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        this.M = null;
        if (this.L != null) {
            int i = 0;
            while (true) {
                b1b[] b1bVarArr = this.L;
                if (i >= b1bVarArr.length) {
                    break;
                }
                b1b b1bVar = b1bVarArr[i];
                if (b1bVar != null) {
                    b1bVar.h();
                }
                i++;
            }
            this.L = null;
        }
        this.H = false;
        this.y = false;
        this.P = false;
        this.Q.setAlpha(0.0f);
        this.Q.setScaleX(0.3f);
        this.Q.setScaleY(0.3f);
        c1b c1bVar = this.d0;
        if (c1bVar != null) {
            if (!c1bVar.o) {
                c1bVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c1b c1bVar;
        if (i == jq7.W1) {
            String str = (String) objArr[0];
            qzb qzbVar = (qzb) objArr[1];
            c1b c1bVar2 = this.d0;
            if (c1bVar2 == null || !str.equalsIgnoreCase(c1bVar2.b)) {
                return;
            }
            c1b c1bVar3 = this.d0;
            c1bVar3.g = qzbVar;
            rge rgeVar = new rge();
            rgeVar.peer = new a3c();
            w1c w1cVar = new w1c();
            rgeVar.media = w1cVar;
            w1cVar.file = c1bVar3.g;
            if (c1bVar3.s != null) {
                w1cVar.mime_type = "video/webm";
            } else {
                w1cVar.mime_type = "image/webp";
            }
            msb msbVar = new msb();
            msbVar.alt = c1bVar3.c;
            msbVar.stickerset = new j5c();
            rgeVar.media.attributes.add(msbVar);
            ConnectionsManager.getInstance(yhf.w0).sendRequest(rgeVar, new fja(this, c1bVar3, (byte) 9), 2);
            return;
        }
        if (i == jq7.Y1) {
            String str2 = (String) objArr[0];
            c1b c1bVar4 = this.d0;
            if (c1bVar4 == null || !str2.equalsIgnoreCase(c1bVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                c1b c1bVar5 = this.d0;
                c1bVar5.u = Utilities.i(longValue / longValue2, 1.0f, c1bVar5.u);
                uq3 uq3Var = this.h0;
                if (uq3Var != null) {
                    uq3Var.setProgress(this.d0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.X1) {
            String str3 = (String) objArr[0];
            c1b c1bVar6 = this.d0;
            if (c1bVar6 == null || !str3.equalsIgnoreCase(c1bVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == jq7.c2) {
            c1b c1bVar7 = this.d0;
            if (c1bVar7 == null || objArr[0] != c1bVar7.r) {
                return;
            }
            sc4.I(yhf.w0).k0(false, 67108864, this.d0.b, true);
            return;
        }
        if (i != jq7.d2) {
            if (i == jq7.e2 && (c1bVar = this.d0) != null && objArr[0] == c1bVar.r) {
                i();
                return;
            }
            return;
        }
        c1b c1bVar8 = this.d0;
        if (c1bVar8 == null || objArr[0] != c1bVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.d0.r.r0.Y = true;
        sc4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
        c1b c1bVar9 = this.d0;
        c1bVar9.t = Math.max(c1bVar9.t, floatValue);
        uq3 uq3Var2 = this.h0;
        if (uq3Var2 != null) {
            uq3Var2.setProgress(this.d0.b());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.w, this.e);
        canvas.drawPath(this.x, this.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r6.getAction() == 1) goto L15;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        this.r0 = motionEvent.getX();
        float y = motionEvent.getY();
        this.s0 = y;
        if (this.L != null && this.R != null) {
            b1b j = j(this.r0, y);
            int i = 0;
            while (true) {
                b1b[] b1bVarArr = this.L;
                if (i >= b1bVarArr.length) {
                    break;
                }
                if (b1bVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.L[i].b) {
                    pm.c4(this);
                }
                this.L[i].b = z;
                i++;
            }
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final Bitmap e(int i, int i2, Bitmap bitmap, boolean z) {
        Bitmap sourceBitmap = getSourceBitmap();
        if (bitmap == null || bitmap.isRecycled() || sourceBitmap == null) {
            return null;
        }
        Paint paint = new Paint(3);
        int width = sourceBitmap.getWidth();
        int height = sourceBitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(createBitmap);
        if (z) {
            canvas.scale(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
            canvas.drawBitmap(bitmap, i, i2, paint);
        } else {
            canvas.drawBitmap(bitmap, i, i2, paint);
        }
        Utilities.stackBlurBitmap(createBitmap, 5);
        Bitmap createBitmap2 = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), config);
        Canvas canvas2 = new Canvas(createBitmap2);
        canvas2.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
        createBitmap.recycle();
        return createBitmap2;
    }

    public final Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        b1b b1bVar = this.I;
        if (b1bVar != null) {
            this.O = bitmap;
            if (b1bVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                b1b b1bVar2 = this.I;
                if (b1bVar2.c == 0) {
                    canvas.drawBitmap(b1bVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                b1b b1bVar3 = this.I;
                matrix.postRotate(b1bVar3.c, b1bVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
                if ((this.I.c / 90) % 2 != 0) {
                    float height = (r4.e().getHeight() - this.I.e().getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                }
                matrix.postScale(bitmap.getWidth() / this.I.d().getHeight(), bitmap.getHeight() / this.I.d().getWidth());
                canvas.drawBitmap(this.I.d(), matrix, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.f(false, 0.0f);
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.R = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.Q;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(q33.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        b1b b1bVar;
        if (!this.P || (b1bVar = this.I) == null) {
            return null;
        }
        return b1bVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public nue getThanosEffect() {
        if (!nue.c()) {
            return null;
        }
        if (this.W == null) {
            nue nueVar = new nue(getContext(), new u0b(this, (byte) 0));
            this.W = nueVar;
            addView(nueVar, f2i.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        un unVar = this.c;
        unVar.a = viewGroup;
        boolean z3 = this.m0;
        if (z3 || unVar.c > 0.0f) {
            float e = viewGroup == null ? 1.0f : unVar.e(z3 && !z2);
            b1b[] b1bVarArr = this.L;
            if (b1bVarArr != null) {
                for (b1b b1bVar : b1bVarArr) {
                    if (b1bVar != null && b1bVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            b1bVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        uq3 uq3Var = this.h0;
        if (uq3Var != null) {
            uq3Var.a();
            this.h0 = null;
        }
    }

    public final b1b j(float f, float f2) {
        int width;
        int height;
        if (this.M == null) {
            return null;
        }
        int i = 0;
        while (true) {
            b1b[] b1bVarArr = this.L;
            if (i >= b1bVarArr.length) {
                return null;
            }
            b1b b1bVar = b1bVarArr[i];
            if (b1bVar != null) {
                int i2 = (b1bVar.c / 90) % 2;
                Bitmap bitmap = this.M;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.M.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.M.getHeight();
                }
                RectF rectF = pm.P;
                RectF rectF2 = this.L[i].i;
                float f3 = width;
                float f4 = rectF2.left / f3;
                float f5 = this.j0;
                float f6 = height;
                float f7 = rectF2.top / f6;
                float f8 = this.k0;
                rectF.set(f4 * f5, f7 * f8, (rectF2.right / f3) * f5, (rectF2.bottom / f6) * f8);
                this.i0.mapRect(rectF);
                if (rectF.contains(f, f2)) {
                    return b1bVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        b1b[] b1bVarArr = this.L;
        if (b1bVarArr != null) {
            for (b1b b1bVar : b1bVarArr) {
                if (b1bVar != null && (bitmap = b1bVar.e) != null) {
                    bitmap.recycle();
                    b1bVar.e = null;
                    Bitmap bitmap2 = b1bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        b1bVar.g = null;
                    }
                    d(b1bVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, rc8 rc8Var) {
        oj7 oj7Var;
        int i4 = i2 <= 0 ? pm.q.x : i2;
        int i5 = i3 <= 0 ? pm.q.y : i3;
        this.a0 = i4;
        this.b0 = i5;
        if (this.H || this.y || bitmap == null) {
            return;
        }
        byte b = 24;
        if (Build.VERSION.SDK_INT >= 24) {
            this.M = bitmap;
            this.N = i;
            this.g0 = null;
            j71 j71Var = new j71(this, i, rc8Var, (byte) 6);
            this.y = true;
            f20 f20Var = new f20();
            f20Var.b = true;
            f20Var.c = true;
            r0h a = tbi.a(new ybb(f20Var));
            if (s24.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.M;
                d1b d1bVar = new d1b();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                d1bVar.e = min;
                d1bVar.d = min;
                d1bVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(d1bVar.a).drawRect(0.0f, 0.0f, d1bVar.d, d1bVar.e, eve.zm);
                d1bVar.b = (bitmap2.getWidth() - d1bVar.d) / 2;
                d1bVar.c = (bitmap2.getHeight() - d1bVar.e) / 2;
                arrayList.add(d1bVar);
                j71Var.a(arrayList);
                return;
            }
            tr5 a2 = tr5.a(i, bitmap);
            a.d(a2).addOnSuccessListener(new mr9(j71Var, b)).addOnFailureListener(new zh(this, bitmap, i, rc8Var, j71Var));
            if (this.g0 == null) {
                yn5 yn5Var = yn5.b;
                c7i.i(yn5Var, "options cannot be null");
                synchronized (oj7.class) {
                    oj7Var = (oj7) ih7.c().a(oj7.class);
                }
                oy8 oy8Var = (oy8) oj7Var.a.get(yn5.class);
                c7i.h(oy8Var);
                q0h q0hVar = (q0h) oy8Var.get();
                q0hVar.getClass();
                bhi bhiVar = q0hVar.c;
                sq sqVar = new sq();
                sqVar.c = u5i.b;
                zlg.a(1, new zd1(bhiVar, new xy(sqVar, 1), f6i.c, bhiVar.b(), (byte) 4));
                new xn5((ok6) q0hVar.a.d(yn5Var), (Executor) q0hVar.b.a.get(), new a94("vision.ica", 1L)).d(a2).addOnSuccessListener(new mr9(this, (byte) 25)).addOnFailureListener(new d7a((byte) 22));
            }
            ArrayList arrayList2 = ut6.e0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                lw3.g(((tfb) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(bvb bvbVar) {
        if (bvbVar == null || "PACK_TITLE_INVALID".equals(bvbVar.text)) {
            return;
        }
        new d41((FrameLayout) getParent(), this.e0).t(bvbVar.text, null).j();
    }

    public final void o() {
        Path path = this.o0;
        if (path == null) {
            this.o0 = new Path();
        } else {
            path.rewind();
        }
        if (this.p0 == null) {
            this.p0 = new Path();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.a).b(this, jq7.W1);
        jq7.f(this.a).b(this, jq7.Y1);
        jq7.f(this.a).b(this, jq7.X1);
        jq7.f(this.a).b(this, jq7.e2);
        jq7.f(this.a).b(this, jq7.c2);
        jq7.f(this.a).b(this, jq7.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            jq7.f(i).n(this, jq7.W1);
            jq7.f(this.a).n(this, jq7.Y1);
            jq7.f(this.a).n(this, jq7.X1);
            jq7.f(this.a).n(this, jq7.e2);
            jq7.f(this.a).n(this, jq7.c2);
            jq7.f(this.a).n(this, jq7.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = pm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = pm.P;
        float f3 = measuredWidth + M;
        rectF.set(M, M, f3, f3);
        rectF.offset(0.0f, (measuredHeight - rectF.height()) / 2.0f);
        this.s.rewind();
        Path path = this.s;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        this.r.rewind();
        this.r.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), direction);
        this.w.reset();
        this.w.op(this.r, this.s, Path.Op.DIFFERENCE);
        this.x.rewind();
        rectF.inset(pm.M(-1.0f), pm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + pm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final bmf bmfVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final uzc uzcVar, final dsb dsbVar, final dsb dsbVar2, final String str3, final aw1 aw1Var, final d dVar) {
        pm.i3(new Runnable() { // from class: z0b
            @Override // java.lang.Runnable
            public final void run() {
                c1b c1bVar;
                e1b e1bVar = e1b.this;
                aw1 aw1Var2 = aw1Var;
                byte b = 1;
                boolean z2 = aw1Var2 == null || (c1bVar = e1bVar.d0) == null || !c1bVar.o;
                if (z2) {
                    c1b c1bVar2 = e1bVar.d0;
                    if (c1bVar2 != null) {
                        c1bVar2.a();
                    }
                    c1b c1bVar3 = new c1b();
                    c1bVar3.p = new ArrayList();
                    c1bVar3.q = new ArrayList();
                    c1bVar3.t = 0.0f;
                    c1bVar3.u = 0.0f;
                    e1bVar.d0 = c1bVar3;
                }
                c1b c1bVar4 = e1bVar.d0;
                c1bVar4.c = str2;
                String str4 = str;
                c1bVar4.b = str4;
                c1bVar4.a = str4;
                c1bVar4.d = charSequence;
                c1bVar4.h = z;
                c1bVar4.i = j;
                c1bVar4.j = uzcVar;
                c1bVar4.k = dsbVar;
                bmf bmfVar2 = bmfVar;
                c1bVar4.s = bmfVar2;
                c1bVar4.l = str3;
                c1bVar4.n = aw1Var2;
                c1bVar4.m = dVar;
                ArrayList arrayList = c1bVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    c1bVar4.p.add(new File(c1bVar4.b));
                }
                if (!TextUtils.isEmpty(c1bVar4.a) && !TextUtils.equals(c1bVar4.a, c1bVar4.b)) {
                    arrayList.add(new File(c1bVar4.a));
                }
                if (!TextUtils.isEmpty(c1bVar4.l)) {
                    arrayList.add(new File(c1bVar4.l));
                }
                if (z2) {
                    dsb dsbVar3 = dsbVar2;
                    if (dsbVar3 != null) {
                        c1b c1bVar5 = e1bVar.d0;
                        c1bVar5.e = ut6.d0(dsbVar3, c1bVar5.c);
                        e1bVar.d0.f = new kec();
                        kec kecVar = e1bVar.d0.f;
                        kecVar.flags |= 1;
                        kecVar.document = dsbVar3;
                        e1bVar.b();
                    } else if (bmfVar2 != null) {
                        lgc lgcVar = new lgc();
                        lgcVar.id = 1;
                        c1b c1bVar6 = e1bVar.d0;
                        String absolutePath = s5b.w(yhf.w0, "webm").getAbsolutePath();
                        lgcVar.attachPath = absolutePath;
                        c1bVar6.b = absolutePath;
                        e1bVar.d0.r = new n57(yhf.w0, lgcVar, null, false, false);
                        e1bVar.d0.r.r0 = bmfVar2;
                        MediaController.x().e0(e1bVar.d0.r, false, false, false);
                    } else {
                        sc4.I(e1bVar.a).k0(false, 67108864, str4, true);
                    }
                } else {
                    e1bVar.b();
                }
                if (aw1Var2 == null) {
                    uq3 uq3Var = e1bVar.h0;
                    if (uq3Var == null) {
                        uq3Var = new uq3(e1bVar.getContext(), md6.M0(2131746452, null));
                        e1bVar.h0 = uq3Var;
                    }
                    uq3Var.setOnCancelListener(new u0b(e1bVar, b));
                    if (e1bVar.h0.getParent() == null) {
                        e1bVar.addView(e1bVar.h0, f2i.e(-1, -1, 17));
                    }
                    uq3 uq3Var2 = e1bVar.h0;
                    uq3Var2.I = true;
                    uq3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = jq7.d2;
            int i4 = jq7.c2;
            int i5 = jq7.e2;
            int i6 = jq7.X1;
            int i7 = jq7.Y1;
            int i8 = jq7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                jq7.f(this.a).n(this, i8);
                jq7.f(this.a).n(this, i7);
                jq7.f(this.a).n(this, i6);
                jq7.f(this.a).n(this, i5);
                jq7.f(this.a).n(this, i4);
                jq7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            jq7.f(this.a).b(this, i8);
            jq7.f(this.a).b(this, i7);
            jq7.f(this.a).b(this, i6);
            jq7.f(this.a).b(this, i5);
            jq7.f(this.a).b(this, i4);
            jq7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            this.l0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : pm.M(-18.0f)).setInterpolator(q33.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.t0;
                arrayList.clear();
                if (this.m0) {
                    Rect rect = this.u0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.J = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(n0b n0bVar) {
        this.f0 = n0bVar;
    }
}
