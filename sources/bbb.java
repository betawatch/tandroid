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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bbb extends FrameLayout implements ut7 {
    public volatile boolean E;
    public yab F;
    public float G;
    public boolean H;
    public yab[] I;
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
    public avb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public zab a0;
    public final zm b;
    public final nvb b0;
    public final zm c;
    public lab c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public ls3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final t38 i0;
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

    public bbb(ContextThemeWrapper contextThemeWrapper, nvb nvbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        n63 n63Var = n63.h;
        this.b = new zm(0.0f, (View) null, 0L, 420L, n63Var);
        this.c = new zm(0.0f, (View) null, 0L, 420L, n63Var);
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
        this.b0 = nvbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(ul.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{ul.M(5.0f), ul.M(10.0f)}, 0.5f));
        paint.setShadowLayer(ul.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(yt7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, n0f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(ul.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(ul.M(20.0f)));
        float M = ul.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(ul.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(ul.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(ul.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        t38 t38Var = new t38(contextThemeWrapper);
        this.i0 = t38Var;
        t38Var.setAlpha(0.0f);
        t38Var.setTranslationX(-ul.M(18.0f));
        t38Var.b(0.33f, 10.0f);
        t38Var.setBrushWeight(this.G);
        t38Var.setValueOverride(new sg9(this, (byte) 12));
        t38Var.setTranslationX(-ul.M(18.0f));
        t38Var.setAlpha(0.0f);
        addView(t38Var, n0f.c(-1.0f, -1));
    }

    public static void d(yab yabVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = yabVar.e().getWidth();
        int height = yabVar.e().getHeight();
        float max = Math.max(width, height) / (fma.o() == 2 ? 512.0f : 384.0f);
        if ((yabVar.c / 90) % 2 != 0) {
            width = yabVar.e().getHeight();
            height = yabVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (yabVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(yabVar.c, yabVar.e().getWidth() / 2.0f, yabVar.d.getHeight() / 2.0f);
            if ((yabVar.c / 90) % 2 != 0) {
                float height2 = (yabVar.e().getHeight() - yabVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(yabVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(yabVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        xab xabVar = null;
        xab xabVar2 = null;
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
                    xabVar2 = new xab(min, width3, width2);
                }
                if (xabVar == null && z3 && iArr[i6] != 0) {
                    xabVar = new xab(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    xabVar2 = new xab(min, width3, width2);
                }
                if (xabVar != null) {
                    arrayList.add(xabVar);
                }
                if (xabVar2 != null) {
                    arrayList2.add(xabVar2);
                }
                xabVar = null;
                xabVar2 = null;
            }
            if (z5 && z) {
                xabVar = new xab(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        xab xabVar3 = null;
        xab xabVar4 = null;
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
                    xabVar4 = new xab(min, height4, height5);
                }
                if (xabVar3 == null && z8 && iArr[width5] != 0) {
                    xabVar3 = new xab(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    xabVar4 = new xab(min, height4, height5);
                }
                if (xabVar3 != null) {
                    arrayList3.add(xabVar3);
                }
                if (xabVar4 != null) {
                    arrayList4.add(xabVar4);
                }
                xabVar3 = null;
                xabVar4 = null;
            }
            if (z10 && z6) {
                xabVar3 = new xab(min, height4, height5);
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
            xab xabVar5 = (xab) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) xabVar5).x, ((Point) xabVar5).y);
            } else {
                path4.lineTo(((Point) xabVar5).x, ((Point) xabVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = yabVar.l;
                path.reset();
                path2 = yabVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                yabVar.j = f8 * min2;
                yabVar.k = f11 * min2;
                path3 = yabVar.l;
                path3.offset((-yabVar.j) / f9, (-yabVar.k) / f9);
                yabVar.f();
                return;
            }
            xab xabVar6 = (xab) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) xabVar6).x, ((Point) xabVar6).y);
            } else {
                path5.lineTo(((Point) xabVar6).x, ((Point) xabVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((xab) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            xab xabVar = (xab) arrayList.get(i - 1);
            xab xabVar2 = (xab) arrayList.get(i);
            i++;
            xab xabVar3 = (xab) arrayList.get(i);
            int i2 = ((Point) xabVar2).x;
            int i3 = ((Point) xabVar).x;
            int i4 = ((Point) xabVar3).y;
            int i5 = ((Point) xabVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) xabVar3).x - i3) * (((Point) xabVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(xabVar2);
            }
        }
        arrayList2.add((xab) f10.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final zab zabVar = this.a0;
        if (zabVar != null) {
            final int i = uic.t0;
            final byte b = 1;
            zabVar.o = true;
            if (zabVar.m != null) {
                i();
                zabVar.m.a(zabVar.b, zabVar.e.document);
                ul.f3(new eva((byte) 5), 250L);
                return;
            }
            final byte b2 = 0;
            if (zabVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = yw6.c0(zabVar.k, zabVar.c).document;
                tL_stickers_replaceSticker.new_sticker = zabVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) { // from class: tab
                    public final /* synthetic */ bbb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final bbb bbbVar = this.b;
                                final int i2 = i;
                                final zab zabVar2 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar3 = zabVar2;
                                        int i3 = i2;
                                        final bbb bbbVar2 = bbbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar2.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            zab zabVar4 = zabVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            bbb bbbVar3 = bbbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject3, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject3, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject3, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar2.n(tL_error2);
                                                    bbbVar2.i();
                                                }
                                                yy1 yy1Var = zabVar3.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar2.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar4 = zabVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar3 = bbbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar2.n(tL_error2);
                                                    bbbVar2.i();
                                                }
                                                yy1 yy1Var2 = zabVar3.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar2.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar4 = zabVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar3 = bbbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar2.n(tL_error2);
                                                    bbbVar2.i();
                                                }
                                                yy1 yy1Var3 = zabVar3.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final bbb bbbVar2 = this.b;
                                final int i3 = i;
                                final zab zabVar3 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar32 = zabVar3;
                                        int i32 = i3;
                                        final bbb bbbVar22 = bbbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar22.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            zab zabVar4 = zabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bbb bbbVar3 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var = zabVar32.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar22.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar4 = zabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar3 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var2 = zabVar32.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar22.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar4 = zabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar3 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar4.f.document;
                                                                    String str = zabVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar4.f.document, zabVar4.l, Boolean.TRUE);
                                                                    bbbVar3.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar4.f.document;
                                                                    String str2 = zabVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var3 = zabVar32.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final bbb bbbVar3 = this.b;
                                final int i4 = i;
                                final zab zabVar4 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar32 = zabVar4;
                                        int i32 = i4;
                                        final bbb bbbVar22 = bbbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar22.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var = zabVar32.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar22.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var2 = zabVar32.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar22.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var3 = zabVar32.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar32.n = null;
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
            if (zabVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = zabVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(zabVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) { // from class: tab
                    public final /* synthetic */ bbb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final bbb bbbVar = this.b;
                                final int i2 = i;
                                final zab zabVar2 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar32 = zabVar2;
                                        int i32 = i2;
                                        final bbb bbbVar22 = bbbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar22.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var = zabVar32.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar22.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var2 = zabVar32.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar22.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var3 = zabVar32.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final bbb bbbVar2 = this.b;
                                final int i3 = i;
                                final zab zabVar3 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar32 = zabVar3;
                                        int i32 = i3;
                                        final bbb bbbVar22 = bbbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar22.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var = zabVar32.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar22.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var2 = zabVar32.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar22.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var3 = zabVar32.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final bbb bbbVar3 = this.b;
                                final int i4 = i;
                                final zab zabVar4 = zabVar;
                                ul.e3(new Runnable() { // from class: uab
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zab zabVar32 = zabVar4;
                                        int i32 = i4;
                                        final bbb bbbVar22 = bbbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var = bbbVar22.e0;
                                                    if (ls3Var != null) {
                                                        ls3Var.setProgress(1.0f);
                                                    }
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var = zabVar32.n;
                                                if (yy1Var != null) {
                                                    yy1Var.a(Boolean.valueOf(z));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ls3 ls3Var2 = bbbVar22.e0;
                                                    if (ls3Var2 != null) {
                                                        ls3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var2 = zabVar32.n;
                                                if (yy1Var2 != null) {
                                                    yy1Var2.a(Boolean.valueOf(z3));
                                                    zabVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ls3 ls3Var3 = bbbVar22.e0;
                                                    if (ls3Var3 != null) {
                                                        ls3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    ul.f3(new Runnable() { // from class: vab
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zab zabVar42 = zabVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bbb bbbVar32 = bbbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    yt7 f = yt7.f(uic.t0);
                                                                    TLRPC.Document document = zabVar42.f.document;
                                                                    String str = zabVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                    bbbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                    bbbVar32.i();
                                                                    break;
                                                                default:
                                                                    yt7 f2 = yt7.f(uic.t0);
                                                                    TLRPC.Document document2 = zabVar42.f.document;
                                                                    String str2 = zabVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                    bbbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bbbVar22.n(tL_error2);
                                                    bbbVar22.i();
                                                }
                                                yy1 yy1Var3 = zabVar32.n;
                                                if (yy1Var3 != null) {
                                                    yy1Var3.a(Boolean.valueOf(z2));
                                                    zabVar32.n = null;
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
            if (zabVar.h) {
                i();
                yt7.f(i).m(yt7.v3, Boolean.FALSE);
                ul.f3(new kna((Object) zabVar, (byte) 29), 350L);
                yy1 yy1Var = zabVar.n;
                if (yy1Var != null) {
                    yy1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (zabVar.i == 0) {
                if (zabVar.j != null) {
                    TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                    tL_stickers_addStickerToSet.stickerset = yw6.b0(zabVar.j);
                    tL_stickers_addStickerToSet.sticker = zabVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) { // from class: tab
                        public final /* synthetic */ bbb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final bbb bbbVar = this.b;
                                    final int i2 = i;
                                    final zab zabVar2 = zabVar;
                                    ul.e3(new Runnable() { // from class: uab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zab zabVar32 = zabVar2;
                                            int i32 = i2;
                                            final bbb bbbVar22 = bbbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var = bbbVar22.e0;
                                                        if (ls3Var != null) {
                                                            ls3Var.setProgress(1.0f);
                                                        }
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var2 = zabVar32.n;
                                                    if (yy1Var2 != null) {
                                                        yy1Var2.a(Boolean.valueOf(z));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        ls3 ls3Var2 = bbbVar22.e0;
                                                        if (ls3Var2 != null) {
                                                            ls3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var22 = zabVar32.n;
                                                    if (yy1Var22 != null) {
                                                        yy1Var22.a(Boolean.valueOf(z3));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var3 = bbbVar22.e0;
                                                        if (ls3Var3 != null) {
                                                            ls3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var3 = zabVar32.n;
                                                    if (yy1Var3 != null) {
                                                        yy1Var3.a(Boolean.valueOf(z2));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final bbb bbbVar2 = this.b;
                                    final int i3 = i;
                                    final zab zabVar3 = zabVar;
                                    ul.e3(new Runnable() { // from class: uab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zab zabVar32 = zabVar3;
                                            int i32 = i3;
                                            final bbb bbbVar22 = bbbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var = bbbVar22.e0;
                                                        if (ls3Var != null) {
                                                            ls3Var.setProgress(1.0f);
                                                        }
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var2 = zabVar32.n;
                                                    if (yy1Var2 != null) {
                                                        yy1Var2.a(Boolean.valueOf(z));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        ls3 ls3Var2 = bbbVar22.e0;
                                                        if (ls3Var2 != null) {
                                                            ls3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var22 = zabVar32.n;
                                                    if (yy1Var22 != null) {
                                                        yy1Var22.a(Boolean.valueOf(z3));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var3 = bbbVar22.e0;
                                                        if (ls3Var3 != null) {
                                                            ls3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var3 = zabVar32.n;
                                                    if (yy1Var3 != null) {
                                                        yy1Var3.a(Boolean.valueOf(z2));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final bbb bbbVar3 = this.b;
                                    final int i4 = i;
                                    final zab zabVar4 = zabVar;
                                    ul.e3(new Runnable() { // from class: uab
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zab zabVar32 = zabVar4;
                                            int i32 = i4;
                                            final bbb bbbVar22 = bbbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var = bbbVar22.e0;
                                                        if (ls3Var != null) {
                                                            ls3Var.setProgress(1.0f);
                                                        }
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var2 = zabVar32.n;
                                                    if (yy1Var2 != null) {
                                                        yy1Var2.a(Boolean.valueOf(z));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        yw6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        yw6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        ls3 ls3Var2 = bbbVar22.e0;
                                                        if (ls3Var2 != null) {
                                                            ls3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var22 = zabVar32.n;
                                                    if (yy1Var22 != null) {
                                                        yy1Var22.a(Boolean.valueOf(z3));
                                                        zabVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        yw6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!yw6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            yw6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        ls3 ls3Var3 = bbbVar22.e0;
                                                        if (ls3Var3 != null) {
                                                            ls3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        ul.f3(new Runnable() { // from class: vab
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zab zabVar42 = zabVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bbb bbbVar32 = bbbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        yt7 f = yt7.f(uic.t0);
                                                                        TLRPC.Document document = zabVar42.f.document;
                                                                        String str = zabVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(yt7.v3, bool, tLObject32, document, str, bool);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        yt7.f(uic.t0).m(yt7.v3, Boolean.FALSE, tLObject32, zabVar42.f.document, zabVar42.l, Boolean.TRUE);
                                                                        bbbVar32.i();
                                                                        break;
                                                                    default:
                                                                        yt7 f2 = yt7.f(uic.t0);
                                                                        TLRPC.Document document2 = zabVar42.f.document;
                                                                        String str2 = zabVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(yt7.v3, bool2, tLObject32, document2, str2, bool2);
                                                                        bbbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bbbVar22.n(tL_error2);
                                                        bbbVar22.i();
                                                    }
                                                    yy1 yy1Var3 = zabVar32.n;
                                                    if (yy1Var3 != null) {
                                                        yy1Var3.a(Boolean.valueOf(z2));
                                                        zabVar32.n = null;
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
            vea.B(i).t0(zabVar.f.document, null, zabVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            ls3 ls3Var = this.e0;
            if (ls3Var != null) {
                ls3Var.setProgress(1.0f);
            }
            ul.f3(new ej7(this, i, (byte) 24), 450L);
            yy1 yy1Var2 = zabVar.n;
            if (yy1Var2 != null) {
                yy1Var2.a(Boolean.TRUE);
                zabVar.n = null;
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
                yab[] yabVarArr = this.I;
                if (i >= yabVarArr.length) {
                    break;
                }
                yab yabVar = yabVarArr[i];
                if (yabVar != null) {
                    yabVar.h();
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
        zab zabVar = this.a0;
        if (zabVar != null) {
            if (!zabVar.o) {
                zabVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zab zabVar;
        if (i == yt7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            zab zabVar2 = this.a0;
            if (zabVar2 == null || !str.equalsIgnoreCase(zabVar2.b)) {
                return;
            }
            zab zabVar3 = this.a0;
            zabVar3.g = inputFile;
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = zabVar3.g;
            if (zabVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = zabVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(uic.t0).sendRequest(tL_messages_uploadMedia, new xza(this, zabVar3, (byte) 5), 2);
            return;
        }
        if (i == yt7.Y1) {
            String str2 = (String) objArr[0];
            zab zabVar4 = this.a0;
            if (zabVar4 == null || !str2.equalsIgnoreCase(zabVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                zab zabVar5 = this.a0;
                zabVar5.u = Utilities.i(longValue / longValue2, 1.0f, zabVar5.u);
                ls3 ls3Var = this.e0;
                if (ls3Var != null) {
                    ls3Var.setProgress(this.a0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.X1) {
            String str3 = (String) objArr[0];
            zab zabVar6 = this.a0;
            if (zabVar6 == null || !str3.equalsIgnoreCase(zabVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == yt7.c2) {
            zab zabVar7 = this.a0;
            if (zabVar7 == null || objArr[0] != zabVar7.r) {
                return;
            }
            df4.H(uic.t0).j0(false, 67108864, this.a0.b, true);
            return;
        }
        if (i != yt7.d2) {
            if (i == yt7.e2 && (zabVar = this.a0) != null && objArr[0] == zabVar.r) {
                i();
                return;
            }
            return;
        }
        zab zabVar8 = this.a0;
        if (zabVar8 == null || objArr[0] != zabVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.a0.r.r0.X = true;
        df4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
        zab zabVar9 = this.a0;
        zabVar9.t = Math.max(zabVar9.t, floatValue);
        ls3 ls3Var2 = this.e0;
        if (ls3Var2 != null) {
            ls3Var2.setProgress(this.a0.b());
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
            yab j = j(this.o0, y);
            int i = 0;
            while (true) {
                yab[] yabVarArr = this.I;
                if (i >= yabVarArr.length) {
                    break;
                }
                if (yabVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.I[i].b) {
                    ul.Y3(this);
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
        yab yabVar = this.F;
        if (yabVar != null) {
            this.L = bitmap;
            if (yabVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                yab yabVar2 = this.F;
                if (yabVar2.c == 0) {
                    canvas.drawBitmap(yabVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                yab yabVar3 = this.F;
                matrix.postRotate(yabVar3.c, yabVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(n63.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        yab yabVar;
        if (!this.M || (yabVar = this.F) == null) {
            return null;
        }
        return yabVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public avb getThanosEffect() {
        if (!avb.c()) {
            return null;
        }
        if (this.T == null) {
            avb avbVar = new avb(getContext(), new sab(this, (byte) 0));
            this.T = avbVar;
            addView(avbVar, n0f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        zm zmVar = this.c;
        zmVar.a = viewGroup;
        boolean z3 = this.j0;
        if (z3 || zmVar.c > 0.0f) {
            float d = viewGroup == null ? 1.0f : zmVar.d(z3 && !z2);
            yab[] yabVarArr = this.I;
            if (yabVarArr != null) {
                for (yab yabVar : yabVarArr) {
                    if (yabVar != null && yabVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            yabVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        ls3 ls3Var = this.e0;
        if (ls3Var != null) {
            ls3Var.a();
            this.e0 = null;
        }
    }

    public final yab j(float f, float f2) {
        int width;
        int height;
        if (this.J == null) {
            return null;
        }
        int i = 0;
        while (true) {
            yab[] yabVarArr = this.I;
            if (i >= yabVarArr.length) {
                return null;
            }
            yab yabVar = yabVarArr[i];
            if (yabVar != null) {
                int i2 = (yabVar.c / 90) % 2;
                Bitmap bitmap = this.J;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.J.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.J.getHeight();
                }
                RectF rectF = ul.P;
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
                    return yabVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        yab[] yabVarArr = this.I;
        if (yabVarArr != null) {
            for (yab yabVar : yabVarArr) {
                if (yabVar != null && (bitmap = yabVar.e) != null) {
                    bitmap.recycle();
                    yabVar.e = null;
                    Bitmap bitmap2 = yabVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        yabVar.g = null;
                    }
                    d(yabVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ug8 ug8Var) {
        kn7 kn7Var;
        int i4 = i2 <= 0 ? ul.q.x : i2;
        int i5 = i3 <= 0 ? ul.q.y : i3;
        this.U = i4;
        this.V = i5;
        if (this.E || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.J = bitmap;
        this.K = i;
        this.d0 = null;
        m71 m71Var = new m71((Object) this, i, (Object) ug8Var, (byte) 6);
        this.y = true;
        n10 n10Var = new n10();
        n10Var.b = true;
        n10Var.c = true;
        o0e a = e8f.a(new vlb(n10Var));
        if (k54.l(getContext()).h()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.J;
            abb abbVar = new abb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            abbVar.e = min;
            abbVar.d = min;
            abbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(abbVar.a).drawRect(0.0f, 0.0f, abbVar.d, abbVar.e, svb.Fm);
            abbVar.b = (bitmap2.getWidth() - abbVar.d) / 2;
            abbVar.c = (bitmap2.getHeight() - abbVar.e) / 2;
            arrayList.add(abbVar);
            m71Var.a(arrayList);
            return;
        }
        su5 a2 = su5.a(i, bitmap);
        a.c(a2).addOnSuccessListener(new rqa(m71Var, (byte) 12)).addOnFailureListener(new sg(this, bitmap, i, ug8Var, m71Var));
        if (this.d0 == null) {
            uq5 uq5Var = uq5.b;
            r4f.i(uq5Var, "options cannot be null");
            synchronized (kn7.class) {
                kn7Var = (kn7) gl7.c().a(kn7.class);
            }
            v39 v39Var = (v39) kn7Var.a.get(uq5.class);
            r4f.h(v39Var);
            n0e n0eVar = (n0e) v39Var.get();
            n0eVar.getClass();
            dhf dhfVar = n0eVar.c;
            wp wpVar = new wp();
            wpVar.c = v5f.b;
            pvb.c(1, new je1(dhfVar, new jy(wpVar, 1), g6f.c, dhfVar.b(), (byte) 4));
            new tq5((hn6) n0eVar.a.c(uq5Var), (Executor) n0eVar.b.a.get(), new eb4("vision.ica", 1L)).c(a2).addOnSuccessListener(new rqa(this, (byte) 13)).addOnFailureListener(new dma((byte) 15));
        }
        ArrayList arrayList2 = yw6.d0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            yx3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new h41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.a).b(this, yt7.W1);
        yt7.f(this.a).b(this, yt7.Y1);
        yt7.f(this.a).b(this, yt7.X1);
        yt7.f(this.a).b(this, yt7.e2);
        yt7.f(this.a).b(this, yt7.c2);
        yt7.f(this.a).b(this, yt7.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            yt7.f(i).n(this, yt7.W1);
            yt7.f(this.a).n(this, yt7.Y1);
            yt7.f(this.a).n(this, yt7.X1);
            yt7.f(this.a).n(this, yt7.e2);
            yt7.f(this.a).n(this, yt7.c2);
            yt7.f(this.a).n(this, yt7.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = ul.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = ul.P;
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
        rectF.inset(ul.M(-1.0f), ul.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + ul.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ul.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final lmc lmcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final yy1 yy1Var, final c cVar) {
        ul.f3(new Runnable() { // from class: wab
            @Override // java.lang.Runnable
            public final void run() {
                zab zabVar;
                bbb bbbVar = bbb.this;
                yy1 yy1Var2 = yy1Var;
                boolean z2 = yy1Var2 == null || (zabVar = bbbVar.a0) == null || !zabVar.o;
                if (z2) {
                    zab zabVar2 = bbbVar.a0;
                    if (zabVar2 != null) {
                        zabVar2.a();
                    }
                    zab zabVar3 = new zab();
                    zabVar3.p = new ArrayList();
                    zabVar3.q = new ArrayList();
                    zabVar3.t = 0.0f;
                    zabVar3.u = 0.0f;
                    bbbVar.a0 = zabVar3;
                }
                zab zabVar4 = bbbVar.a0;
                zabVar4.c = str2;
                String str4 = str;
                zabVar4.b = str4;
                zabVar4.a = str4;
                zabVar4.d = charSequence;
                zabVar4.h = z;
                zabVar4.i = j;
                zabVar4.j = stickerSet;
                zabVar4.k = document;
                lmc lmcVar2 = lmcVar;
                zabVar4.s = lmcVar2;
                zabVar4.l = str3;
                zabVar4.n = yy1Var2;
                zabVar4.m = cVar;
                ArrayList arrayList = zabVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    zabVar4.p.add(new File(zabVar4.b));
                }
                if (!TextUtils.isEmpty(zabVar4.a) && !TextUtils.equals(zabVar4.a, zabVar4.b)) {
                    arrayList.add(new File(zabVar4.a));
                }
                if (!TextUtils.isEmpty(zabVar4.l)) {
                    arrayList.add(new File(zabVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        zab zabVar5 = bbbVar.a0;
                        zabVar5.e = yw6.c0(document3, zabVar5.c);
                        bbbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = bbbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        bbbVar.b();
                    } else if (lmcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        zab zabVar6 = bbbVar.a0;
                        String absolutePath = ufb.w(uic.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        zabVar6.b = absolutePath;
                        bbbVar.a0.r = new k97(uic.t0, tL_message, null, false, false);
                        bbbVar.a0.r.r0 = lmcVar2;
                        MediaController.z().j0(bbbVar.a0.r, false, false, false);
                    } else {
                        df4.H(bbbVar.a).j0(false, 67108864, str4, true);
                    }
                } else {
                    bbbVar.b();
                }
                if (yy1Var2 == null) {
                    ls3 ls3Var = bbbVar.e0;
                    if (ls3Var == null) {
                        ls3Var = new ls3(bbbVar.getContext(), fg6.M0(2131746596, null));
                        bbbVar.e0 = ls3Var;
                    }
                    ls3Var.setOnCancelListener(new sab(bbbVar, (byte) 1));
                    if (bbbVar.e0.getParent() == null) {
                        bbbVar.addView(bbbVar.e0, n0f.e(-1, -1, 17));
                    }
                    ls3 ls3Var2 = bbbVar.e0;
                    ls3Var2.F = true;
                    ls3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = yt7.d2;
            int i4 = yt7.c2;
            int i5 = yt7.e2;
            int i6 = yt7.X1;
            int i7 = yt7.Y1;
            int i8 = yt7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                yt7.f(this.a).n(this, i8);
                yt7.f(this.a).n(this, i7);
                yt7.f(this.a).n(this, i6);
                yt7.f(this.a).n(this, i5);
                yt7.f(this.a).n(this, i4);
                yt7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            yt7.f(this.a).b(this, i8);
            yt7.f(this.a).b(this, i7);
            yt7.f(this.a).b(this, i6);
            yt7.f(this.a).b(this, i5);
            yt7.f(this.a).b(this, i4);
            yt7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.j0 != z) {
            this.j0 = z;
            this.i0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : ul.M(-18.0f)).setInterpolator(n63.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ul.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(lab labVar) {
        this.c0 = labVar;
    }
}
