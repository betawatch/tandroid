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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fdb extends FrameLayout implements kv7 {
    public volatile boolean E;
    public cdb F;
    public float G;
    public boolean H;
    public cdb[] I;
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
    public exb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public ddb a0;
    public final gn b;
    public final rxb b0;
    public final gn c;
    public pcb c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public bt3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final r58 i0;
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

    public fdb(ContextThemeWrapper contextThemeWrapper, rxb rxbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        f73 f73Var = f73.h;
        this.b = new gn(0.0f, (View) null, 0L, 420L, f73Var);
        this.c = new gn(0.0f, (View) null, 0L, 420L, f73Var);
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
        this.b0 = rxbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(5.0f), bm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(ov7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, x2f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        float M = bm.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(bm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(bm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        r58 r58Var = new r58(contextThemeWrapper);
        this.i0 = r58Var;
        r58Var.setAlpha(0.0f);
        r58Var.setTranslationX(-bm.M(18.0f));
        r58Var.b(0.33f, 10.0f);
        r58Var.setBrushWeight(this.G);
        r58Var.setValueOverride(new fv8(this, (byte) 19));
        r58Var.setTranslationX(-bm.M(18.0f));
        r58Var.setAlpha(0.0f);
        addView(r58Var, x2f.c(-1.0f, -1));
    }

    public static void d(cdb cdbVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = cdbVar.e().getWidth();
        int height = cdbVar.e().getHeight();
        float max = Math.max(width, height) / (doa.o() == 2 ? 512.0f : 384.0f);
        if ((cdbVar.c / 90) % 2 != 0) {
            width = cdbVar.e().getHeight();
            height = cdbVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (cdbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(cdbVar.c, cdbVar.e().getWidth() / 2.0f, cdbVar.d.getHeight() / 2.0f);
            if ((cdbVar.c / 90) % 2 != 0) {
                float height2 = (cdbVar.e().getHeight() - cdbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(cdbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(cdbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        bdb bdbVar = null;
        bdb bdbVar2 = null;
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
                    bdbVar2 = new bdb(min, width3, width2);
                }
                if (bdbVar == null && z3 && iArr[i6] != 0) {
                    bdbVar = new bdb(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    bdbVar2 = new bdb(min, width3, width2);
                }
                if (bdbVar != null) {
                    arrayList.add(bdbVar);
                }
                if (bdbVar2 != null) {
                    arrayList2.add(bdbVar2);
                }
                bdbVar = null;
                bdbVar2 = null;
            }
            if (z5 && z) {
                bdbVar = new bdb(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        bdb bdbVar3 = null;
        bdb bdbVar4 = null;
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
                    bdbVar4 = new bdb(min, height4, height5);
                }
                if (bdbVar3 == null && z8 && iArr[width5] != 0) {
                    bdbVar3 = new bdb(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    bdbVar4 = new bdb(min, height4, height5);
                }
                if (bdbVar3 != null) {
                    arrayList3.add(bdbVar3);
                }
                if (bdbVar4 != null) {
                    arrayList4.add(bdbVar4);
                }
                bdbVar3 = null;
                bdbVar4 = null;
            }
            if (z10 && z6) {
                bdbVar3 = new bdb(min, height4, height5);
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
            bdb bdbVar5 = (bdb) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) bdbVar5).x, ((Point) bdbVar5).y);
            } else {
                path4.lineTo(((Point) bdbVar5).x, ((Point) bdbVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = cdbVar.l;
                path.reset();
                path2 = cdbVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                cdbVar.j = f8 * min2;
                cdbVar.k = f11 * min2;
                path3 = cdbVar.l;
                path3.offset((-cdbVar.j) / f9, (-cdbVar.k) / f9);
                cdbVar.f();
                return;
            }
            bdb bdbVar6 = (bdb) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) bdbVar6).x, ((Point) bdbVar6).y);
            } else {
                path5.lineTo(((Point) bdbVar6).x, ((Point) bdbVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((bdb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            bdb bdbVar = (bdb) arrayList.get(i - 1);
            bdb bdbVar2 = (bdb) arrayList.get(i);
            i++;
            bdb bdbVar3 = (bdb) arrayList.get(i);
            int i2 = ((Point) bdbVar2).x;
            int i3 = ((Point) bdbVar).x;
            int i4 = ((Point) bdbVar3).y;
            int i5 = ((Point) bdbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) bdbVar3).x - i3) * (((Point) bdbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(bdbVar2);
            }
        }
        arrayList2.add((bdb) o40.h(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final ddb ddbVar = this.a0;
        if (ddbVar != null) {
            final int i = wkc.t0;
            final byte b = 1;
            ddbVar.o = true;
            if (ddbVar.m != null) {
                i();
                ddbVar.m.a(ddbVar.b, ddbVar.e.document);
                bm.g3(new dxa((byte) 5), 250L);
                return;
            }
            final byte b2 = 0;
            if (ddbVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = my6.c0(ddbVar.k, ddbVar.c).document;
                tL_stickers_replaceSticker.new_sticker = ddbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) { // from class: xcb
                    public final /* synthetic */ fdb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final fdb fdbVar = this.b;
                                final int i2 = i;
                                final ddb ddbVar2 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar3 = ddbVar2;
                                        int i3 = i2;
                                        final fdb fdbVar2 = fdbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar2.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            ddb ddbVar4 = ddbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            fdb fdbVar3 = fdbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject3, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject3, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject3, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar2.n(tL_error2);
                                                    fdbVar2.i();
                                                }
                                                tx1 tx1Var = ddbVar3.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar2.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar4 = ddbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar3 = fdbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar2.n(tL_error2);
                                                    fdbVar2.i();
                                                }
                                                tx1 tx1Var2 = ddbVar3.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar2.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar4 = ddbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar3 = fdbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar2.n(tL_error2);
                                                    fdbVar2.i();
                                                }
                                                tx1 tx1Var3 = ddbVar3.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final fdb fdbVar2 = this.b;
                                final int i3 = i;
                                final ddb ddbVar3 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar32 = ddbVar3;
                                        int i32 = i3;
                                        final fdb fdbVar22 = fdbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar22.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            ddb ddbVar4 = ddbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            fdb fdbVar3 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var = ddbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar22.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar4 = ddbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar3 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var2 = ddbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar22.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar4 = ddbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar3 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar4.f.document;
                                                                    String str = ddbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar4.f.document, ddbVar4.l, Boolean.TRUE);
                                                                    fdbVar3.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar4.f.document;
                                                                    String str2 = ddbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var3 = ddbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final fdb fdbVar3 = this.b;
                                final int i4 = i;
                                final ddb ddbVar4 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar32 = ddbVar4;
                                        int i32 = i4;
                                        final fdb fdbVar22 = fdbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar22.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var = ddbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar22.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var2 = ddbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar22.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var3 = ddbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar32.n = null;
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
            if (ddbVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = ddbVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(ddbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) { // from class: xcb
                    public final /* synthetic */ fdb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final fdb fdbVar = this.b;
                                final int i2 = i;
                                final ddb ddbVar2 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar32 = ddbVar2;
                                        int i32 = i2;
                                        final fdb fdbVar22 = fdbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar22.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var = ddbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar22.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var2 = ddbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar22.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var3 = ddbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final fdb fdbVar2 = this.b;
                                final int i3 = i;
                                final ddb ddbVar3 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar32 = ddbVar3;
                                        int i32 = i3;
                                        final fdb fdbVar22 = fdbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar22.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var = ddbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar22.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var2 = ddbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar22.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var3 = ddbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final fdb fdbVar3 = this.b;
                                final int i4 = i;
                                final ddb ddbVar4 = ddbVar;
                                bm.f3(new Runnable() { // from class: ycb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ddb ddbVar32 = ddbVar4;
                                        int i32 = i4;
                                        final fdb fdbVar22 = fdbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var = fdbVar22.e0;
                                                    if (bt3Var != null) {
                                                        bt3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var = ddbVar32.n;
                                                if (tx1Var != null) {
                                                    tx1Var.a(Boolean.valueOf(z));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    bt3 bt3Var2 = fdbVar22.e0;
                                                    if (bt3Var2 != null) {
                                                        bt3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var2 = ddbVar32.n;
                                                if (tx1Var2 != null) {
                                                    tx1Var2.a(Boolean.valueOf(z3));
                                                    ddbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bt3 bt3Var3 = fdbVar22.e0;
                                                    if (bt3Var3 != null) {
                                                        bt3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    bm.g3(new Runnable() { // from class: zcb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            ddb ddbVar42 = ddbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            fdb fdbVar32 = fdbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ov7 f = ov7.f(wkc.t0);
                                                                    TLRPC.Document document = ddbVar42.f.document;
                                                                    String str = ddbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                    fdbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                    fdbVar32.i();
                                                                    break;
                                                                default:
                                                                    ov7 f2 = ov7.f(wkc.t0);
                                                                    TLRPC.Document document2 = ddbVar42.f.document;
                                                                    String str2 = ddbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    fdbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    fdbVar22.n(tL_error2);
                                                    fdbVar22.i();
                                                }
                                                tx1 tx1Var3 = ddbVar32.n;
                                                if (tx1Var3 != null) {
                                                    tx1Var3.a(Boolean.valueOf(z2));
                                                    ddbVar32.n = null;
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
            if (ddbVar.h) {
                i();
                ov7.f(i).m(ov7.v3, Boolean.FALSE);
                bm.g3(new u8b(ddbVar, (byte) 6), 350L);
                tx1 tx1Var = ddbVar.n;
                if (tx1Var != null) {
                    tx1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (ddbVar.i == 0) {
                if (ddbVar.j != null) {
                    TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                    tL_stickers_addStickerToSet.stickerset = my6.b0(ddbVar.j);
                    tL_stickers_addStickerToSet.sticker = ddbVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) { // from class: xcb
                        public final /* synthetic */ fdb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final fdb fdbVar = this.b;
                                    final int i2 = i;
                                    final ddb ddbVar2 = ddbVar;
                                    bm.f3(new Runnable() { // from class: ycb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final ddb ddbVar32 = ddbVar2;
                                            int i32 = i2;
                                            final fdb fdbVar22 = fdbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var = fdbVar22.e0;
                                                        if (bt3Var != null) {
                                                            bt3Var.setProgress(1.0f);
                                                        }
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var2 = ddbVar32.n;
                                                    if (tx1Var2 != null) {
                                                        tx1Var2.a(Boolean.valueOf(z));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        bt3 bt3Var2 = fdbVar22.e0;
                                                        if (bt3Var2 != null) {
                                                            bt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var22 = ddbVar32.n;
                                                    if (tx1Var22 != null) {
                                                        tx1Var22.a(Boolean.valueOf(z3));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var3 = fdbVar22.e0;
                                                        if (bt3Var3 != null) {
                                                            bt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var3 = ddbVar32.n;
                                                    if (tx1Var3 != null) {
                                                        tx1Var3.a(Boolean.valueOf(z2));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final fdb fdbVar2 = this.b;
                                    final int i3 = i;
                                    final ddb ddbVar3 = ddbVar;
                                    bm.f3(new Runnable() { // from class: ycb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final ddb ddbVar32 = ddbVar3;
                                            int i32 = i3;
                                            final fdb fdbVar22 = fdbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var = fdbVar22.e0;
                                                        if (bt3Var != null) {
                                                            bt3Var.setProgress(1.0f);
                                                        }
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var2 = ddbVar32.n;
                                                    if (tx1Var2 != null) {
                                                        tx1Var2.a(Boolean.valueOf(z));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        bt3 bt3Var2 = fdbVar22.e0;
                                                        if (bt3Var2 != null) {
                                                            bt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var22 = ddbVar32.n;
                                                    if (tx1Var22 != null) {
                                                        tx1Var22.a(Boolean.valueOf(z3));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var3 = fdbVar22.e0;
                                                        if (bt3Var3 != null) {
                                                            bt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var3 = ddbVar32.n;
                                                    if (tx1Var3 != null) {
                                                        tx1Var3.a(Boolean.valueOf(z2));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final fdb fdbVar3 = this.b;
                                    final int i4 = i;
                                    final ddb ddbVar4 = ddbVar;
                                    bm.f3(new Runnable() { // from class: ycb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final ddb ddbVar32 = ddbVar4;
                                            int i32 = i4;
                                            final fdb fdbVar22 = fdbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        my6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var = fdbVar22.e0;
                                                        if (bt3Var != null) {
                                                            bt3Var.setProgress(1.0f);
                                                        }
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var2 = ddbVar32.n;
                                                    if (tx1Var2 != null) {
                                                        tx1Var2.a(Boolean.valueOf(z));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        my6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        my6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        bt3 bt3Var2 = fdbVar22.e0;
                                                        if (bt3Var2 != null) {
                                                            bt3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var22 = ddbVar32.n;
                                                    if (tx1Var22 != null) {
                                                        tx1Var22.a(Boolean.valueOf(z3));
                                                        ddbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        my6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!my6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            my6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bt3 bt3Var3 = fdbVar22.e0;
                                                        if (bt3Var3 != null) {
                                                            bt3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        bm.g3(new Runnable() { // from class: zcb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                ddb ddbVar42 = ddbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                fdb fdbVar32 = fdbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ov7 f = ov7.f(wkc.t0);
                                                                        TLRPC.Document document = ddbVar42.f.document;
                                                                        String str = ddbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ov7.v3, bool, tLObject32, document, str, bool);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ov7.f(wkc.t0).m(ov7.v3, Boolean.FALSE, tLObject32, ddbVar42.f.document, ddbVar42.l, Boolean.TRUE);
                                                                        fdbVar32.i();
                                                                        break;
                                                                    default:
                                                                        ov7 f2 = ov7.f(wkc.t0);
                                                                        TLRPC.Document document2 = ddbVar42.f.document;
                                                                        String str2 = ddbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ov7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        fdbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        fdbVar22.n(tL_error2);
                                                        fdbVar22.i();
                                                    }
                                                    tx1 tx1Var3 = ddbVar32.n;
                                                    if (tx1Var3 != null) {
                                                        tx1Var3.a(Boolean.valueOf(z2));
                                                        ddbVar32.n = null;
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
            nga.B(i).t0(ddbVar.f.document, null, ddbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            bt3 bt3Var = this.e0;
            if (bt3Var != null) {
                bt3Var.setProgress(1.0f);
            }
            bm.g3(new gi7(this, i, (byte) 25), 450L);
            tx1 tx1Var2 = ddbVar.n;
            if (tx1Var2 != null) {
                tx1Var2.a(Boolean.TRUE);
                ddbVar.n = null;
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
                cdb[] cdbVarArr = this.I;
                if (i >= cdbVarArr.length) {
                    break;
                }
                cdb cdbVar = cdbVarArr[i];
                if (cdbVar != null) {
                    cdbVar.h();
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
        ddb ddbVar = this.a0;
        if (ddbVar != null) {
            if (!ddbVar.o) {
                ddbVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ddb ddbVar;
        if (i == ov7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            ddb ddbVar2 = this.a0;
            if (ddbVar2 == null || !str.equalsIgnoreCase(ddbVar2.b)) {
                return;
            }
            ddb ddbVar3 = this.a0;
            ddbVar3.g = inputFile;
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = ddbVar3.g;
            if (ddbVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = ddbVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_messages_uploadMedia, new q2b(this, ddbVar3, (byte) 4), 2);
            return;
        }
        if (i == ov7.Y1) {
            String str2 = (String) objArr[0];
            ddb ddbVar4 = this.a0;
            if (ddbVar4 == null || !str2.equalsIgnoreCase(ddbVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                ddb ddbVar5 = this.a0;
                ddbVar5.u = Utilities.i(longValue / longValue2, 1.0f, ddbVar5.u);
                bt3 bt3Var = this.e0;
                if (bt3Var != null) {
                    bt3Var.setProgress(this.a0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == ov7.X1) {
            String str3 = (String) objArr[0];
            ddb ddbVar6 = this.a0;
            if (ddbVar6 == null || !str3.equalsIgnoreCase(ddbVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == ov7.c2) {
            ddb ddbVar7 = this.a0;
            if (ddbVar7 == null || objArr[0] != ddbVar7.r) {
                return;
            }
            uf4.H(wkc.t0).j0(false, 67108864, this.a0.b, true);
            return;
        }
        if (i != ov7.d2) {
            if (i == ov7.e2 && (ddbVar = this.a0) != null && objArr[0] == ddbVar.r) {
                i();
                return;
            }
            return;
        }
        ddb ddbVar8 = this.a0;
        if (ddbVar8 == null || objArr[0] != ddbVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.a0.r.r0.X = true;
        uf4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
        ddb ddbVar9 = this.a0;
        ddbVar9.t = Math.max(ddbVar9.t, floatValue);
        bt3 bt3Var2 = this.e0;
        if (bt3Var2 != null) {
            bt3Var2.setProgress(this.a0.b());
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
            cdb j = j(this.o0, y);
            int i = 0;
            while (true) {
                cdb[] cdbVarArr = this.I;
                if (i >= cdbVarArr.length) {
                    break;
                }
                if (cdbVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.I[i].b) {
                    bm.Z3(this);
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
        cdb cdbVar = this.F;
        if (cdbVar != null) {
            this.L = bitmap;
            if (cdbVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                cdb cdbVar2 = this.F;
                if (cdbVar2.c == 0) {
                    canvas.drawBitmap(cdbVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                cdb cdbVar3 = this.F;
                matrix.postRotate(cdbVar3.c, cdbVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(f73.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        cdb cdbVar;
        if (!this.M || (cdbVar = this.F) == null) {
            return null;
        }
        return cdbVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public exb getThanosEffect() {
        if (!exb.c()) {
            return null;
        }
        if (this.T == null) {
            exb exbVar = new exb(getContext(), new wcb(this, (byte) 0));
            this.T = exbVar;
            addView(exbVar, x2f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        gn gnVar = this.c;
        gnVar.a = viewGroup;
        boolean z3 = this.j0;
        if (z3 || gnVar.c > 0.0f) {
            float d = viewGroup == null ? 1.0f : gnVar.d(z3 && !z2);
            cdb[] cdbVarArr = this.I;
            if (cdbVarArr != null) {
                for (cdb cdbVar : cdbVarArr) {
                    if (cdbVar != null && cdbVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            cdbVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        bt3 bt3Var = this.e0;
        if (bt3Var != null) {
            bt3Var.a();
            this.e0 = null;
        }
    }

    public final cdb j(float f, float f2) {
        int width;
        int height;
        if (this.J == null) {
            return null;
        }
        int i = 0;
        while (true) {
            cdb[] cdbVarArr = this.I;
            if (i >= cdbVarArr.length) {
                return null;
            }
            cdb cdbVar = cdbVarArr[i];
            if (cdbVar != null) {
                int i2 = (cdbVar.c / 90) % 2;
                Bitmap bitmap = this.J;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.J.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.J.getHeight();
                }
                RectF rectF = bm.P;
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
                    return cdbVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        cdb[] cdbVarArr = this.I;
        if (cdbVarArr != null) {
            for (cdb cdbVar : cdbVarArr) {
                if (cdbVar != null && (bitmap = cdbVar.e) != null) {
                    bitmap.recycle();
                    cdbVar.e = null;
                    Bitmap bitmap2 = cdbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        cdbVar.g = null;
                    }
                    d(cdbVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ri8 ri8Var) {
        ap7 ap7Var;
        int i4 = i2 <= 0 ? bm.q.x : i2;
        int i5 = i3 <= 0 ? bm.q.y : i3;
        this.U = i4;
        this.V = i5;
        if (this.E || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.J = bitmap;
        this.K = i;
        this.d0 = null;
        u71 u71Var = new u71((Object) this, i, (Object) ri8Var, (byte) 5);
        this.y = true;
        r10 r10Var = new r10();
        r10Var.b = true;
        r10Var.c = true;
        s2e a = laf.a(new ynb(r10Var));
        if (a64.l(getContext()).h()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.J;
            edb edbVar = new edb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            edbVar.e = min;
            edbVar.d = min;
            edbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(edbVar.a).drawRect(0.0f, 0.0f, edbVar.d, edbVar.e, vxb.zm);
            edbVar.b = (bitmap2.getWidth() - edbVar.d) / 2;
            edbVar.c = (bitmap2.getHeight() - edbVar.e) / 2;
            arrayList.add(edbVar);
            u71Var.a(arrayList);
            return;
        }
        qw5 a2 = qw5.a(i, bitmap);
        a.c(a2).addOnSuccessListener(new jpa(u71Var, (byte) 13)).addOnFailureListener(new yg(this, bitmap, i, ri8Var, u71Var));
        if (this.d0 == null) {
            ss5 ss5Var = ss5.b;
            z6f.i(ss5Var, "options cannot be null");
            synchronized (ap7.class) {
                ap7Var = (ap7) wm7.c().a(ap7.class);
            }
            x59 x59Var = (x59) ap7Var.a.get(ss5.class);
            z6f.h(x59Var);
            r2e r2eVar = (r2e) x59Var.get();
            r2eVar.getClass();
            gjf gjfVar = r2eVar.c;
            eq eqVar = new eq();
            eqVar.c = z7f.b;
            c4c.c(1, new re1(gjfVar, new oy(eqVar, 1), k8f.c, gjfVar.b(), (byte) 4));
            new rs5((ip6) r2eVar.a.c(ss5Var), (Executor) r2eVar.b.a.get(), new vb4("vision.ica", 1L)).c(a2).addOnSuccessListener(new jpa(this, (byte) 14)).addOnFailureListener(new gja((byte) 18));
        }
        ArrayList arrayList2 = my6.d0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            oy3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new m41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.a).b(this, ov7.W1);
        ov7.f(this.a).b(this, ov7.Y1);
        ov7.f(this.a).b(this, ov7.X1);
        ov7.f(this.a).b(this, ov7.e2);
        ov7.f(this.a).b(this, ov7.c2);
        ov7.f(this.a).b(this, ov7.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            ov7.f(i).n(this, ov7.W1);
            ov7.f(this.a).n(this, ov7.Y1);
            ov7.f(this.a).n(this, ov7.X1);
            ov7.f(this.a).n(this, ov7.e2);
            ov7.f(this.a).n(this, ov7.c2);
            ov7.f(this.a).n(this, ov7.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = bm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = bm.P;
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
        rectF.inset(bm.M(-1.0f), bm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + bm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final qoc qocVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final tx1 tx1Var, final c cVar) {
        bm.g3(new Runnable() { // from class: adb
            @Override // java.lang.Runnable
            public final void run() {
                ddb ddbVar;
                fdb fdbVar = fdb.this;
                tx1 tx1Var2 = tx1Var;
                boolean z2 = tx1Var2 == null || (ddbVar = fdbVar.a0) == null || !ddbVar.o;
                if (z2) {
                    ddb ddbVar2 = fdbVar.a0;
                    if (ddbVar2 != null) {
                        ddbVar2.a();
                    }
                    ddb ddbVar3 = new ddb();
                    ddbVar3.p = new ArrayList();
                    ddbVar3.q = new ArrayList();
                    ddbVar3.t = 0.0f;
                    ddbVar3.u = 0.0f;
                    fdbVar.a0 = ddbVar3;
                }
                ddb ddbVar4 = fdbVar.a0;
                ddbVar4.c = str2;
                String str4 = str;
                ddbVar4.b = str4;
                ddbVar4.a = str4;
                ddbVar4.d = charSequence;
                ddbVar4.h = z;
                ddbVar4.i = j;
                ddbVar4.j = stickerSet;
                ddbVar4.k = document;
                qoc qocVar2 = qocVar;
                ddbVar4.s = qocVar2;
                ddbVar4.l = str3;
                ddbVar4.n = tx1Var2;
                ddbVar4.m = cVar;
                ArrayList arrayList = ddbVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    ddbVar4.p.add(new File(ddbVar4.b));
                }
                if (!TextUtils.isEmpty(ddbVar4.a) && !TextUtils.equals(ddbVar4.a, ddbVar4.b)) {
                    arrayList.add(new File(ddbVar4.a));
                }
                if (!TextUtils.isEmpty(ddbVar4.l)) {
                    arrayList.add(new File(ddbVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        ddb ddbVar5 = fdbVar.a0;
                        ddbVar5.e = my6.c0(document3, ddbVar5.c);
                        fdbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = fdbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        fdbVar.b();
                    } else if (qocVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        ddb ddbVar6 = fdbVar.a0;
                        String absolutePath = whb.w(wkc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        ddbVar6.b = absolutePath;
                        fdbVar.a0.r = new xa7(wkc.t0, tL_message, null, false, false);
                        fdbVar.a0.r.r0 = qocVar2;
                        MediaController.y().e0(fdbVar.a0.r, false, false, false);
                    } else {
                        uf4.H(fdbVar.a).j0(false, 67108864, str4, true);
                    }
                } else {
                    fdbVar.b();
                }
                if (tx1Var2 == null) {
                    bt3 bt3Var = fdbVar.e0;
                    if (bt3Var == null) {
                        bt3Var = new bt3(fdbVar.getContext(), fi6.M0(2131746563, null));
                        fdbVar.e0 = bt3Var;
                    }
                    bt3Var.setOnCancelListener(new wcb(fdbVar, (byte) 1));
                    if (fdbVar.e0.getParent() == null) {
                        fdbVar.addView(fdbVar.e0, x2f.e(-1, -1, 17));
                    }
                    bt3 bt3Var2 = fdbVar.e0;
                    bt3Var2.F = true;
                    bt3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = ov7.d2;
            int i4 = ov7.c2;
            int i5 = ov7.e2;
            int i6 = ov7.X1;
            int i7 = ov7.Y1;
            int i8 = ov7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                ov7.f(this.a).n(this, i8);
                ov7.f(this.a).n(this, i7);
                ov7.f(this.a).n(this, i6);
                ov7.f(this.a).n(this, i5);
                ov7.f(this.a).n(this, i4);
                ov7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            ov7.f(this.a).b(this, i8);
            ov7.f(this.a).b(this, i7);
            ov7.f(this.a).b(this, i6);
            ov7.f(this.a).b(this, i5);
            ov7.f(this.a).b(this, i4);
            ov7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.j0 != z) {
            this.j0 = z;
            this.i0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : bm.M(-18.0f)).setInterpolator(f73.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(pcb pcbVar) {
        this.c0 = pcbVar;
    }
}
