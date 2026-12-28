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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mbb extends FrameLayout implements uv7 {
    public volatile boolean H;
    public jbb I;
    public float J;
    public boolean K;
    public jbb[] L;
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
    public jie W;
    public int a;
    public int a0;
    public final sn b;
    public int b0;
    public final sn c;
    public boolean c0;
    public final Paint d;
    public kbb d0;
    public final Paint e;
    public final wie e0;
    public final Paint f;
    public vab f0;
    public String g0;
    public final Paint h;
    public tt3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final b68 l0;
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

    public mbb(ContextThemeWrapper contextThemeWrapper, wie wieVar) {
        super(contextThemeWrapper);
        this.a = -1;
        h63 h63Var = h63.h;
        this.b = new sn(0.0f, (View) null, 0L, 420L, h63Var);
        this.c = new sn(0.0f, (View) null, 0L, 420L, h63Var);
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
        this.e0 = wieVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(nm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{nm.M(5.0f), nm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(nm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(yv7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, nqh.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(nm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(nm.M(20.0f)));
        float M = nm.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(nm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(nm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(nm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        b68 b68Var = new b68(contextThemeWrapper);
        this.l0 = b68Var;
        b68Var.setAlpha(0.0f);
        b68Var.setTranslationX(-nm.M(18.0f));
        b68Var.b(0.33f, 10.0f);
        b68Var.setBrushWeight(this.J);
        b68Var.setValueOverride(new ph8(this, (byte) 22));
        b68Var.setTranslationX(-nm.M(18.0f));
        b68Var.setAlpha(0.0f);
        addView(b68Var, nqh.c(-1.0f, -1));
    }

    public static void d(jbb jbbVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = jbbVar.e().getWidth();
        int height = jbbVar.e().getHeight();
        float max = Math.max(width, height) / (fna.o() == 2 ? 512.0f : 384.0f);
        if ((jbbVar.c / 90) % 2 != 0) {
            width = jbbVar.e().getHeight();
            height = jbbVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (jbbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(jbbVar.c, jbbVar.e().getWidth() / 2.0f, jbbVar.d.getHeight() / 2.0f);
            if ((jbbVar.c / 90) % 2 != 0) {
                float height2 = (jbbVar.e().getHeight() - jbbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(jbbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(jbbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        ibb ibbVar = null;
        ibb ibbVar2 = null;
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
                    ibbVar2 = new ibb(min, width3, width2);
                }
                if (ibbVar == null && z3 && iArr[i6] != 0) {
                    ibbVar = new ibb(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    ibbVar2 = new ibb(min, width3, width2);
                }
                if (ibbVar != null) {
                    arrayList.add(ibbVar);
                }
                if (ibbVar2 != null) {
                    arrayList2.add(ibbVar2);
                }
                ibbVar = null;
                ibbVar2 = null;
            }
            if (z5 && z) {
                ibbVar = new ibb(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ibb ibbVar3 = null;
        ibb ibbVar4 = null;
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
                    ibbVar4 = new ibb(min, height4, height5);
                }
                if (ibbVar3 == null && z8 && iArr[width5] != 0) {
                    ibbVar3 = new ibb(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    ibbVar4 = new ibb(min, height4, height5);
                }
                if (ibbVar3 != null) {
                    arrayList3.add(ibbVar3);
                }
                if (ibbVar4 != null) {
                    arrayList4.add(ibbVar4);
                }
                ibbVar3 = null;
                ibbVar4 = null;
            }
            if (z10 && z6) {
                ibbVar3 = new ibb(min, height4, height5);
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
            ibb ibbVar5 = (ibb) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) ibbVar5).x, ((Point) ibbVar5).y);
            } else {
                path4.lineTo(((Point) ibbVar5).x, ((Point) ibbVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = jbbVar.l;
                path.reset();
                path2 = jbbVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                jbbVar.j = f8 * min2;
                jbbVar.k = f11 * min2;
                path3 = jbbVar.l;
                path3.offset((-jbbVar.j) / f9, (-jbbVar.k) / f9);
                jbbVar.f();
                return;
            }
            ibb ibbVar6 = (ibb) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) ibbVar6).x, ((Point) ibbVar6).y);
            } else {
                path5.lineTo(((Point) ibbVar6).x, ((Point) ibbVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((ibb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            ibb ibbVar = (ibb) arrayList.get(i - 1);
            ibb ibbVar2 = (ibb) arrayList.get(i);
            i++;
            ibb ibbVar3 = (ibb) arrayList.get(i);
            int i2 = ((Point) ibbVar2).x;
            int i3 = ((Point) ibbVar).x;
            int i4 = ((Point) ibbVar3).y;
            int i5 = ((Point) ibbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) ibbVar3).x - i3) * (((Point) ibbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(ibbVar2);
            }
        }
        arrayList2.add((ibb) h50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final kbb kbbVar = this.d0;
        if (kbbVar != null) {
            final int i = b6f.w0;
            final byte b = 1;
            kbbVar.o = true;
            if (kbbVar.m != null) {
                i();
                kbbVar.m.a(kbbVar.b, kbbVar.e.document);
                nm.i3(new u0b((byte) 3), 250L);
                return;
            }
            final byte b2 = 0;
            if (kbbVar.k != null) {
                x9e x9eVar = new x9e();
                x9eVar.sticker = sy6.d0(kbbVar.k, kbbVar.c).document;
                x9eVar.new_sticker = kbbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(x9eVar, new RequestDelegate(this) { // from class: ebb
                    public final /* synthetic */ mbb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final mbb mbbVar = this.b;
                                final int i2 = i;
                                final kbb kbbVar2 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar3 = kbbVar2;
                                        int i3 = i2;
                                        final mbb mbbVar2 = mbbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar2.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            kbb kbbVar4 = kbbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            mbb mbbVar3 = mbbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject3, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject3, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject3, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar2.n(tL_error2);
                                                    mbbVar2.i();
                                                }
                                                av1 av1Var = kbbVar3.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar2.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar4 = kbbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar3 = mbbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar2.n(tL_error2);
                                                    mbbVar2.i();
                                                }
                                                av1 av1Var2 = kbbVar3.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar2.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar4 = kbbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar3 = mbbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar2.n(tL_error2);
                                                    mbbVar2.i();
                                                }
                                                av1 av1Var3 = kbbVar3.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final mbb mbbVar2 = this.b;
                                final int i3 = i;
                                final kbb kbbVar3 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar32 = kbbVar3;
                                        int i32 = i3;
                                        final mbb mbbVar22 = mbbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar22.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            kbb kbbVar4 = kbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            mbb mbbVar3 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var = kbbVar32.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar22.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar4 = kbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar3 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var2 = kbbVar32.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar22.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar4 = kbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar3 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar4.f.document;
                                                                    String str = kbbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar4.f.document, kbbVar4.l, Boolean.TRUE);
                                                                    mbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar4.f.document;
                                                                    String str2 = kbbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var3 = kbbVar32.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final mbb mbbVar3 = this.b;
                                final int i4 = i;
                                final kbb kbbVar4 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar32 = kbbVar4;
                                        int i32 = i4;
                                        final mbb mbbVar22 = mbbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar22.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var = kbbVar32.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar22.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var2 = kbbVar32.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar22.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var3 = kbbVar32.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar32.n = null;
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
            if (kbbVar.d != null) {
                t9e t9eVar = new t9e();
                t9eVar.user_id = new g9c();
                t9eVar.title = kbbVar.d.toString();
                t9eVar.short_name = "";
                t9eVar.stickers.add(kbbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(t9eVar, new RequestDelegate(this) { // from class: ebb
                    public final /* synthetic */ mbb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final mbb mbbVar = this.b;
                                final int i2 = i;
                                final kbb kbbVar2 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar32 = kbbVar2;
                                        int i32 = i2;
                                        final mbb mbbVar22 = mbbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar22.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var = kbbVar32.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar22.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var2 = kbbVar32.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar22.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var3 = kbbVar32.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final mbb mbbVar2 = this.b;
                                final int i3 = i;
                                final kbb kbbVar3 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar32 = kbbVar3;
                                        int i32 = i3;
                                        final mbb mbbVar22 = mbbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar22.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var = kbbVar32.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar22.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var2 = kbbVar32.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar22.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var3 = kbbVar32.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final mbb mbbVar3 = this.b;
                                final int i4 = i;
                                final kbb kbbVar4 = kbbVar;
                                nm.h3(new Runnable() { // from class: fbb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final kbb kbbVar32 = kbbVar4;
                                        int i32 = i4;
                                        final mbb mbbVar22 = mbbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var = mbbVar22.h0;
                                                    if (tt3Var != null) {
                                                        tt3Var.setProgress(1.0f);
                                                    }
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var = kbbVar32.n;
                                                if (av1Var != null) {
                                                    av1Var.a(Boolean.valueOf(z));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    tt3 tt3Var2 = mbbVar22.h0;
                                                    if (tt3Var2 != null) {
                                                        tt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var2 = kbbVar32.n;
                                                if (av1Var2 != null) {
                                                    av1Var2.a(Boolean.valueOf(z3));
                                                    kbbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    tt3 tt3Var3 = mbbVar22.h0;
                                                    if (tt3Var3 != null) {
                                                        tt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    nm.i3(new Runnable() { // from class: gbb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            kbb kbbVar42 = kbbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            mbb mbbVar32 = mbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yv7 f = yv7.f(b6f.w0);
                                                                    TLRPC.Document document = kbbVar42.f.document;
                                                                    String str = kbbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                    mbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                    mbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yv7 f2 = yv7.f(b6f.w0);
                                                                    TLRPC.Document document2 = kbbVar42.f.document;
                                                                    String str2 = kbbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    mbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    mbbVar22.n(tL_error2);
                                                    mbbVar22.i();
                                                }
                                                av1 av1Var3 = kbbVar32.n;
                                                if (av1Var3 != null) {
                                                    av1Var3.a(Boolean.valueOf(z2));
                                                    kbbVar32.n = null;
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
            if (kbbVar.h) {
                i();
                yv7.f(i).m(yv7.y3, Boolean.FALSE);
                nm.i3(new zya(kbbVar, (byte) 18), 350L);
                av1 av1Var = kbbVar.n;
                if (av1Var != null) {
                    av1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (kbbVar.i == 0) {
                if (kbbVar.j != null) {
                    q9e q9eVar = new q9e();
                    q9eVar.stickerset = sy6.c0(kbbVar.j);
                    q9eVar.sticker = kbbVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(q9eVar, new RequestDelegate(this) { // from class: ebb
                        public final /* synthetic */ mbb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final mbb mbbVar = this.b;
                                    final int i2 = i;
                                    final kbb kbbVar2 = kbbVar;
                                    nm.h3(new Runnable() { // from class: fbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final kbb kbbVar32 = kbbVar2;
                                            int i32 = i2;
                                            final mbb mbbVar22 = mbbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var = mbbVar22.h0;
                                                        if (tt3Var != null) {
                                                            tt3Var.setProgress(1.0f);
                                                        }
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var2 = kbbVar32.n;
                                                    if (av1Var2 != null) {
                                                        av1Var2.a(Boolean.valueOf(z));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        tt3 tt3Var2 = mbbVar22.h0;
                                                        if (tt3Var2 != null) {
                                                            tt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var22 = kbbVar32.n;
                                                    if (av1Var22 != null) {
                                                        av1Var22.a(Boolean.valueOf(z3));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var3 = mbbVar22.h0;
                                                        if (tt3Var3 != null) {
                                                            tt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var3 = kbbVar32.n;
                                                    if (av1Var3 != null) {
                                                        av1Var3.a(Boolean.valueOf(z2));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final mbb mbbVar2 = this.b;
                                    final int i3 = i;
                                    final kbb kbbVar3 = kbbVar;
                                    nm.h3(new Runnable() { // from class: fbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final kbb kbbVar32 = kbbVar3;
                                            int i32 = i3;
                                            final mbb mbbVar22 = mbbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var = mbbVar22.h0;
                                                        if (tt3Var != null) {
                                                            tt3Var.setProgress(1.0f);
                                                        }
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var2 = kbbVar32.n;
                                                    if (av1Var2 != null) {
                                                        av1Var2.a(Boolean.valueOf(z));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        tt3 tt3Var2 = mbbVar22.h0;
                                                        if (tt3Var2 != null) {
                                                            tt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var22 = kbbVar32.n;
                                                    if (av1Var22 != null) {
                                                        av1Var22.a(Boolean.valueOf(z3));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var3 = mbbVar22.h0;
                                                        if (tt3Var3 != null) {
                                                            tt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var3 = kbbVar32.n;
                                                    if (av1Var3 != null) {
                                                        av1Var3.a(Boolean.valueOf(z2));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final mbb mbbVar3 = this.b;
                                    final int i4 = i;
                                    final kbb kbbVar4 = kbbVar;
                                    nm.h3(new Runnable() { // from class: fbb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final kbb kbbVar32 = kbbVar4;
                                            int i32 = i4;
                                            final mbb mbbVar22 = mbbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var = mbbVar22.h0;
                                                        if (tt3Var != null) {
                                                            tt3Var.setProgress(1.0f);
                                                        }
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var2 = kbbVar32.n;
                                                    if (av1Var2 != null) {
                                                        av1Var2.a(Boolean.valueOf(z));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        sy6.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        sy6.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        tt3 tt3Var2 = mbbVar22.h0;
                                                        if (tt3Var2 != null) {
                                                            tt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var22 = kbbVar32.n;
                                                    if (av1Var22 != null) {
                                                        av1Var22.a(Boolean.valueOf(z3));
                                                        kbbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        sy6.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!sy6.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            sy6.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        tt3 tt3Var3 = mbbVar22.h0;
                                                        if (tt3Var3 != null) {
                                                            tt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        nm.i3(new Runnable() { // from class: gbb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                kbb kbbVar42 = kbbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                mbb mbbVar32 = mbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yv7 f = yv7.f(b6f.w0);
                                                                        TLRPC.Document document = kbbVar42.f.document;
                                                                        String str = kbbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yv7.y3, bool, tLObject32, document, str, bool);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yv7.f(b6f.w0).m(yv7.y3, Boolean.FALSE, tLObject32, kbbVar42.f.document, kbbVar42.l, Boolean.TRUE);
                                                                        mbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yv7 f2 = yv7.f(b6f.w0);
                                                                        TLRPC.Document document2 = kbbVar42.f.document;
                                                                        String str2 = kbbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yv7.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        mbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        mbbVar22.n(tL_error2);
                                                        mbbVar22.i();
                                                    }
                                                    av1 av1Var3 = kbbVar32.n;
                                                    if (av1Var3 != null) {
                                                        av1Var3.a(Boolean.valueOf(z2));
                                                        kbbVar32.n = null;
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
            vfa.B(i).t0(kbbVar.f.document, null, kbbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            tt3 tt3Var = this.h0;
            if (tt3Var != null) {
                tt3Var.setProgress(1.0f);
            }
            nm.i3(new sk7(this, i, (byte) 25), 450L);
            av1 av1Var2 = kbbVar.n;
            if (av1Var2 != null) {
                av1Var2.a(Boolean.TRUE);
                kbbVar.n = null;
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
                jbb[] jbbVarArr = this.L;
                if (i >= jbbVarArr.length) {
                    break;
                }
                jbb jbbVar = jbbVarArr[i];
                if (jbbVar != null) {
                    jbbVar.h();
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
        kbb kbbVar = this.d0;
        if (kbbVar != null) {
            if (!kbbVar.o) {
                kbbVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kbb kbbVar;
        if (i == yv7.W1) {
            String str = (String) objArr[0];
            p3c p3cVar = (p3c) objArr[1];
            kbb kbbVar2 = this.d0;
            if (kbbVar2 == null || !str.equalsIgnoreCase(kbbVar2.b)) {
                return;
            }
            kbb kbbVar3 = this.d0;
            kbbVar3.g = p3cVar;
            l4e l4eVar = new l4e();
            l4eVar.peer = new y5c();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            l4eVar.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = kbbVar3.g;
            if (kbbVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = kbbVar3.c;
            tL_documentAttributeSticker.stickerset = new e8c();
            l4eVar.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(b6f.w0).sendRequest(l4eVar, new ata(this, kbbVar3, (byte) 8), 2);
            return;
        }
        if (i == yv7.Y1) {
            String str2 = (String) objArr[0];
            kbb kbbVar4 = this.d0;
            if (kbbVar4 == null || !str2.equalsIgnoreCase(kbbVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                kbb kbbVar5 = this.d0;
                kbbVar5.u = Utilities.i(longValue / longValue2, 1.0f, kbbVar5.u);
                tt3 tt3Var = this.h0;
                if (tt3Var != null) {
                    tt3Var.setProgress(this.d0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == yv7.X1) {
            String str3 = (String) objArr[0];
            kbb kbbVar6 = this.d0;
            if (kbbVar6 == null || !str3.equalsIgnoreCase(kbbVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == yv7.c2) {
            kbb kbbVar7 = this.d0;
            if (kbbVar7 == null || objArr[0] != kbbVar7.r) {
                return;
            }
            og4.I(b6f.w0).k0(false, 67108864, this.d0.b, true);
            return;
        }
        if (i != yv7.d2) {
            if (i == yv7.e2 && (kbbVar = this.d0) != null && objArr[0] == kbbVar.r) {
                i();
                return;
            }
            return;
        }
        kbb kbbVar8 = this.d0;
        if (kbbVar8 == null || objArr[0] != kbbVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.d0.r.r0.Y = true;
        og4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
        kbb kbbVar9 = this.d0;
        kbbVar9.t = Math.max(kbbVar9.t, floatValue);
        tt3 tt3Var2 = this.h0;
        if (tt3Var2 != null) {
            tt3Var2.setProgress(this.d0.b());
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
            jbb j = j(this.r0, y);
            int i = 0;
            while (true) {
                jbb[] jbbVarArr = this.L;
                if (i >= jbbVarArr.length) {
                    break;
                }
                if (jbbVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.L[i].b) {
                    nm.c4(this);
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
        jbb jbbVar = this.I;
        if (jbbVar != null) {
            this.O = bitmap;
            if (jbbVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                jbb jbbVar2 = this.I;
                if (jbbVar2.c == 0) {
                    canvas.drawBitmap(jbbVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                jbb jbbVar3 = this.I;
                matrix.postRotate(jbbVar3.c, jbbVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(h63.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        jbb jbbVar;
        if (!this.P || (jbbVar = this.I) == null) {
            return null;
        }
        return jbbVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public jie getThanosEffect() {
        if (!jie.c()) {
            return null;
        }
        if (this.W == null) {
            jie jieVar = new jie(getContext(), new cbb(this, (byte) 0));
            this.W = jieVar;
            addView(jieVar, nqh.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        sn snVar = this.c;
        snVar.a = viewGroup;
        boolean z3 = this.m0;
        if (z3 || snVar.c > 0.0f) {
            float e = viewGroup == null ? 1.0f : snVar.e(z3 && !z2);
            jbb[] jbbVarArr = this.L;
            if (jbbVarArr != null) {
                for (jbb jbbVar : jbbVarArr) {
                    if (jbbVar != null && jbbVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            jbbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        tt3 tt3Var = this.h0;
        if (tt3Var != null) {
            tt3Var.a();
            this.h0 = null;
        }
    }

    public final jbb j(float f, float f2) {
        int width;
        int height;
        if (this.M == null) {
            return null;
        }
        int i = 0;
        while (true) {
            jbb[] jbbVarArr = this.L;
            if (i >= jbbVarArr.length) {
                return null;
            }
            jbb jbbVar = jbbVarArr[i];
            if (jbbVar != null) {
                int i2 = (jbbVar.c / 90) % 2;
                Bitmap bitmap = this.M;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.M.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.M.getHeight();
                }
                RectF rectF = nm.P;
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
                    return jbbVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        jbb[] jbbVarArr = this.L;
        if (jbbVarArr != null) {
            for (jbb jbbVar : jbbVarArr) {
                if (jbbVar != null && (bitmap = jbbVar.e) != null) {
                    bitmap.recycle();
                    jbbVar.e = null;
                    Bitmap bitmap2 = jbbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        jbbVar.g = null;
                    }
                    d(jbbVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ni8 ni8Var) {
        ep7 ep7Var;
        int i4 = i2 <= 0 ? nm.q.x : i2;
        int i5 = i3 <= 0 ? nm.q.y : i3;
        this.a0 = i4;
        this.b0 = i5;
        if (this.H || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.M = bitmap;
        this.N = i;
        this.g0 = null;
        a81 a81Var = new a81((Object) this, i, (Object) ni8Var, (byte) 6);
        this.y = true;
        l20 l20Var = new l20();
        l20Var.b = true;
        l20Var.c = true;
        ppg a = azh.a(new jmb(l20Var));
        if (h64.m(getContext()).i()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.M;
            lbb lbbVar = new lbb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            lbbVar.e = min;
            lbbVar.d = min;
            lbbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(lbbVar.a).drawRect(0.0f, 0.0f, lbbVar.d, lbbVar.e, aje.zm);
            lbbVar.b = (bitmap2.getWidth() - lbbVar.d) / 2;
            lbbVar.c = (bitmap2.getHeight() - lbbVar.e) / 2;
            arrayList.add(lbbVar);
            a81Var.a(arrayList);
            return;
        }
        zw5 a2 = zw5.a(i, bitmap);
        a.d(a2).addOnSuccessListener(new saa(a81Var, (byte) 18)).addOnFailureListener(new wh(this, bitmap, i, ni8Var, a81Var));
        if (this.g0 == null) {
            bt5 bt5Var = bt5.b;
            dvh.i(bt5Var, "options cannot be null");
            synchronized (ep7.class) {
                ep7Var = (ep7) ym7.c().a(ep7.class);
            }
            n59 n59Var = (n59) ep7Var.a.get(bt5.class);
            dvh.h(n59Var);
            opg opgVar = (opg) n59Var.get();
            opgVar.getClass();
            c6i c6iVar = opgVar.c;
            qq qqVar = new qq();
            qqVar.c = uuh.b;
            fhg.a(1, new te1(c6iVar, new cz(qqVar, 1), fvh.c, c6iVar.b(), (byte) 4));
            new at5((op6) opgVar.a.c(bt5Var), (Executor) opgVar.b.a.get(), new sc4("vision.ica", 1L)).d(a2).addOnSuccessListener(new saa(this, (byte) 19)).addOnFailureListener(new t6a((byte) 23));
        }
        ArrayList arrayList2 = sy6.e0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            nz3.g(((dqb) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new u41((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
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
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.W1);
        yv7.f(this.a).b(this, yv7.Y1);
        yv7.f(this.a).b(this, yv7.X1);
        yv7.f(this.a).b(this, yv7.e2);
        yv7.f(this.a).b(this, yv7.c2);
        yv7.f(this.a).b(this, yv7.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            yv7.f(i).n(this, yv7.W1);
            yv7.f(this.a).n(this, yv7.Y1);
            yv7.f(this.a).n(this, yv7.X1);
            yv7.f(this.a).n(this, yv7.e2);
            yv7.f(this.a).n(this, yv7.c2);
            yv7.f(this.a).n(this, yv7.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = nm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = nm.P;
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
        rectF.inset(nm.M(-1.0f), nm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + nm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, nm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final daf dafVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final av1 av1Var, final d dVar) {
        nm.i3(new Runnable() { // from class: hbb
            @Override // java.lang.Runnable
            public final void run() {
                kbb kbbVar;
                mbb mbbVar = mbb.this;
                av1 av1Var2 = av1Var;
                byte b = 1;
                boolean z2 = av1Var2 == null || (kbbVar = mbbVar.d0) == null || !kbbVar.o;
                if (z2) {
                    kbb kbbVar2 = mbbVar.d0;
                    if (kbbVar2 != null) {
                        kbbVar2.a();
                    }
                    kbb kbbVar3 = new kbb();
                    kbbVar3.p = new ArrayList();
                    kbbVar3.q = new ArrayList();
                    kbbVar3.t = 0.0f;
                    kbbVar3.u = 0.0f;
                    mbbVar.d0 = kbbVar3;
                }
                kbb kbbVar4 = mbbVar.d0;
                kbbVar4.c = str2;
                String str4 = str;
                kbbVar4.b = str4;
                kbbVar4.a = str4;
                kbbVar4.d = charSequence;
                kbbVar4.h = z;
                kbbVar4.i = j;
                kbbVar4.j = stickerSet;
                kbbVar4.k = document;
                daf dafVar2 = dafVar;
                kbbVar4.s = dafVar2;
                kbbVar4.l = str3;
                kbbVar4.n = av1Var2;
                kbbVar4.m = dVar;
                ArrayList arrayList = kbbVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    kbbVar4.p.add(new File(kbbVar4.b));
                }
                if (!TextUtils.isEmpty(kbbVar4.a) && !TextUtils.equals(kbbVar4.a, kbbVar4.b)) {
                    arrayList.add(new File(kbbVar4.a));
                }
                if (!TextUtils.isEmpty(kbbVar4.l)) {
                    arrayList.add(new File(kbbVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        kbb kbbVar5 = mbbVar.d0;
                        kbbVar5.e = sy6.d0(document3, kbbVar5.c);
                        mbbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = mbbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        mbbVar.b();
                    } else if (dafVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        kbb kbbVar6 = mbbVar.d0;
                        String absolutePath = kgb.w(b6f.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        kbbVar6.b = absolutePath;
                        mbbVar.d0.r = new xa7(b6f.w0, tL_message, null, false, false);
                        mbbVar.d0.r.r0 = dafVar2;
                        MediaController.x().e0(mbbVar.d0.r, false, false, false);
                    } else {
                        og4.I(mbbVar.a).k0(false, 67108864, str4, true);
                    }
                } else {
                    mbbVar.b();
                }
                if (av1Var2 == null) {
                    tt3 tt3Var = mbbVar.h0;
                    if (tt3Var == null) {
                        tt3Var = new tt3(mbbVar.getContext(), ki6.M0(2131746485, null));
                        mbbVar.h0 = tt3Var;
                    }
                    tt3Var.setOnCancelListener(new cbb(mbbVar, b));
                    if (mbbVar.h0.getParent() == null) {
                        mbbVar.addView(mbbVar.h0, nqh.e(-1, -1, 17));
                    }
                    tt3 tt3Var2 = mbbVar.h0;
                    tt3Var2.I = true;
                    tt3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = yv7.d2;
            int i4 = yv7.c2;
            int i5 = yv7.e2;
            int i6 = yv7.X1;
            int i7 = yv7.Y1;
            int i8 = yv7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                yv7.f(this.a).n(this, i8);
                yv7.f(this.a).n(this, i7);
                yv7.f(this.a).n(this, i6);
                yv7.f(this.a).n(this, i5);
                yv7.f(this.a).n(this, i4);
                yv7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            yv7.f(this.a).b(this, i8);
            yv7.f(this.a).b(this, i7);
            yv7.f(this.a).b(this, i6);
            yv7.f(this.a).b(this, i5);
            yv7.f(this.a).b(this, i4);
            yv7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            this.l0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : nm.M(-18.0f)).setInterpolator(h63.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, nm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(vab vabVar) {
        this.f0 = vabVar;
    }
}
