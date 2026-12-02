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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class m8b extends FrameLayout implements kr7 {
    public volatile boolean E;
    public j8b F;
    public float G;
    public boolean H;
    public j8b[] I;
    public volatile Bitmap J;
    public int K;
    public Bitmap L;
    public boolean M;
    public final TextView N;
    public ValueAnimator O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public msb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public k8b a0;
    public final lm b;
    public final atb b0;
    public final lm c;
    public w7b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public lr3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final p18 i0;
    public boolean j0;
    public final Matrix k0;
    private Path l0;
    private Path m0;
    public final PathMeasure n;
    public final RectF n0;
    public float o0;
    public float p0;
    public final ArrayList q0;
    private final Path r;
    public final Rect r0;
    private final Path s;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public m8b(ContextThemeWrapper contextThemeWrapper, atb atbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        q53 q53Var = q53.h;
        this.b = new lm(0.0f, (View) null, 0L, 420L, q53Var);
        this.c = new lm(0.0f, (View) null, 0L, 420L, q53Var);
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
        this.G = 2.0f;
        this.f0 = new Matrix();
        this.k0 = new Matrix();
        this.n0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Rect();
        this.b0 = atbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(5.0f), gl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(gl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(or7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, vxe.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(gl.M(20.0f)));
        float M = gl.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(gl.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(gl.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(gl.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        p18 p18Var = new p18(contextThemeWrapper);
        this.i0 = p18Var;
        p18Var.setAlpha(0.0f);
        p18Var.setTranslationX(-gl.M(18.0f));
        p18Var.b(0.33f, 10.0f);
        p18Var.setBrushWeight(this.G);
        p18Var.setValueOverride(new xm8(this, (byte) 18));
        p18Var.setTranslationX(-gl.M(18.0f));
        p18Var.setAlpha(0.0f);
        addView(p18Var, vxe.c(-1.0f, -1));
    }

    public static void d(j8b j8bVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = j8bVar.e().getWidth();
        int height = j8bVar.e().getHeight();
        float max = Math.max(width, height) / (wja.o() == 2 ? 512.0f : 384.0f);
        if ((j8bVar.c / 90) % 2 != 0) {
            width = j8bVar.e().getHeight();
            height = j8bVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (j8bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(j8bVar.c, j8bVar.e().getWidth() / 2.0f, j8bVar.d.getHeight() / 2.0f);
            if ((j8bVar.c / 90) % 2 != 0) {
                float height2 = (j8bVar.e().getHeight() - j8bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(j8bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(j8bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        i8b i8bVar = null;
        i8b i8bVar2 = null;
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
                    i8bVar2 = new i8b(min, width3, width2);
                }
                if (i8bVar == null && z3 && iArr[i6] != 0) {
                    i8bVar = new i8b(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    i8bVar2 = new i8b(min, width3, width2);
                }
                if (i8bVar != null) {
                    arrayList.add(i8bVar);
                }
                if (i8bVar2 != null) {
                    arrayList2.add(i8bVar2);
                }
                i8bVar = null;
                i8bVar2 = null;
            }
            if (z5 && z) {
                i8bVar = new i8b(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        i8b i8bVar3 = null;
        i8b i8bVar4 = null;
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
                    i8bVar4 = new i8b(min, height4, height5);
                }
                if (i8bVar3 == null && z8 && iArr[width5] != 0) {
                    i8bVar3 = new i8b(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    i8bVar4 = new i8b(min, height4, height5);
                }
                if (i8bVar3 != null) {
                    arrayList3.add(i8bVar3);
                }
                if (i8bVar4 != null) {
                    arrayList4.add(i8bVar4);
                }
                i8bVar3 = null;
                i8bVar4 = null;
            }
            if (z10 && z6) {
                i8bVar3 = new i8b(min, height4, height5);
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
            i8b i8bVar5 = (i8b) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) i8bVar5).x, ((Point) i8bVar5).y);
            } else {
                path4.lineTo(((Point) i8bVar5).x, ((Point) i8bVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = j8bVar.l;
                path.reset();
                path2 = j8bVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                j8bVar.j = f8 * min2;
                j8bVar.k = f11 * min2;
                path3 = j8bVar.l;
                path3.offset((-j8bVar.j) / f9, (-j8bVar.k) / f9);
                j8bVar.f();
                return;
            }
            i8b i8bVar6 = (i8b) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) i8bVar6).x, ((Point) i8bVar6).y);
            } else {
                path5.lineTo(((Point) i8bVar6).x, ((Point) i8bVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((i8b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            i8b i8bVar = (i8b) arrayList.get(i - 1);
            i8b i8bVar2 = (i8b) arrayList.get(i);
            i++;
            i8b i8bVar3 = (i8b) arrayList.get(i);
            int i2 = ((Point) i8bVar2).x;
            int i3 = ((Point) i8bVar).x;
            int i4 = ((Point) i8bVar3).y;
            int i5 = ((Point) i8bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) i8bVar3).x - i3) * (((Point) i8bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(i8bVar2);
            }
        }
        arrayList2.add((i8b) m00.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final k8b k8bVar = this.a0;
        if (k8bVar != null) {
            final int i = dgc.t0;
            final byte b = 1;
            k8bVar.o = true;
            if (k8bVar.m != null) {
                i();
                k8bVar.m.a(k8bVar.b, k8bVar.e.document);
                gl.e3(new oxa((byte) 3), 250L);
                return;
            }
            final byte b2 = 0;
            if (k8bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = nv6.c0(k8bVar.k, k8bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = k8bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) { // from class: e8b
                    public final /* synthetic */ m8b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final m8b m8bVar = this.b;
                                final int i2 = i;
                                final k8b k8bVar2 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar3 = k8bVar2;
                                        int i3 = i2;
                                        final m8b m8bVar2 = m8bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar2.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            k8b k8bVar4 = k8bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            m8b m8bVar3 = m8bVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject3, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject3, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject3, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar2.n(tL_error2);
                                                    m8bVar2.i();
                                                }
                                                gy1 gy1Var = k8bVar3.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar2.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar4 = k8bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar3 = m8bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar2.n(tL_error2);
                                                    m8bVar2.i();
                                                }
                                                gy1 gy1Var2 = k8bVar3.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar2.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar4 = k8bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar3 = m8bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar2.n(tL_error2);
                                                    m8bVar2.i();
                                                }
                                                gy1 gy1Var3 = k8bVar3.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final m8b m8bVar2 = this.b;
                                final int i3 = i;
                                final k8b k8bVar3 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar32 = k8bVar3;
                                        int i32 = i3;
                                        final m8b m8bVar22 = m8bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            k8b k8bVar4 = k8bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            m8b m8bVar3 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var = k8bVar32.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar4 = k8bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar3 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var2 = k8bVar32.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar4 = k8bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar3 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar4.f.document;
                                                                    String str = k8bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar4.f.document, k8bVar4.l, Boolean.TRUE);
                                                                    m8bVar3.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar4.f.document;
                                                                    String str2 = k8bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var3 = k8bVar32.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final m8b m8bVar3 = this.b;
                                final int i4 = i;
                                final k8b k8bVar4 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar32 = k8bVar4;
                                        int i32 = i4;
                                        final m8b m8bVar22 = m8bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var = k8bVar32.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var2 = k8bVar32.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var3 = k8bVar32.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar32.n = null;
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
            if (k8bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = k8bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(k8bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) { // from class: e8b
                    public final /* synthetic */ m8b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final m8b m8bVar = this.b;
                                final int i2 = i;
                                final k8b k8bVar2 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar32 = k8bVar2;
                                        int i32 = i2;
                                        final m8b m8bVar22 = m8bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var = k8bVar32.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var2 = k8bVar32.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var3 = k8bVar32.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final m8b m8bVar2 = this.b;
                                final int i3 = i;
                                final k8b k8bVar3 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar32 = k8bVar3;
                                        int i32 = i3;
                                        final m8b m8bVar22 = m8bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var = k8bVar32.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var2 = k8bVar32.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var3 = k8bVar32.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final m8b m8bVar3 = this.b;
                                final int i4 = i;
                                final k8b k8bVar4 = k8bVar;
                                gl.d3(new Runnable() { // from class: f8b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final k8b k8bVar32 = k8bVar4;
                                        int i32 = i4;
                                        final m8b m8bVar22 = m8bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var = m8bVar22.e0;
                                                    if (lr3Var != null) {
                                                        lr3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var = k8bVar32.n;
                                                if (gy1Var != null) {
                                                    gy1Var.a(Boolean.valueOf(z));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    lr3 lr3Var2 = m8bVar22.e0;
                                                    if (lr3Var2 != null) {
                                                        lr3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var2 = k8bVar32.n;
                                                if (gy1Var2 != null) {
                                                    gy1Var2.a(Boolean.valueOf(z3));
                                                    k8bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    lr3 lr3Var3 = m8bVar22.e0;
                                                    if (lr3Var3 != null) {
                                                        lr3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: g8b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            k8b k8bVar42 = k8bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            m8b m8bVar32 = m8bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    or7 f = or7.f(dgc.t0);
                                                                    TLRPC.Document document = k8bVar42.f.document;
                                                                    String str = k8bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                    m8bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                    m8bVar32.i();
                                                                    break;
                                                                default:
                                                                    or7 f2 = or7.f(dgc.t0);
                                                                    TLRPC.Document document2 = k8bVar42.f.document;
                                                                    String str2 = k8bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                    m8bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    m8bVar22.n(tL_error2);
                                                    m8bVar22.i();
                                                }
                                                gy1 gy1Var3 = k8bVar32.n;
                                                if (gy1Var3 != null) {
                                                    gy1Var3.a(Boolean.valueOf(z2));
                                                    k8bVar32.n = null;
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
            if (k8bVar.h) {
                i();
                or7.f(i).m(or7.t3, Boolean.FALSE);
                gl.e3(new ona((Object) k8bVar, (byte) 25), 350L);
                gy1 gy1Var = k8bVar.n;
                if (gy1Var != null) {
                    gy1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (k8bVar.i == 0) {
                if (k8bVar.j != null) {
                    TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                    tL_stickers_addStickerToSet.stickerset = nv6.b0(k8bVar.j);
                    tL_stickers_addStickerToSet.sticker = k8bVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) { // from class: e8b
                        public final /* synthetic */ m8b b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final m8b m8bVar = this.b;
                                    final int i2 = i;
                                    final k8b k8bVar2 = k8bVar;
                                    gl.d3(new Runnable() { // from class: f8b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final k8b k8bVar32 = k8bVar2;
                                            int i32 = i2;
                                            final m8b m8bVar22 = m8bVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var = m8bVar22.e0;
                                                        if (lr3Var != null) {
                                                            lr3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var2 = k8bVar32.n;
                                                    if (gy1Var2 != null) {
                                                        gy1Var2.a(Boolean.valueOf(z));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        lr3 lr3Var2 = m8bVar22.e0;
                                                        if (lr3Var2 != null) {
                                                            lr3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var22 = k8bVar32.n;
                                                    if (gy1Var22 != null) {
                                                        gy1Var22.a(Boolean.valueOf(z3));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var3 = m8bVar22.e0;
                                                        if (lr3Var3 != null) {
                                                            lr3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var3 = k8bVar32.n;
                                                    if (gy1Var3 != null) {
                                                        gy1Var3.a(Boolean.valueOf(z2));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final m8b m8bVar2 = this.b;
                                    final int i3 = i;
                                    final k8b k8bVar3 = k8bVar;
                                    gl.d3(new Runnable() { // from class: f8b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final k8b k8bVar32 = k8bVar3;
                                            int i32 = i3;
                                            final m8b m8bVar22 = m8bVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var = m8bVar22.e0;
                                                        if (lr3Var != null) {
                                                            lr3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var2 = k8bVar32.n;
                                                    if (gy1Var2 != null) {
                                                        gy1Var2.a(Boolean.valueOf(z));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        lr3 lr3Var2 = m8bVar22.e0;
                                                        if (lr3Var2 != null) {
                                                            lr3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var22 = k8bVar32.n;
                                                    if (gy1Var22 != null) {
                                                        gy1Var22.a(Boolean.valueOf(z3));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var3 = m8bVar22.e0;
                                                        if (lr3Var3 != null) {
                                                            lr3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var3 = k8bVar32.n;
                                                    if (gy1Var3 != null) {
                                                        gy1Var3.a(Boolean.valueOf(z2));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final m8b m8bVar3 = this.b;
                                    final int i4 = i;
                                    final k8b k8bVar4 = k8bVar;
                                    gl.d3(new Runnable() { // from class: f8b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final k8b k8bVar32 = k8bVar4;
                                            int i32 = i4;
                                            final m8b m8bVar22 = m8bVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var = m8bVar22.e0;
                                                        if (lr3Var != null) {
                                                            lr3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var2 = k8bVar32.n;
                                                    if (gy1Var2 != null) {
                                                        gy1Var2.a(Boolean.valueOf(z));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        nv6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        nv6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        lr3 lr3Var2 = m8bVar22.e0;
                                                        if (lr3Var2 != null) {
                                                            lr3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var22 = k8bVar32.n;
                                                    if (gy1Var22 != null) {
                                                        gy1Var22.a(Boolean.valueOf(z3));
                                                        k8bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        nv6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!nv6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            nv6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        lr3 lr3Var3 = m8bVar22.e0;
                                                        if (lr3Var3 != null) {
                                                            lr3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: g8b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                k8b k8bVar42 = k8bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                m8b m8bVar32 = m8bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        or7 f = or7.f(dgc.t0);
                                                                        TLRPC.Document document = k8bVar42.f.document;
                                                                        String str = k8bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(or7.t3, bool, tLObject32, document, str, bool);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        or7.f(dgc.t0).m(or7.t3, Boolean.FALSE, tLObject32, k8bVar42.f.document, k8bVar42.l, Boolean.TRUE);
                                                                        m8bVar32.i();
                                                                        break;
                                                                    default:
                                                                        or7 f2 = or7.f(dgc.t0);
                                                                        TLRPC.Document document2 = k8bVar42.f.document;
                                                                        String str2 = k8bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(or7.t3, bool2, tLObject32, document2, str2, bool2);
                                                                        m8bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        m8bVar22.n(tL_error2);
                                                        m8bVar22.i();
                                                    }
                                                    gy1 gy1Var3 = k8bVar32.n;
                                                    if (gy1Var3 != null) {
                                                        gy1Var3.a(Boolean.valueOf(z2));
                                                        k8bVar32.n = null;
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
            oca.B(i).t0(k8bVar.f.document, null, k8bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            lr3 lr3Var = this.e0;
            if (lr3Var != null) {
                lr3Var.setProgress(1.0f);
            }
            gl.e3(new xh7(this, i, (byte) 19), 450L);
            gy1 gy1Var2 = k8bVar.n;
            if (gy1Var2 != null) {
                gy1Var2.a(Boolean.TRUE);
                k8bVar.n = null;
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        this.J = null;
        if (this.I != null) {
            int i = 0;
            while (true) {
                j8b[] j8bVarArr = this.I;
                if (i >= j8bVarArr.length) {
                    break;
                }
                j8b j8bVar = j8bVarArr[i];
                if (j8bVar != null) {
                    j8bVar.h();
                }
                i++;
            }
            this.I = null;
        }
        this.E = false;
        this.y = false;
        this.M = false;
        this.N.setAlpha(0.0f);
        this.N.setScaleX(0.3f);
        this.N.setScaleY(0.3f);
        k8b k8bVar = this.a0;
        if (k8bVar != null) {
            if (!k8bVar.o) {
                k8bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k8b k8bVar;
        if (i == or7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            k8b k8bVar2 = this.a0;
            if (k8bVar2 == null || !str.equalsIgnoreCase(k8bVar2.b)) {
                return;
            }
            k8b k8bVar3 = this.a0;
            k8bVar3.g = inputFile;
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = k8bVar3.g;
            if (k8bVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = k8bVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_messages_uploadMedia, new gxa(this, k8bVar3, (byte) 5), 2);
            return;
        }
        if (i == or7.W1) {
            String str2 = (String) objArr[0];
            k8b k8bVar4 = this.a0;
            if (k8bVar4 == null || !str2.equalsIgnoreCase(k8bVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                k8b k8bVar5 = this.a0;
                k8bVar5.u = Utilities.i(longValue / longValue2, 1.0f, k8bVar5.u);
                lr3 lr3Var = this.e0;
                if (lr3Var != null) {
                    lr3Var.setProgress(this.a0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.V1) {
            String str3 = (String) objArr[0];
            k8b k8bVar6 = this.a0;
            if (k8bVar6 == null || !str3.equalsIgnoreCase(k8bVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == or7.a2) {
            k8b k8bVar7 = this.a0;
            if (k8bVar7 == null || objArr[0] != k8bVar7.r) {
                return;
            }
            ud4.H(dgc.t0).j0(false, 67108864, this.a0.b, true);
            return;
        }
        if (i != or7.b2) {
            if (i == or7.c2 && (k8bVar = this.a0) != null && objArr[0] == k8bVar.r) {
                i();
                return;
            }
            return;
        }
        k8b k8bVar8 = this.a0;
        if (k8bVar8 == null || objArr[0] != k8bVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.a0.r.r0.X = true;
        ud4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
        k8b k8bVar9 = this.a0;
        k8bVar9.t = Math.max(k8bVar9.t, floatValue);
        lr3 lr3Var2 = this.e0;
        if (lr3Var2 != null) {
            lr3Var2.setProgress(this.a0.b());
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
        this.o0 = motionEvent.getX();
        float y = motionEvent.getY();
        this.p0 = y;
        if (this.I != null && this.O != null) {
            j8b j = j(this.o0, y);
            int i = 0;
            while (true) {
                j8b[] j8bVarArr = this.I;
                if (i >= j8bVarArr.length) {
                    break;
                }
                if (j8bVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.I[i].b) {
                    gl.X3(this);
                }
                this.I[i].b = z;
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
        j8b j8bVar = this.F;
        if (j8bVar != null) {
            this.L = bitmap;
            if (j8bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                j8b j8bVar2 = this.F;
                if (j8bVar2.c == 0) {
                    canvas.drawBitmap(j8bVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                j8b j8bVar3 = this.F;
                matrix.postRotate(j8bVar3.c, j8bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                if ((this.F.c / 90) % 2 != 0) {
                    float height = (r4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                    matrix.postTranslate(height, -height);
                }
                matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                canvas.drawBitmap(this.F.d(), matrix, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.e(false, 0.0f);
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.N;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(q53.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        j8b j8bVar;
        if (!this.M || (j8bVar = this.F) == null) {
            return null;
        }
        return j8bVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public msb getThanosEffect() {
        if (!msb.c()) {
            return null;
        }
        if (this.T == null) {
            msb msbVar = new msb(getContext(), new d8b(this, (byte) 0));
            this.T = msbVar;
            addView(msbVar, vxe.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        lm lmVar = this.c;
        lmVar.a = viewGroup;
        boolean z3 = this.j0;
        if (z3 || lmVar.c > 0.0f) {
            float d = viewGroup == null ? 1.0f : lmVar.d(z3 && !z2);
            j8b[] j8bVarArr = this.I;
            if (j8bVarArr != null) {
                for (j8b j8bVar : j8bVarArr) {
                    if (j8bVar != null && j8bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            j8bVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        lr3 lr3Var = this.e0;
        if (lr3Var != null) {
            lr3Var.a();
            this.e0 = null;
        }
    }

    public final j8b j(float f, float f2) {
        int width;
        int height;
        if (this.J == null) {
            return null;
        }
        int i = 0;
        while (true) {
            j8b[] j8bVarArr = this.I;
            if (i >= j8bVarArr.length) {
                return null;
            }
            j8b j8bVar = j8bVarArr[i];
            if (j8bVar != null) {
                int i2 = (j8bVar.c / 90) % 2;
                Bitmap bitmap = this.J;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.J.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.J.getHeight();
                }
                RectF rectF = gl.P;
                RectF rectF2 = this.I[i].i;
                float f3 = width;
                float f4 = rectF2.left / f3;
                float f5 = this.g0;
                float f6 = height;
                float f7 = rectF2.top / f6;
                float f8 = this.h0;
                rectF.set(f4 * f5, f7 * f8, (rectF2.right / f3) * f5, (rectF2.bottom / f6) * f8);
                this.f0.mapRect(rectF);
                if (rectF.contains(f, f2)) {
                    return j8bVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        j8b[] j8bVarArr = this.I;
        if (j8bVarArr != null) {
            for (j8b j8bVar : j8bVarArr) {
                if (j8bVar != null && (bitmap = j8bVar.e) != null) {
                    bitmap.recycle();
                    j8bVar.e = null;
                    Bitmap bitmap2 = j8bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        j8bVar.g = null;
                    }
                    d(j8bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, pe8 pe8Var) {
        dm7 dm7Var;
        int i4 = i2 <= 0 ? gl.q.x : i2;
        int i5 = i3 <= 0 ? gl.q.y : i3;
        this.U = i4;
        this.V = i5;
        if (this.E || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.J = bitmap;
        this.K = i;
        this.d0 = null;
        u61 u61Var = new u61((Object) this, i, (Object) pe8Var, (byte) 6);
        this.y = true;
        u00 u00Var = new u00();
        u00Var.b = true;
        u00Var.c = true;
        vxd a = j5f.a(new hjb(u00Var));
        if (k44.l(getContext()).h()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.J;
            l8b l8bVar = new l8b();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            l8bVar.e = min;
            l8bVar.d = min;
            l8bVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(l8bVar.a).drawRect(0.0f, 0.0f, l8bVar.d, l8bVar.e, etb.Hm);
            l8bVar.b = (bitmap2.getWidth() - l8bVar.d) / 2;
            l8bVar.c = (bitmap2.getHeight() - l8bVar.e) / 2;
            arrayList.add(l8bVar);
            u61Var.a(arrayList);
            return;
        }
        it5 a2 = it5.a(i, bitmap);
        a.c(a2).addOnSuccessListener(new ioa(u61Var, (byte) 12)).addOnFailureListener(new dg(this, bitmap, i, pe8Var, u61Var));
        if (this.d0 == null) {
            kp5 kp5Var = kp5.b;
            x1f.i(kp5Var, "options cannot be null");
            synchronized (dm7.class) {
                dm7Var = (dm7) vj7.c().a(dm7.class);
            }
            o19 o19Var = (o19) dm7Var.a.get(kp5.class);
            x1f.h(o19Var);
            uxd uxdVar = (uxd) o19Var.get();
            uxdVar.getClass();
            ief iefVar = uxdVar.c;
            dp dpVar = new dp();
            dpVar.c = d3f.b;
            psb.c(1, new rd1(iefVar, new px(dpVar, 1), o3f.c, iefVar.b(), (byte) 4));
            new jp5((wl6) uxdVar.a.c(kp5Var), (Executor) uxdVar.b.a.get(), new ga4("vision.ica", 1L)).c(a2).addOnSuccessListener(new ioa(this, (byte) 13)).addOnFailureListener(new wka((byte) 12));
        }
        ArrayList arrayList2 = nv6.d0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            yw3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new p31((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
    }

    public final void o() {
        Path path = this.l0;
        if (path == null) {
            this.l0 = new Path();
        } else {
            path.rewind();
        }
        if (this.m0 == null) {
            this.m0 = new Path();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.U1);
        or7.f(this.a).b(this, or7.W1);
        or7.f(this.a).b(this, or7.V1);
        or7.f(this.a).b(this, or7.c2);
        or7.f(this.a).b(this, or7.a2);
        or7.f(this.a).b(this, or7.b2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            or7.f(i).n(this, or7.U1);
            or7.f(this.a).n(this, or7.W1);
            or7.f(this.a).n(this, or7.V1);
            or7.f(this.a).n(this, or7.c2);
            or7.f(this.a).n(this, or7.a2);
            or7.f(this.a).n(this, or7.b2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = gl.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = gl.P;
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
        rectF.inset(gl.M(-1.0f), gl.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + gl.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, gl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final vjc vjcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final gy1 gy1Var, final c cVar) {
        gl.e3(new Runnable() { // from class: h8b
            @Override // java.lang.Runnable
            public final void run() {
                k8b k8bVar;
                m8b m8bVar = m8b.this;
                gy1 gy1Var2 = gy1Var;
                boolean z2 = gy1Var2 == null || (k8bVar = m8bVar.a0) == null || !k8bVar.o;
                if (z2) {
                    k8b k8bVar2 = m8bVar.a0;
                    if (k8bVar2 != null) {
                        k8bVar2.a();
                    }
                    k8b k8bVar3 = new k8b();
                    k8bVar3.p = new ArrayList();
                    k8bVar3.q = new ArrayList();
                    k8bVar3.t = 0.0f;
                    k8bVar3.u = 0.0f;
                    m8bVar.a0 = k8bVar3;
                }
                k8b k8bVar4 = m8bVar.a0;
                k8bVar4.c = str2;
                String str4 = str;
                k8bVar4.b = str4;
                k8bVar4.a = str4;
                k8bVar4.d = charSequence;
                k8bVar4.h = z;
                k8bVar4.i = j;
                k8bVar4.j = stickerSet;
                k8bVar4.k = document;
                vjc vjcVar2 = vjcVar;
                k8bVar4.s = vjcVar2;
                k8bVar4.l = str3;
                k8bVar4.n = gy1Var2;
                k8bVar4.m = cVar;
                ArrayList arrayList = k8bVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    k8bVar4.p.add(new File(k8bVar4.b));
                }
                if (!TextUtils.isEmpty(k8bVar4.a) && !TextUtils.equals(k8bVar4.a, k8bVar4.b)) {
                    arrayList.add(new File(k8bVar4.a));
                }
                if (!TextUtils.isEmpty(k8bVar4.l)) {
                    arrayList.add(new File(k8bVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        k8b k8bVar5 = m8bVar.a0;
                        k8bVar5.e = nv6.c0(document3, k8bVar5.c);
                        m8bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = m8bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        m8bVar.b();
                    } else if (vjcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        k8b k8bVar6 = m8bVar.a0;
                        String absolutePath = ddb.w(dgc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        k8bVar6.b = absolutePath;
                        m8bVar.a0.r = new z77(dgc.t0, tL_message, null, false, false);
                        m8bVar.a0.r.r0 = vjcVar2;
                        MediaController.z().j0(m8bVar.a0.r, false, false, false);
                    } else {
                        ud4.H(m8bVar.a).j0(false, 67108864, str4, true);
                    }
                } else {
                    m8bVar.b();
                }
                if (gy1Var2 == null) {
                    lr3 lr3Var = m8bVar.e0;
                    if (lr3Var == null) {
                        lr3Var = new lr3(m8bVar.getContext(), ue6.M0(2131746635, null));
                        m8bVar.e0 = lr3Var;
                    }
                    lr3Var.setOnCancelListener(new d8b(m8bVar, (byte) 1));
                    if (m8bVar.e0.getParent() == null) {
                        m8bVar.addView(m8bVar.e0, vxe.e(-1, -1, 17));
                    }
                    lr3 lr3Var2 = m8bVar.e0;
                    lr3Var2.F = true;
                    lr3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = or7.b2;
            int i4 = or7.a2;
            int i5 = or7.c2;
            int i6 = or7.V1;
            int i7 = or7.W1;
            int i8 = or7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                or7.f(this.a).n(this, i8);
                or7.f(this.a).n(this, i7);
                or7.f(this.a).n(this, i6);
                or7.f(this.a).n(this, i5);
                or7.f(this.a).n(this, i4);
                or7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            or7.f(this.a).b(this, i8);
            or7.f(this.a).b(this, i7);
            or7.f(this.a).b(this, i6);
            or7.f(this.a).b(this, i5);
            or7.f(this.a).b(this, i4);
            or7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.j0 != z) {
            this.j0 = z;
            this.i0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : gl.M(-18.0f)).setInterpolator(q53.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.q0;
                arrayList.clear();
                if (this.j0) {
                    Rect rect = this.r0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, gl.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.G = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(w7b w7bVar) {
        this.c0 = w7bVar;
    }
}
