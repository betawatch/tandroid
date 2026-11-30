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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a6b extends FrameLayout implements ap7 {
    public volatile boolean E;
    public x5b F;
    public float G;
    public boolean H;
    public x5b[] I;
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
    public xpb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public y5b a0;
    public final lm b;
    public final kqb b0;
    public final lm c;
    public k5b c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public oq3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final dz7 i0;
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

    public a6b(ContextThemeWrapper contextThemeWrapper, kqb kqbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        t43 t43Var = t43.h;
        this.b = new lm(0.0f, (View) null, 0L, 420L, t43Var);
        this.c = new lm(0.0f, (View) null, 0L, 420L, t43Var);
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
        this.b0 = kqbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(5.0f), gl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(gl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(ep7.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, que.e(-2, -2, 17));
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
        dz7 dz7Var = new dz7(contextThemeWrapper);
        this.i0 = dz7Var;
        dz7Var.setAlpha(0.0f);
        dz7Var.setTranslationX(-gl.M(18.0f));
        dz7Var.b(0.33f, 10.0f);
        dz7Var.setBrushWeight(this.G);
        dz7Var.setValueOverride(new us8(this, (byte) 18));
        dz7Var.setTranslationX(-gl.M(18.0f));
        dz7Var.setAlpha(0.0f);
        addView(dz7Var, que.c(-1.0f, -1));
    }

    public static void d(x5b x5bVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = x5bVar.e().getWidth();
        int height = x5bVar.e().getHeight();
        float max = Math.max(width, height) / (kha.o() == 2 ? 512.0f : 384.0f);
        if ((x5bVar.c / 90) % 2 != 0) {
            width = x5bVar.e().getHeight();
            height = x5bVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (x5bVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(x5bVar.c, x5bVar.e().getWidth() / 2.0f, x5bVar.d.getHeight() / 2.0f);
            if ((x5bVar.c / 90) % 2 != 0) {
                float height2 = (x5bVar.e().getHeight() - x5bVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(x5bVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(x5bVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        w5b w5bVar = null;
        w5b w5bVar2 = null;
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
                    w5bVar2 = new w5b(min, width3, width2);
                }
                if (w5bVar == null && z3 && iArr[i6] != 0) {
                    w5bVar = new w5b(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    w5bVar2 = new w5b(min, width3, width2);
                }
                if (w5bVar != null) {
                    arrayList.add(w5bVar);
                }
                if (w5bVar2 != null) {
                    arrayList2.add(w5bVar2);
                }
                w5bVar = null;
                w5bVar2 = null;
            }
            if (z5 && z) {
                w5bVar = new w5b(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        w5b w5bVar3 = null;
        w5b w5bVar4 = null;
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
                    w5bVar4 = new w5b(min, height4, height5);
                }
                if (w5bVar3 == null && z8 && iArr[width5] != 0) {
                    w5bVar3 = new w5b(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    w5bVar4 = new w5b(min, height4, height5);
                }
                if (w5bVar3 != null) {
                    arrayList3.add(w5bVar3);
                }
                if (w5bVar4 != null) {
                    arrayList4.add(w5bVar4);
                }
                w5bVar3 = null;
                w5bVar4 = null;
            }
            if (z10 && z6) {
                w5bVar3 = new w5b(min, height4, height5);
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
            w5b w5bVar5 = (w5b) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) w5bVar5).x, ((Point) w5bVar5).y);
            } else {
                path4.lineTo(((Point) w5bVar5).x, ((Point) w5bVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = x5bVar.l;
                path.reset();
                path2 = x5bVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                x5bVar.j = f8 * min2;
                x5bVar.k = f11 * min2;
                path3 = x5bVar.l;
                path3.offset((-x5bVar.j) / f9, (-x5bVar.k) / f9);
                x5bVar.f();
                return;
            }
            w5b w5bVar6 = (w5b) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) w5bVar6).x, ((Point) w5bVar6).y);
            } else {
                path5.lineTo(((Point) w5bVar6).x, ((Point) w5bVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((w5b) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            w5b w5bVar = (w5b) arrayList.get(i - 1);
            w5b w5bVar2 = (w5b) arrayList.get(i);
            i++;
            w5b w5bVar3 = (w5b) arrayList.get(i);
            int i2 = ((Point) w5bVar2).x;
            int i3 = ((Point) w5bVar).x;
            int i4 = ((Point) w5bVar3).y;
            int i5 = ((Point) w5bVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) w5bVar3).x - i3) * (((Point) w5bVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(w5bVar2);
            }
        }
        arrayList2.add((w5b) b00.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final y5b y5bVar = this.a0;
        if (y5bVar != null) {
            final int i = pdc.t0;
            final byte b = 1;
            y5bVar.o = true;
            if (y5bVar.m != null) {
                i();
                y5bVar.m.a(y5bVar.b, y5bVar.e.document);
                gl.e3(new bva((byte) 3), 250L);
                return;
            }
            final byte b2 = 0;
            if (y5bVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = ot6.c0(y5bVar.k, y5bVar.c).document;
                tL_stickers_replaceSticker.new_sticker = y5bVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) { // from class: s5b
                    public final /* synthetic */ a6b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final a6b a6bVar = this.b;
                                final int i2 = i;
                                final y5b y5bVar2 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar3 = y5bVar2;
                                        int i3 = i2;
                                        final a6b a6bVar2 = a6bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar2.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            y5b y5bVar4 = y5bVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            a6b a6bVar3 = a6bVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject3, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject3, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject3, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar2.n(tL_error2);
                                                    a6bVar2.i();
                                                }
                                                ux1 ux1Var = y5bVar3.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar2.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar4 = y5bVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar3 = a6bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar2.n(tL_error2);
                                                    a6bVar2.i();
                                                }
                                                ux1 ux1Var2 = y5bVar3.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar2.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar4 = y5bVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar3 = a6bVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar2.n(tL_error2);
                                                    a6bVar2.i();
                                                }
                                                ux1 ux1Var3 = y5bVar3.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final a6b a6bVar2 = this.b;
                                final int i3 = i;
                                final y5b y5bVar3 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar32 = y5bVar3;
                                        int i32 = i3;
                                        final a6b a6bVar22 = a6bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar22.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            y5b y5bVar4 = y5bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            a6b a6bVar3 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var = y5bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar22.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar4 = y5bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar3 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var2 = y5bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar22.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar4 = y5bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar3 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar4.f.document;
                                                                    String str = y5bVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar3.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar4.f.document, y5bVar4.l, Boolean.TRUE);
                                                                    a6bVar3.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar4.f.document;
                                                                    String str2 = y5bVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var3 = y5bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final a6b a6bVar3 = this.b;
                                final int i4 = i;
                                final y5b y5bVar4 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar32 = y5bVar4;
                                        int i32 = i4;
                                        final a6b a6bVar22 = a6bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar22.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var = y5bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar22.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var2 = y5bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar22.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var3 = y5bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar32.n = null;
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
            if (y5bVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = y5bVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(y5bVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) { // from class: s5b
                    public final /* synthetic */ a6b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final a6b a6bVar = this.b;
                                final int i2 = i;
                                final y5b y5bVar2 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar32 = y5bVar2;
                                        int i32 = i2;
                                        final a6b a6bVar22 = a6bVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar22.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var = y5bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar22.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var2 = y5bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar22.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var3 = y5bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final a6b a6bVar2 = this.b;
                                final int i3 = i;
                                final y5b y5bVar3 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar32 = y5bVar3;
                                        int i32 = i3;
                                        final a6b a6bVar22 = a6bVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar22.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var = y5bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar22.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var2 = y5bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar22.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var3 = y5bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final a6b a6bVar3 = this.b;
                                final int i4 = i;
                                final y5b y5bVar4 = y5bVar;
                                gl.d3(new Runnable() { // from class: t5b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final y5b y5bVar32 = y5bVar4;
                                        int i32 = i4;
                                        final a6b a6bVar22 = a6bVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var = a6bVar22.e0;
                                                    if (oq3Var != null) {
                                                        oq3Var.setProgress(1.0f);
                                                    }
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var = y5bVar32.n;
                                                if (ux1Var != null) {
                                                    ux1Var.a(Boolean.valueOf(z));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    oq3 oq3Var2 = a6bVar22.e0;
                                                    if (oq3Var2 != null) {
                                                        oq3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var2 = y5bVar32.n;
                                                if (ux1Var2 != null) {
                                                    ux1Var2.a(Boolean.valueOf(z3));
                                                    y5bVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    oq3 oq3Var3 = a6bVar22.e0;
                                                    if (oq3Var3 != null) {
                                                        oq3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    gl.e3(new Runnable() { // from class: u5b
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            y5b y5bVar42 = y5bVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            a6b a6bVar32 = a6bVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    ep7 f = ep7.f(pdc.t0);
                                                                    TLRPC.Document document = y5bVar42.f.document;
                                                                    String str = y5bVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                    a6bVar32.i();
                                                                    break;
                                                                case 1:
                                                                    ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                    a6bVar32.i();
                                                                    break;
                                                                default:
                                                                    ep7 f2 = ep7.f(pdc.t0);
                                                                    TLRPC.Document document2 = y5bVar42.f.document;
                                                                    String str2 = y5bVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                    a6bVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    a6bVar22.n(tL_error2);
                                                    a6bVar22.i();
                                                }
                                                ux1 ux1Var3 = y5bVar32.n;
                                                if (ux1Var3 != null) {
                                                    ux1Var3.a(Boolean.valueOf(z2));
                                                    y5bVar32.n = null;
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
            byte b3 = 20;
            if (y5bVar.h) {
                i();
                ep7.f(i).m(ep7.u3, Boolean.FALSE);
                gl.e3(new epa(y5bVar, b3), 350L);
                ux1 ux1Var = y5bVar.n;
                if (ux1Var != null) {
                    ux1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (y5bVar.i == 0) {
                if (y5bVar.j != null) {
                    TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                    tL_stickers_addStickerToSet.stickerset = ot6.b0(y5bVar.j);
                    tL_stickers_addStickerToSet.sticker = y5bVar.e;
                    final byte b4 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) { // from class: s5b
                        public final /* synthetic */ a6b b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b4) {
                                case 0:
                                    final byte b32 = 0;
                                    final a6b a6bVar = this.b;
                                    final int i2 = i;
                                    final y5b y5bVar2 = y5bVar;
                                    gl.d3(new Runnable() { // from class: t5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final y5b y5bVar32 = y5bVar2;
                                            int i32 = i2;
                                            final a6b a6bVar22 = a6bVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var = a6bVar22.e0;
                                                        if (oq3Var != null) {
                                                            oq3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var2 = y5bVar32.n;
                                                    if (ux1Var2 != null) {
                                                        ux1Var2.a(Boolean.valueOf(z));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        oq3 oq3Var2 = a6bVar22.e0;
                                                        if (oq3Var2 != null) {
                                                            oq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var22 = y5bVar32.n;
                                                    if (ux1Var22 != null) {
                                                        ux1Var22.a(Boolean.valueOf(z3));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var3 = a6bVar22.e0;
                                                        if (oq3Var3 != null) {
                                                            oq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var3 = y5bVar32.n;
                                                    if (ux1Var3 != null) {
                                                        ux1Var3.a(Boolean.valueOf(z2));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b42 = 1;
                                    final a6b a6bVar2 = this.b;
                                    final int i3 = i;
                                    final y5b y5bVar3 = y5bVar;
                                    gl.d3(new Runnable() { // from class: t5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b422 = b42;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final y5b y5bVar32 = y5bVar3;
                                            int i32 = i3;
                                            final a6b a6bVar22 = a6bVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b422) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var = a6bVar22.e0;
                                                        if (oq3Var != null) {
                                                            oq3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var2 = y5bVar32.n;
                                                    if (ux1Var2 != null) {
                                                        ux1Var2.a(Boolean.valueOf(z));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        oq3 oq3Var2 = a6bVar22.e0;
                                                        if (oq3Var2 != null) {
                                                            oq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var22 = y5bVar32.n;
                                                    if (ux1Var22 != null) {
                                                        ux1Var22.a(Boolean.valueOf(z3));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var3 = a6bVar22.e0;
                                                        if (oq3Var3 != null) {
                                                            oq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var3 = y5bVar32.n;
                                                    if (ux1Var3 != null) {
                                                        ux1Var3.a(Boolean.valueOf(z2));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final a6b a6bVar3 = this.b;
                                    final int i4 = i;
                                    final y5b y5bVar4 = y5bVar;
                                    gl.d3(new Runnable() { // from class: t5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b422 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final y5b y5bVar32 = y5bVar4;
                                            int i32 = i4;
                                            final a6b a6bVar22 = a6bVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b422) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var = a6bVar22.e0;
                                                        if (oq3Var != null) {
                                                            oq3Var.setProgress(1.0f);
                                                        }
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var2 = y5bVar32.n;
                                                    if (ux1Var2 != null) {
                                                        ux1Var2.a(Boolean.valueOf(z));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        ot6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        ot6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                        oq3 oq3Var2 = a6bVar22.e0;
                                                        if (oq3Var2 != null) {
                                                            oq3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var22 = y5bVar32.n;
                                                    if (ux1Var22 != null) {
                                                        ux1Var22.a(Boolean.valueOf(z3));
                                                        y5bVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        ot6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                        if (!ot6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                            ot6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        oq3 oq3Var3 = a6bVar22.e0;
                                                        if (oq3Var3 != null) {
                                                            oq3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        gl.e3(new Runnable() { // from class: u5b
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                y5b y5bVar42 = y5bVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                a6b a6bVar32 = a6bVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ep7 f = ep7.f(pdc.t0);
                                                                        TLRPC.Document document = y5bVar42.f.document;
                                                                        String str = y5bVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(ep7.u3, bool, tLObject32, document, str, bool);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        ep7.f(pdc.t0).m(ep7.u3, Boolean.FALSE, tLObject32, y5bVar42.f.document, y5bVar42.l, Boolean.TRUE);
                                                                        a6bVar32.i();
                                                                        break;
                                                                    default:
                                                                        ep7 f2 = ep7.f(pdc.t0);
                                                                        TLRPC.Document document2 = y5bVar42.f.document;
                                                                        String str2 = y5bVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(ep7.u3, bool2, tLObject32, document2, str2, bool2);
                                                                        a6bVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        a6bVar22.n(tL_error2);
                                                        a6bVar22.i();
                                                    }
                                                    ux1 ux1Var3 = y5bVar32.n;
                                                    if (ux1Var3 != null) {
                                                        ux1Var3.a(Boolean.valueOf(z2));
                                                        y5bVar32.n = null;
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
            eaa.B(i).t0(y5bVar.f.document, null, y5bVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            oq3 oq3Var = this.e0;
            if (oq3Var != null) {
                oq3Var.setProgress(1.0f);
            }
            gl.e3(new vf7(this, i, (byte) 20), 450L);
            ux1 ux1Var2 = y5bVar.n;
            if (ux1Var2 != null) {
                ux1Var2.a(Boolean.TRUE);
                y5bVar.n = null;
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
                x5b[] x5bVarArr = this.I;
                if (i >= x5bVarArr.length) {
                    break;
                }
                x5b x5bVar = x5bVarArr[i];
                if (x5bVar != null) {
                    x5bVar.h();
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
        y5b y5bVar = this.a0;
        if (y5bVar != null) {
            if (!y5bVar.o) {
                y5bVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y5b y5bVar;
        if (i == ep7.U1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            y5b y5bVar2 = this.a0;
            if (y5bVar2 == null || !str.equalsIgnoreCase(y5bVar2.b)) {
                return;
            }
            y5b y5bVar3 = this.a0;
            y5bVar3.g = inputFile;
            TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
            tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = y5bVar3.g;
            if (y5bVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = y5bVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_messages_uploadMedia, new tua(this, y5bVar3, (byte) 5), 2);
            return;
        }
        if (i == ep7.W1) {
            String str2 = (String) objArr[0];
            y5b y5bVar4 = this.a0;
            if (y5bVar4 == null || !str2.equalsIgnoreCase(y5bVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                y5b y5bVar5 = this.a0;
                y5bVar5.u = Utilities.i(longValue / longValue2, 1.0f, y5bVar5.u);
                oq3 oq3Var = this.e0;
                if (oq3Var != null) {
                    oq3Var.setProgress(this.a0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.V1) {
            String str3 = (String) objArr[0];
            y5b y5bVar6 = this.a0;
            if (y5bVar6 == null || !str3.equalsIgnoreCase(y5bVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == ep7.a2) {
            y5b y5bVar7 = this.a0;
            if (y5bVar7 == null || objArr[0] != y5bVar7.r) {
                return;
            }
            tc4.H(pdc.t0).i0(false, 67108864, this.a0.b, true);
            return;
        }
        if (i != ep7.b2) {
            if (i == ep7.c2 && (y5bVar = this.a0) != null && objArr[0] == y5bVar.r) {
                i();
                return;
            }
            return;
        }
        y5b y5bVar8 = this.a0;
        if (y5bVar8 == null || objArr[0] != y5bVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.a0.r.r0.X = true;
        tc4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
        y5b y5bVar9 = this.a0;
        y5bVar9.t = Math.max(y5bVar9.t, floatValue);
        oq3 oq3Var2 = this.e0;
        if (oq3Var2 != null) {
            oq3Var2.setProgress(this.a0.b());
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
            x5b j = j(this.o0, y);
            int i = 0;
            while (true) {
                x5b[] x5bVarArr = this.I;
                if (i >= x5bVarArr.length) {
                    break;
                }
                if (x5bVarArr[i] == j && motionEvent.getAction() != 3) {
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
        x5b x5bVar = this.F;
        if (x5bVar != null) {
            this.L = bitmap;
            if (x5bVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                x5b x5bVar2 = this.F;
                if (x5bVar2.c == 0) {
                    canvas.drawBitmap(x5bVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                x5b x5bVar3 = this.F;
                matrix.postRotate(x5bVar3.c, x5bVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(t43.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        x5b x5bVar;
        if (!this.M || (x5bVar = this.F) == null) {
            return null;
        }
        return x5bVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public xpb getThanosEffect() {
        if (!xpb.c()) {
            return null;
        }
        if (this.T == null) {
            xpb xpbVar = new xpb(getContext(), new r5b(this, (byte) 0));
            this.T = xpbVar;
            addView(xpbVar, que.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        lm lmVar = this.c;
        lmVar.a = viewGroup;
        boolean z3 = this.j0;
        if (z3 || lmVar.c > 0.0f) {
            float d = viewGroup == null ? 1.0f : lmVar.d(z3 && !z2);
            x5b[] x5bVarArr = this.I;
            if (x5bVarArr != null) {
                for (x5b x5bVar : x5bVarArr) {
                    if (x5bVar != null && x5bVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            x5bVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        oq3 oq3Var = this.e0;
        if (oq3Var != null) {
            oq3Var.a();
            this.e0 = null;
        }
    }

    public final x5b j(float f, float f2) {
        int width;
        int height;
        if (this.J == null) {
            return null;
        }
        int i = 0;
        while (true) {
            x5b[] x5bVarArr = this.I;
            if (i >= x5bVarArr.length) {
                return null;
            }
            x5b x5bVar = x5bVarArr[i];
            if (x5bVar != null) {
                int i2 = (x5bVar.c / 90) % 2;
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
                    return x5bVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        x5b[] x5bVarArr = this.I;
        if (x5bVarArr != null) {
            for (x5b x5bVar : x5bVarArr) {
                if (x5bVar != null && (bitmap = x5bVar.e) != null) {
                    bitmap.recycle();
                    x5bVar.e = null;
                    Bitmap bitmap2 = x5bVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        x5bVar.g = null;
                    }
                    d(x5bVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, ec8 ec8Var) {
        bk7 bk7Var;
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
        j61 j61Var = new j61((Object) this, i, (Object) ec8Var, (byte) 5);
        this.y = true;
        j00 j00Var = new j00();
        j00Var.b = true;
        j00Var.c = true;
        yud a = k2f.a(new ugb(j00Var));
        if (l34.l(getContext()).h()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.J;
            z5b z5bVar = new z5b();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            z5bVar.e = min;
            z5bVar.d = min;
            z5bVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(z5bVar.a).drawRect(0.0f, 0.0f, z5bVar.d, z5bVar.e, pqb.Hm);
            z5bVar.b = (bitmap2.getWidth() - z5bVar.d) / 2;
            z5bVar.c = (bitmap2.getHeight() - z5bVar.e) / 2;
            arrayList.add(z5bVar);
            j61Var.a(arrayList);
            return;
        }
        ir5 a2 = ir5.a(i, bitmap);
        a.c(a2).addOnSuccessListener(new qia(j61Var, (byte) 13)).addOnFailureListener(new dg(this, bitmap, i, ec8Var, j61Var));
        if (this.d0 == null) {
            kn5 kn5Var = kn5.b;
            vye.i(kn5Var, "options cannot be null");
            synchronized (bk7.class) {
                bk7Var = (bk7) rh7.c().a(bk7.class);
            }
            bz8 bz8Var = (bz8) bk7Var.a.get(kn5.class);
            vye.h(bz8Var);
            xud xudVar = (xud) bz8Var.get();
            xudVar.getClass();
            nbf nbfVar = xudVar.c;
            ep epVar = new ep();
            epVar.c = h0f.b;
            mqb.c(1, new fd1(nbfVar, new qx(epVar, 1), s0f.c, nbfVar.b(), (byte) 3));
            new jn5((vj6) xudVar.a.c(kn5Var), (Executor) xudVar.b.a.get(), new j94("vision.ica", 1L)).c(a2).addOnSuccessListener(new qia(this, (byte) 14)).addOnFailureListener(new p0b((byte) 1));
        }
        ArrayList arrayList2 = ot6.d0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            yv3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new e31((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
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
        ep7.f(this.a).b(this, ep7.U1);
        ep7.f(this.a).b(this, ep7.W1);
        ep7.f(this.a).b(this, ep7.V1);
        ep7.f(this.a).b(this, ep7.c2);
        ep7.f(this.a).b(this, ep7.a2);
        ep7.f(this.a).b(this, ep7.b2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            ep7.f(i).n(this, ep7.U1);
            ep7.f(this.a).n(this, ep7.W1);
            ep7.f(this.a).n(this, ep7.V1);
            ep7.f(this.a).n(this, ep7.c2);
            ep7.f(this.a).n(this, ep7.a2);
            ep7.f(this.a).n(this, ep7.b2);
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

    public final void p(final String str, final fhc fhcVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ux1 ux1Var, final c cVar) {
        gl.e3(new Runnable() { // from class: v5b
            @Override // java.lang.Runnable
            public final void run() {
                y5b y5bVar;
                a6b a6bVar = a6b.this;
                ux1 ux1Var2 = ux1Var;
                boolean z2 = ux1Var2 == null || (y5bVar = a6bVar.a0) == null || !y5bVar.o;
                if (z2) {
                    y5b y5bVar2 = a6bVar.a0;
                    if (y5bVar2 != null) {
                        y5bVar2.a();
                    }
                    y5b y5bVar3 = new y5b();
                    y5bVar3.p = new ArrayList();
                    y5bVar3.q = new ArrayList();
                    y5bVar3.t = 0.0f;
                    y5bVar3.u = 0.0f;
                    a6bVar.a0 = y5bVar3;
                }
                y5b y5bVar4 = a6bVar.a0;
                y5bVar4.c = str2;
                String str4 = str;
                y5bVar4.b = str4;
                y5bVar4.a = str4;
                y5bVar4.d = charSequence;
                y5bVar4.h = z;
                y5bVar4.i = j;
                y5bVar4.j = stickerSet;
                y5bVar4.k = document;
                fhc fhcVar2 = fhcVar;
                y5bVar4.s = fhcVar2;
                y5bVar4.l = str3;
                y5bVar4.n = ux1Var2;
                y5bVar4.m = cVar;
                ArrayList arrayList = y5bVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    y5bVar4.p.add(new File(y5bVar4.b));
                }
                if (!TextUtils.isEmpty(y5bVar4.a) && !TextUtils.equals(y5bVar4.a, y5bVar4.b)) {
                    arrayList.add(new File(y5bVar4.a));
                }
                if (!TextUtils.isEmpty(y5bVar4.l)) {
                    arrayList.add(new File(y5bVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        y5b y5bVar5 = a6bVar.a0;
                        y5bVar5.e = ot6.c0(document3, y5bVar5.c);
                        a6bVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = a6bVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        a6bVar.b();
                    } else if (fhcVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        y5b y5bVar6 = a6bVar.a0;
                        String absolutePath = rab.w(pdc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        y5bVar6.b = absolutePath;
                        a6bVar.a0.r = new y57(pdc.t0, tL_message, null, false, false);
                        a6bVar.a0.r.r0 = fhcVar2;
                        MediaController.z().k0(a6bVar.a0.r, false, false, false);
                    } else {
                        tc4.H(a6bVar.a).i0(false, 67108864, str4, true);
                    }
                } else {
                    a6bVar.b();
                }
                if (ux1Var2 == null) {
                    oq3 oq3Var = a6bVar.e0;
                    if (oq3Var == null) {
                        oq3Var = new oq3(a6bVar.getContext(), sc6.M0(2131746640, null));
                        a6bVar.e0 = oq3Var;
                    }
                    oq3Var.setOnCancelListener(new r5b(a6bVar, (byte) 1));
                    if (a6bVar.e0.getParent() == null) {
                        a6bVar.addView(a6bVar.e0, que.e(-1, -1, 17));
                    }
                    oq3 oq3Var2 = a6bVar.e0;
                    oq3Var2.F = true;
                    oq3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = ep7.b2;
            int i4 = ep7.a2;
            int i5 = ep7.c2;
            int i6 = ep7.V1;
            int i7 = ep7.W1;
            int i8 = ep7.U1;
            if (i2 >= 0 && isAttachedToWindow()) {
                ep7.f(this.a).n(this, i8);
                ep7.f(this.a).n(this, i7);
                ep7.f(this.a).n(this, i6);
                ep7.f(this.a).n(this, i5);
                ep7.f(this.a).n(this, i4);
                ep7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            ep7.f(this.a).b(this, i8);
            ep7.f(this.a).b(this, i7);
            ep7.f(this.a).b(this, i6);
            ep7.f(this.a).b(this, i5);
            ep7.f(this.a).b(this, i4);
            ep7.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.j0 != z) {
            this.j0 = z;
            this.i0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : gl.M(-18.0f)).setInterpolator(t43.h).setDuration(320L).start();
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

    public void setStickerCutOutBtn(k5b k5bVar) {
        this.c0 = k5bVar;
    }
}
