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
import org.telegram.tlgen.TLMethod_messages_uploadMedia;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
import org.telegram.tlgen.TLMethod_stickers_replaceSticker;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bnb extends FrameLayout implements f38 {
    public volatile boolean H;
    public ymb I;
    public float J;
    public boolean K;
    public ymb[] L;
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
    public t7c W;
    public int a;
    public int a0;
    public final io b;
    public int b0;
    public final io c;
    public boolean c0;
    public final Paint d;
    public zmb d0;
    public final Paint e;
    public final h8c e0;
    public final Paint f;
    public kmb f0;
    public String g0;
    public final Paint h;
    public bx3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final ae8 l0;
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

    public bnb(ContextThemeWrapper contextThemeWrapper, h8c h8cVar) {
        super(contextThemeWrapper);
        this.a = -1;
        m93 m93Var = m93.h;
        this.b = new io(0.0f, (View) null, 0L, 420L, m93Var);
        this.c = new io(0.0f, (View) null, 0L, 420L, m93Var);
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
        this.e0 = h8cVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{cn.M(5.0f), cn.M(10.0f)}, 0.5f));
        paint.setShadowLayer(cn.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(j38.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, mgf.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(cn.M(20.0f)));
        float M = cn.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(cn.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(cn.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(cn.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        ae8 ae8Var = new ae8(contextThemeWrapper);
        this.l0 = ae8Var;
        ae8Var.setAlpha(0.0f);
        ae8Var.setTranslationX(-cn.M(18.0f));
        ae8Var.b(0.33f, 10.0f);
        ae8Var.setBrushWeight(this.J);
        ae8Var.setValueOverride(new dw8(this, (byte) 22));
        ae8Var.setTranslationX(-cn.M(18.0f));
        ae8Var.setAlpha(0.0f);
        addView(ae8Var, mgf.c(-1.0f, -1));
    }

    public static void d(ymb ymbVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = ymbVar.e().getWidth();
        int height = ymbVar.e().getHeight();
        float max = Math.max(width, height) / (yxa.o() == 2 ? 512.0f : 384.0f);
        if ((ymbVar.c / 90) % 2 != 0) {
            width = ymbVar.e().getHeight();
            height = ymbVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (ymbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(ymbVar.c, ymbVar.e().getWidth() / 2.0f, ymbVar.d.getHeight() / 2.0f);
            if ((ymbVar.c / 90) % 2 != 0) {
                float height2 = (ymbVar.e().getHeight() - ymbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(ymbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(ymbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        xmb xmbVar = null;
        xmb xmbVar2 = null;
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
                    xmbVar2 = new xmb(min, width3, width2);
                }
                if (xmbVar == null && z3 && iArr[i6] != 0) {
                    xmbVar = new xmb(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    xmbVar2 = new xmb(min, width3, width2);
                }
                if (xmbVar != null) {
                    arrayList.add(xmbVar);
                }
                if (xmbVar2 != null) {
                    arrayList2.add(xmbVar2);
                }
                xmbVar = null;
                xmbVar2 = null;
            }
            if (z5 && z) {
                xmbVar = new xmb(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        xmb xmbVar3 = null;
        xmb xmbVar4 = null;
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
                    xmbVar4 = new xmb(min, height4, height5);
                }
                if (xmbVar3 == null && z8 && iArr[width5] != 0) {
                    xmbVar3 = new xmb(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    xmbVar4 = new xmb(min, height4, height5);
                }
                if (xmbVar3 != null) {
                    arrayList3.add(xmbVar3);
                }
                if (xmbVar4 != null) {
                    arrayList4.add(xmbVar4);
                }
                xmbVar3 = null;
                xmbVar4 = null;
            }
            if (z10 && z6) {
                xmbVar3 = new xmb(min, height4, height5);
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
            xmb xmbVar5 = (xmb) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) xmbVar5).x, ((Point) xmbVar5).y);
            } else {
                path4.lineTo(((Point) xmbVar5).x, ((Point) xmbVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = ymbVar.l;
                path.reset();
                path2 = ymbVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                ymbVar.j = f8 * min2;
                ymbVar.k = f11 * min2;
                path3 = ymbVar.l;
                path3.offset((-ymbVar.j) / f9, (-ymbVar.k) / f9);
                ymbVar.f();
                return;
            }
            xmb xmbVar6 = (xmb) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) xmbVar6).x, ((Point) xmbVar6).y);
            } else {
                path5.lineTo(((Point) xmbVar6).x, ((Point) xmbVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((xmb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            xmb xmbVar = (xmb) arrayList.get(i - 1);
            xmb xmbVar2 = (xmb) arrayList.get(i);
            i++;
            xmb xmbVar3 = (xmb) arrayList.get(i);
            int i2 = ((Point) xmbVar2).x;
            int i3 = ((Point) xmbVar).x;
            int i4 = ((Point) xmbVar3).y;
            int i5 = ((Point) xmbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) xmbVar3).x - i3) * (((Point) xmbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(xmbVar2);
            }
        }
        arrayList2.add((xmb) y50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final zmb zmbVar = this.d0;
        if (zmbVar != null) {
            final int i = hwc.w0;
            final byte b = 1;
            zmbVar.o = true;
            if (zmbVar.m != null) {
                i();
                zmbVar.m.a(zmbVar.b, zmbVar.e.document);
                cn.h3(new ccb((byte) 4), 250L);
                return;
            }
            final byte b2 = 0;
            if (zmbVar.k != null) {
                TLMethod_stickers_replaceSticker tLMethod_stickers_replaceSticker = new TLMethod_stickers_replaceSticker();
                tLMethod_stickers_replaceSticker.sticker = x57.d0(zmbVar.k, zmbVar.c).document;
                tLMethod_stickers_replaceSticker.new_sticker = zmbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_replaceSticker, new RequestDelegate(this) { // from class: tmb
                    public final /* synthetic */ bnb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final bnb bnbVar = this.b;
                                final int i2 = i;
                                final zmb zmbVar2 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar3 = zmbVar2;
                                        int i3 = i2;
                                        final bnb bnbVar2 = bnbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar2.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            zmb zmbVar4 = zmbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            bnb bnbVar3 = bnbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject3, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject3, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject3, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar2.n(tL_error2);
                                                    bnbVar2.i();
                                                }
                                                ww1 ww1Var = zmbVar3.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar2.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar4 = zmbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar3 = bnbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar2.n(tL_error2);
                                                    bnbVar2.i();
                                                }
                                                ww1 ww1Var2 = zmbVar3.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar2.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar4 = zmbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar3 = bnbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar2.n(tL_error2);
                                                    bnbVar2.i();
                                                }
                                                ww1 ww1Var3 = zmbVar3.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final bnb bnbVar2 = this.b;
                                final int i3 = i;
                                final zmb zmbVar3 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar32 = zmbVar3;
                                        int i32 = i3;
                                        final bnb bnbVar22 = bnbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar22.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            zmb zmbVar4 = zmbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bnb bnbVar3 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var = zmbVar32.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar22.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar4 = zmbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar3 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var2 = zmbVar32.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar22.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar4 = zmbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar3 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar4.f.document;
                                                                    String str = zmbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar4.f.document, zmbVar4.l, Boolean.TRUE);
                                                                    bnbVar3.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar4.f.document;
                                                                    String str2 = zmbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var3 = zmbVar32.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final bnb bnbVar3 = this.b;
                                final int i4 = i;
                                final zmb zmbVar4 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar32 = zmbVar4;
                                        int i32 = i4;
                                        final bnb bnbVar22 = bnbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar22.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var = zmbVar32.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar22.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var2 = zmbVar32.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar22.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var3 = zmbVar32.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar32.n = null;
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
            if (zmbVar.d != null) {
                TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet = new TLMethod_stickers_createStickerSet();
                tLMethod_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tLMethod_stickers_createStickerSet.title = zmbVar.d.toString();
                tLMethod_stickers_createStickerSet.short_name = "";
                tLMethod_stickers_createStickerSet.stickers.add(zmbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_createStickerSet, new RequestDelegate(this) { // from class: tmb
                    public final /* synthetic */ bnb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final bnb bnbVar = this.b;
                                final int i2 = i;
                                final zmb zmbVar2 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar32 = zmbVar2;
                                        int i32 = i2;
                                        final bnb bnbVar22 = bnbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar22.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var = zmbVar32.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar22.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var2 = zmbVar32.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar22.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var3 = zmbVar32.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final bnb bnbVar2 = this.b;
                                final int i3 = i;
                                final zmb zmbVar3 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar32 = zmbVar3;
                                        int i32 = i3;
                                        final bnb bnbVar22 = bnbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar22.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var = zmbVar32.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar22.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var2 = zmbVar32.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar22.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var3 = zmbVar32.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final bnb bnbVar3 = this.b;
                                final int i4 = i;
                                final zmb zmbVar4 = zmbVar;
                                cn.g3(new Runnable() { // from class: umb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final zmb zmbVar32 = zmbVar4;
                                        int i32 = i4;
                                        final bnb bnbVar22 = bnbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var = bnbVar22.h0;
                                                    if (bx3Var != null) {
                                                        bx3Var.setProgress(1.0f);
                                                    }
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var = zmbVar32.n;
                                                if (ww1Var != null) {
                                                    ww1Var.a(Boolean.valueOf(z));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    bx3 bx3Var2 = bnbVar22.h0;
                                                    if (bx3Var2 != null) {
                                                        bx3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var2 = zmbVar32.n;
                                                if (ww1Var2 != null) {
                                                    ww1Var2.a(Boolean.valueOf(z3));
                                                    zmbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    bx3 bx3Var3 = bnbVar22.h0;
                                                    if (bx3Var3 != null) {
                                                        bx3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    cn.h3(new Runnable() { // from class: vmb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            zmb zmbVar42 = zmbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            bnb bnbVar32 = bnbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    j38 f = j38.f(hwc.w0);
                                                                    TLRPC.Document document = zmbVar42.f.document;
                                                                    String str = zmbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                    bnbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                    bnbVar32.i();
                                                                    break;
                                                                default:
                                                                    j38 f2 = j38.f(hwc.w0);
                                                                    TLRPC.Document document2 = zmbVar42.f.document;
                                                                    String str2 = zmbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    bnbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    bnbVar22.n(tL_error2);
                                                    bnbVar22.i();
                                                }
                                                ww1 ww1Var3 = zmbVar32.n;
                                                if (ww1Var3 != null) {
                                                    ww1Var3.a(Boolean.valueOf(z2));
                                                    zmbVar32.n = null;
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
            if (zmbVar.h) {
                i();
                j38.f(i).m(j38.y3, Boolean.FALSE);
                cn.h3(new adb(zmbVar, (byte) 15), 350L);
                ww1 ww1Var = zmbVar.n;
                if (ww1Var != null) {
                    ww1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (zmbVar.i == 0) {
                if (zmbVar.j != null) {
                    TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
                    tLMethod_stickers_addStickerToSet.stickerset = x57.c0(zmbVar.j);
                    tLMethod_stickers_addStickerToSet.sticker = zmbVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_stickers_addStickerToSet, new RequestDelegate(this) { // from class: tmb
                        public final /* synthetic */ bnb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final bnb bnbVar = this.b;
                                    final int i2 = i;
                                    final zmb zmbVar2 = zmbVar;
                                    cn.g3(new Runnable() { // from class: umb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zmb zmbVar32 = zmbVar2;
                                            int i32 = i2;
                                            final bnb bnbVar22 = bnbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var = bnbVar22.h0;
                                                        if (bx3Var != null) {
                                                            bx3Var.setProgress(1.0f);
                                                        }
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var2 = zmbVar32.n;
                                                    if (ww1Var2 != null) {
                                                        ww1Var2.a(Boolean.valueOf(z));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        bx3 bx3Var2 = bnbVar22.h0;
                                                        if (bx3Var2 != null) {
                                                            bx3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var22 = zmbVar32.n;
                                                    if (ww1Var22 != null) {
                                                        ww1Var22.a(Boolean.valueOf(z3));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var3 = bnbVar22.h0;
                                                        if (bx3Var3 != null) {
                                                            bx3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var3 = zmbVar32.n;
                                                    if (ww1Var3 != null) {
                                                        ww1Var3.a(Boolean.valueOf(z2));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final bnb bnbVar2 = this.b;
                                    final int i3 = i;
                                    final zmb zmbVar3 = zmbVar;
                                    cn.g3(new Runnable() { // from class: umb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zmb zmbVar32 = zmbVar3;
                                            int i32 = i3;
                                            final bnb bnbVar22 = bnbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var = bnbVar22.h0;
                                                        if (bx3Var != null) {
                                                            bx3Var.setProgress(1.0f);
                                                        }
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var2 = zmbVar32.n;
                                                    if (ww1Var2 != null) {
                                                        ww1Var2.a(Boolean.valueOf(z));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        bx3 bx3Var2 = bnbVar22.h0;
                                                        if (bx3Var2 != null) {
                                                            bx3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var22 = zmbVar32.n;
                                                    if (ww1Var22 != null) {
                                                        ww1Var22.a(Boolean.valueOf(z3));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var3 = bnbVar22.h0;
                                                        if (bx3Var3 != null) {
                                                            bx3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var3 = zmbVar32.n;
                                                    if (ww1Var3 != null) {
                                                        ww1Var3.a(Boolean.valueOf(z2));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final bnb bnbVar3 = this.b;
                                    final int i4 = i;
                                    final zmb zmbVar4 = zmbVar;
                                    cn.g3(new Runnable() { // from class: umb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final zmb zmbVar32 = zmbVar4;
                                            int i32 = i4;
                                            final bnb bnbVar22 = bnbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        x57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var = bnbVar22.h0;
                                                        if (bx3Var != null) {
                                                            bx3Var.setProgress(1.0f);
                                                        }
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var2 = zmbVar32.n;
                                                    if (ww1Var2 != null) {
                                                        ww1Var2.a(Boolean.valueOf(z));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        x57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        x57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        bx3 bx3Var2 = bnbVar22.h0;
                                                        if (bx3Var2 != null) {
                                                            bx3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var22 = zmbVar32.n;
                                                    if (ww1Var22 != null) {
                                                        ww1Var22.a(Boolean.valueOf(z3));
                                                        zmbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        x57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!x57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            x57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        bx3 bx3Var3 = bnbVar22.h0;
                                                        if (bx3Var3 != null) {
                                                            bx3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        cn.h3(new Runnable() { // from class: vmb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                zmb zmbVar42 = zmbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                bnb bnbVar32 = bnbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        j38 f = j38.f(hwc.w0);
                                                                        TLRPC.Document document = zmbVar42.f.document;
                                                                        String str = zmbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(j38.y3, bool, tLObject32, document, str, bool);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        j38.f(hwc.w0).m(j38.y3, Boolean.FALSE, tLObject32, zmbVar42.f.document, zmbVar42.l, Boolean.TRUE);
                                                                        bnbVar32.i();
                                                                        break;
                                                                    default:
                                                                        j38 f2 = j38.f(hwc.w0);
                                                                        TLRPC.Document document2 = zmbVar42.f.document;
                                                                        String str2 = zmbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(j38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        bnbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        bnbVar22.n(tL_error2);
                                                        bnbVar22.i();
                                                    }
                                                    ww1 ww1Var3 = zmbVar32.n;
                                                    if (ww1Var3 != null) {
                                                        ww1Var3.a(Boolean.valueOf(z2));
                                                        zmbVar32.n = null;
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
            eqa.B(i).t0(zmbVar.f.document, null, zmbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            bx3 bx3Var = this.h0;
            if (bx3Var != null) {
                bx3Var.setProgress(1.0f);
            }
            cn.h3(new ds7(this, i, (byte) 25), 450L);
            ww1 ww1Var2 = zmbVar.n;
            if (ww1Var2 != null) {
                ww1Var2.a(Boolean.TRUE);
                zmbVar.n = null;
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
                ymb[] ymbVarArr = this.L;
                if (i >= ymbVarArr.length) {
                    break;
                }
                ymb ymbVar = ymbVarArr[i];
                if (ymbVar != null) {
                    ymbVar.h();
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
        zmb zmbVar = this.d0;
        if (zmbVar != null) {
            if (!zmbVar.o) {
                zmbVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zmb zmbVar;
        if (i == j38.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            zmb zmbVar2 = this.d0;
            if (zmbVar2 == null || !str.equalsIgnoreCase(zmbVar2.b)) {
                return;
            }
            zmb zmbVar3 = this.d0;
            zmbVar3.g = inputFile;
            TLMethod_messages_uploadMedia tLMethod_messages_uploadMedia = new TLMethod_messages_uploadMedia();
            tLMethod_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tLMethod_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = zmbVar3.g;
            if (zmbVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = zmbVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            tLMethod_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_messages_uploadMedia, new f4b(this, zmbVar3, (byte) 9), 2);
            return;
        }
        if (i == j38.Y1) {
            String str2 = (String) objArr[0];
            zmb zmbVar4 = this.d0;
            if (zmbVar4 == null || !str2.equalsIgnoreCase(zmbVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                zmb zmbVar5 = this.d0;
                zmbVar5.u = Utilities.i(longValue / longValue2, 1.0f, zmbVar5.u);
                bx3 bx3Var = this.h0;
                if (bx3Var != null) {
                    bx3Var.setProgress(this.d0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.X1) {
            String str3 = (String) objArr[0];
            zmb zmbVar6 = this.d0;
            if (zmbVar6 == null || !str3.equalsIgnoreCase(zmbVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == j38.c2) {
            zmb zmbVar7 = this.d0;
            if (zmbVar7 == null || objArr[0] != zmbVar7.r) {
                return;
            }
            ok4.I(hwc.w0).k0(false, 67108864, this.d0.b, true);
            return;
        }
        if (i != j38.d2) {
            if (i == j38.e2 && (zmbVar = this.d0) != null && objArr[0] == zmbVar.r) {
                i();
                return;
            }
            return;
        }
        zmb zmbVar8 = this.d0;
        if (zmbVar8 == null || objArr[0] != zmbVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.d0.r.r0.Y = true;
        ok4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
        zmb zmbVar9 = this.d0;
        zmbVar9.t = Math.max(zmbVar9.t, floatValue);
        bx3 bx3Var2 = this.h0;
        if (bx3Var2 != null) {
            bx3Var2.setProgress(this.d0.b());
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
            ymb j = j(this.r0, y);
            int i = 0;
            while (true) {
                ymb[] ymbVarArr = this.L;
                if (i >= ymbVarArr.length) {
                    break;
                }
                if (ymbVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.L[i].b) {
                    cn.b4(this);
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
        ymb ymbVar = this.I;
        if (ymbVar != null) {
            this.O = bitmap;
            if (ymbVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                ymb ymbVar2 = this.I;
                if (ymbVar2.c == 0) {
                    canvas.drawBitmap(ymbVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                ymb ymbVar3 = this.I;
                matrix.postRotate(ymbVar3.c, ymbVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(m93.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        ymb ymbVar;
        if (!this.P || (ymbVar = this.I) == null) {
            return null;
        }
        return ymbVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public t7c getThanosEffect() {
        if (!t7c.c()) {
            return null;
        }
        if (this.W == null) {
            t7c t7cVar = new t7c(getContext(), new rmb(this, (byte) 0));
            this.W = t7cVar;
            addView(t7cVar, mgf.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        io ioVar = this.c;
        ioVar.a = viewGroup;
        boolean z3 = this.m0;
        if (z3 || ioVar.c > 0.0f) {
            float e = viewGroup == null ? 1.0f : ioVar.e(z3 && !z2);
            ymb[] ymbVarArr = this.L;
            if (ymbVarArr != null) {
                for (ymb ymbVar : ymbVarArr) {
                    if (ymbVar != null && ymbVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            ymbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        bx3 bx3Var = this.h0;
        if (bx3Var != null) {
            bx3Var.a();
            this.h0 = null;
        }
    }

    public final ymb j(float f, float f2) {
        int width;
        int height;
        if (this.M == null) {
            return null;
        }
        int i = 0;
        while (true) {
            ymb[] ymbVarArr = this.L;
            if (i >= ymbVarArr.length) {
                return null;
            }
            ymb ymbVar = ymbVarArr[i];
            if (ymbVar != null) {
                int i2 = (ymbVar.c / 90) % 2;
                Bitmap bitmap = this.M;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.M.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.M.getHeight();
                }
                RectF rectF = cn.P;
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
                    return ymbVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        ymb[] ymbVarArr = this.L;
        if (ymbVarArr != null) {
            for (ymb ymbVar : ymbVarArr) {
                if (ymbVar != null && (bitmap = ymbVar.e) != null) {
                    bitmap.recycle();
                    ymbVar.e = null;
                    Bitmap bitmap2 = ymbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        ymbVar.g = null;
                    }
                    d(ymbVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, br8 br8Var) {
        mw7 mw7Var;
        int i4 = i2 <= 0 ? cn.q.x : i2;
        int i5 = i3 <= 0 ? cn.q.y : i3;
        this.a0 = i4;
        this.b0 = i5;
        if (this.H || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.M = bitmap;
        this.N = i;
        this.g0 = null;
        l91 l91Var = new l91((Object) this, i, (Object) br8Var, (byte) 6);
        this.y = true;
        c30 c30Var = new c30();
        c30Var.b = true;
        c30Var.c = true;
        cge a = bof.a(new lyb(c30Var));
        if (da4.l(getContext()).i()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.M;
            anb anbVar = new anb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            anbVar.e = min;
            anbVar.d = min;
            anbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(anbVar.a).drawRect(0.0f, 0.0f, anbVar.d, anbVar.e, l8c.zm);
            anbVar.b = (bitmap2.getWidth() - anbVar.d) / 2;
            anbVar.c = (bitmap2.getHeight() - anbVar.e) / 2;
            arrayList.add(anbVar);
            l91Var.a(arrayList);
            return;
        }
        x26 a2 = x26.a(i, bitmap);
        a.d(a2).addOnSuccessListener(new wka(l91Var, (byte) 19)).addOnFailureListener(new zh(this, bitmap, i, br8Var, l91Var));
        if (this.g0 == null) {
            zy5 zy5Var = zy5.b;
            zkf.i(zy5Var, "options cannot be null");
            synchronized (mw7.class) {
                mw7Var = (mw7) fu7.c().a(mw7.class);
            }
            ne9 ne9Var = (ne9) mw7Var.a.get(zy5.class);
            zkf.h(ne9Var);
            bge bgeVar = (bge) ne9Var.get();
            bgeVar.getClass();
            nwf nwfVar = bgeVar.c;
            fr frVar = new fr();
            frVar.c = hlf.b;
            ide.a(1, new ig1(nwfVar, new tz(frVar, 1), slf.c, nwfVar.b(), (byte) 4));
            new yy5((dw6) bgeVar.a.c(zy5Var), (Executor) bgeVar.b.a.get(), new pg4("vision.ica", 1L)).d(a2).addOnSuccessListener(new wka(this, (byte) 20)).addOnFailureListener(new vga((byte) 23));
        }
        ArrayList arrayList2 = x57.e0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            u24.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new d61((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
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
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.W1);
        j38.f(this.a).b(this, j38.Y1);
        j38.f(this.a).b(this, j38.X1);
        j38.f(this.a).b(this, j38.e2);
        j38.f(this.a).b(this, j38.c2);
        j38.f(this.a).b(this, j38.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            j38.f(i).n(this, j38.W1);
            j38.f(this.a).n(this, j38.Y1);
            j38.f(this.a).n(this, j38.X1);
            j38.f(this.a).n(this, j38.e2);
            j38.f(this.a).n(this, j38.c2);
            j38.f(this.a).n(this, j38.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = cn.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = cn.P;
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
        rectF.inset(cn.M(-1.0f), cn.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + cn.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cn.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final n0d n0dVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final ww1 ww1Var, final c cVar) {
        cn.h3(new Runnable() { // from class: wmb
            @Override // java.lang.Runnable
            public final void run() {
                zmb zmbVar;
                bnb bnbVar = bnb.this;
                ww1 ww1Var2 = ww1Var;
                boolean z2 = ww1Var2 == null || (zmbVar = bnbVar.d0) == null || !zmbVar.o;
                if (z2) {
                    zmb zmbVar2 = bnbVar.d0;
                    if (zmbVar2 != null) {
                        zmbVar2.a();
                    }
                    zmb zmbVar3 = new zmb();
                    zmbVar3.p = new ArrayList();
                    zmbVar3.q = new ArrayList();
                    zmbVar3.t = 0.0f;
                    zmbVar3.u = 0.0f;
                    bnbVar.d0 = zmbVar3;
                }
                zmb zmbVar4 = bnbVar.d0;
                zmbVar4.c = str2;
                String str4 = str;
                zmbVar4.b = str4;
                zmbVar4.a = str4;
                zmbVar4.d = charSequence;
                zmbVar4.h = z;
                zmbVar4.i = j;
                zmbVar4.j = stickerSet;
                zmbVar4.k = document;
                n0d n0dVar2 = n0dVar;
                zmbVar4.s = n0dVar2;
                zmbVar4.l = str3;
                zmbVar4.n = ww1Var2;
                zmbVar4.m = cVar;
                ArrayList arrayList = zmbVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    zmbVar4.p.add(new File(zmbVar4.b));
                }
                if (!TextUtils.isEmpty(zmbVar4.a) && !TextUtils.equals(zmbVar4.a, zmbVar4.b)) {
                    arrayList.add(new File(zmbVar4.a));
                }
                if (!TextUtils.isEmpty(zmbVar4.l)) {
                    arrayList.add(new File(zmbVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        zmb zmbVar5 = bnbVar.d0;
                        zmbVar5.e = x57.d0(document3, zmbVar5.c);
                        bnbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = bnbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        bnbVar.b();
                    } else if (n0dVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        zmb zmbVar6 = bnbVar.d0;
                        String absolutePath = bsb.w(hwc.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        zmbVar6.b = absolutePath;
                        bnbVar.d0.r = new fi7(hwc.w0, tL_message, null, false, false);
                        bnbVar.d0.r.r0 = n0dVar2;
                        MediaController.x().e0(bnbVar.d0.r, false, false, false);
                    } else {
                        ok4.I(bnbVar.a).k0(false, 67108864, str4, true);
                    }
                } else {
                    bnbVar.b();
                }
                if (ww1Var2 == null) {
                    bx3 bx3Var = bnbVar.h0;
                    if (bx3Var == null) {
                        bx3Var = new bx3(bnbVar.getContext(), xo6.M0(2131746482, null));
                        bnbVar.h0 = bx3Var;
                    }
                    bx3Var.setOnCancelListener(new rmb(bnbVar, (byte) 1));
                    if (bnbVar.h0.getParent() == null) {
                        bnbVar.addView(bnbVar.h0, mgf.e(-1, -1, 17));
                    }
                    bx3 bx3Var2 = bnbVar.h0;
                    bx3Var2.I = true;
                    bx3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = j38.d2;
            int i4 = j38.c2;
            int i5 = j38.e2;
            int i6 = j38.X1;
            int i7 = j38.Y1;
            int i8 = j38.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                j38.f(this.a).n(this, i8);
                j38.f(this.a).n(this, i7);
                j38.f(this.a).n(this, i6);
                j38.f(this.a).n(this, i5);
                j38.f(this.a).n(this, i4);
                j38.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            j38.f(this.a).b(this, i8);
            j38.f(this.a).b(this, i7);
            j38.f(this.a).b(this, i6);
            j38.f(this.a).b(this, i5);
            j38.f(this.a).b(this, i4);
            j38.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            this.l0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : cn.M(-18.0f)).setInterpolator(m93.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cn.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(kmb kmbVar) {
        this.f0 = kmbVar;
    }
}
