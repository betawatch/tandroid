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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class umb extends FrameLayout implements a38 {
    public volatile boolean H;
    public rmb I;
    public float J;
    public boolean K;
    public rmb[] L;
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
    public xqd W;
    public int a;
    public int a0;
    public final go b;
    public int b0;
    public final go c;
    public boolean c0;
    public final Paint d;
    public smb d0;
    public final Paint e;
    public final krd e0;
    public final Paint f;
    public dmb f0;
    public String g0;
    public final Paint h;
    public vw3 h0;
    public final Matrix i0;
    public float j0;
    public float k0;
    public final vd8 l0;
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

    public umb(ContextThemeWrapper contextThemeWrapper, krd krdVar) {
        super(contextThemeWrapper);
        this.a = -1;
        d93 d93Var = d93.h;
        this.b = new go(0.0f, (View) null, 0L, 420L, d93Var);
        this.c = new go(0.0f, (View) null, 0L, 420L, d93Var);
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
        this.e0 = krdVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(an.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{an.M(5.0f), an.M(10.0f)}, 0.5f));
        paint.setShadowLayer(an.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(e38.V1);
        TextView textView = new TextView(contextThemeWrapper);
        this.Q = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, tzg.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(an.M(20.0f)));
        float M = an.M(4.0f);
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(M, blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(an.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(an.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(an.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        vd8 vd8Var = new vd8(contextThemeWrapper);
        this.l0 = vd8Var;
        vd8Var.setAlpha(0.0f);
        vd8Var.setTranslationX(-an.M(18.0f));
        vd8Var.b(0.33f, 10.0f);
        vd8Var.setBrushWeight(this.J);
        vd8Var.setValueOverride(new c89(this, (byte) 19));
        vd8Var.setTranslationX(-an.M(18.0f));
        vd8Var.setAlpha(0.0f);
        addView(vd8Var, tzg.c(-1.0f, -1));
    }

    public static void d(rmb rmbVar, int i, int i2) {
        Path path;
        Path path2;
        Path path3;
        Bitmap bitmap;
        float f;
        int width = rmbVar.e().getWidth();
        int height = rmbVar.e().getHeight();
        float max = Math.max(width, height) / (pxa.o() == 2 ? 512.0f : 384.0f);
        if ((rmbVar.c / 90) % 2 != 0) {
            width = rmbVar.e().getHeight();
            height = rmbVar.e().getWidth();
        }
        float f2 = width;
        float f3 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f2 / max), (int) (f3 / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f4 = 2.0f;
        if (rmbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(rmbVar.c, rmbVar.e().getWidth() / 2.0f, rmbVar.d.getHeight() / 2.0f);
            if ((rmbVar.c / 90) % 2 != 0) {
                float height2 = (rmbVar.e().getHeight() - rmbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f2, rectF.height() / f3);
            canvas.drawBitmap(rmbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(rmbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f5 = i;
        float f6 = i2;
        float min = Math.min(f5 / createBitmap.getWidth(), f6 / createBitmap.getHeight());
        qmb qmbVar = null;
        qmb qmbVar2 = null;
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
                    qmbVar2 = new qmb(min, width3, width2);
                }
                if (qmbVar == null && z3 && iArr[i6] != 0) {
                    qmbVar = new qmb(min, width3, width2);
                }
            } else {
                f = f2;
            }
            boolean z4 = width3 == createBitmap.getWidth() + (-1);
            boolean z5 = width3 == 0;
            if (z4) {
                if (z) {
                    qmbVar2 = new qmb(min, width3, width2);
                }
                if (qmbVar != null) {
                    arrayList.add(qmbVar);
                }
                if (qmbVar2 != null) {
                    arrayList2.add(qmbVar2);
                }
                qmbVar = null;
                qmbVar2 = null;
            }
            if (z5 && z) {
                qmbVar = new qmb(min, width3, width2);
            }
            i3++;
            f4 = f7;
            f2 = f;
        }
        float f8 = f2;
        float f9 = f4;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        qmb qmbVar3 = null;
        qmb qmbVar4 = null;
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
                    qmbVar4 = new qmb(min, height4, height5);
                }
                if (qmbVar3 == null && z8 && iArr[width5] != 0) {
                    qmbVar3 = new qmb(min, height4, height5);
                }
            }
            boolean z9 = height5 == bitmap.getHeight() + (-1);
            boolean z10 = height5 == 0;
            if (z9) {
                if (z6) {
                    qmbVar4 = new qmb(min, height4, height5);
                }
                if (qmbVar3 != null) {
                    arrayList3.add(qmbVar3);
                }
                if (qmbVar4 != null) {
                    arrayList4.add(qmbVar4);
                }
                qmbVar3 = null;
                qmbVar4 = null;
            }
            if (z10 && z6) {
                qmbVar3 = new qmb(min, height4, height5);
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
            qmb qmbVar5 = (qmb) arrayList5.get(i8);
            if (path4.isEmpty()) {
                path4.moveTo(((Point) qmbVar5).x, ((Point) qmbVar5).y);
            } else {
                path4.lineTo(((Point) qmbVar5).x, ((Point) qmbVar5).y);
            }
            i8 += 2;
        }
        Path path5 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 >= arrayList6.size()) {
                path = rmbVar.l;
                path.reset();
                path2 = rmbVar.l;
                path2.op(path4, path5, Path.Op.INTERSECT);
                float min2 = Math.min(f5 / f8, f6 / f11);
                rmbVar.j = f8 * min2;
                rmbVar.k = f11 * min2;
                path3 = rmbVar.l;
                path3.offset((-rmbVar.j) / f9, (-rmbVar.k) / f9);
                rmbVar.f();
                return;
            }
            qmb qmbVar6 = (qmb) arrayList6.get(i9);
            if (path5.isEmpty()) {
                path5.moveTo(((Point) qmbVar6).x, ((Point) qmbVar6).y);
            } else {
                path5.lineTo(((Point) qmbVar6).x, ((Point) qmbVar6).y);
            }
            i9 += 2;
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((qmb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            qmb qmbVar = (qmb) arrayList.get(i - 1);
            qmb qmbVar2 = (qmb) arrayList.get(i);
            i++;
            qmb qmbVar3 = (qmb) arrayList.get(i);
            int i2 = ((Point) qmbVar2).x;
            int i3 = ((Point) qmbVar).x;
            int i4 = ((Point) qmbVar3).y;
            int i5 = ((Point) qmbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) qmbVar3).x - i3) * (((Point) qmbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(qmbVar2);
            }
        }
        arrayList2.add((qmb) w50.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final smb smbVar = this.d0;
        if (smbVar != null) {
            final int i = mfe.w0;
            final byte b = 1;
            smbVar.o = true;
            if (smbVar.m != null) {
                i();
                smbVar.m.a(smbVar.b, smbVar.e.document);
                an.i3(new wbb((byte) 3), 250L);
                return;
            }
            final byte b2 = 0;
            if (smbVar.k != null) {
                zhd zhdVar = new zhd();
                zhdVar.sticker = q57.d0(smbVar.k, smbVar.c).document;
                zhdVar.new_sticker = smbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(zhdVar, new RequestDelegate(this) { // from class: mmb
                    public final /* synthetic */ umb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b3 = 0;
                                final umb umbVar = this.b;
                                final int i2 = i;
                                final smb smbVar2 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar3 = smbVar2;
                                        int i3 = i2;
                                        final umb umbVar2 = umbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b4) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i3).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i3).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i3).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar2.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            smb smbVar4 = smbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            umb umbVar3 = umbVar2;
                                                            switch (b6) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject3, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject3, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject3, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar2.n(tL_error2);
                                                    umbVar2.i();
                                                }
                                                pw1 pw1Var = smbVar3.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i3).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i3).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar2.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar4 = smbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar3 = umbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar2.n(tL_error2);
                                                    umbVar2.i();
                                                }
                                                pw1 pw1Var2 = smbVar3.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i3).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i3).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i3).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar2.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar4 = smbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar3 = umbVar2;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar2.n(tL_error2);
                                                    umbVar2.i();
                                                }
                                                pw1 pw1Var3 = smbVar3.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar3.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final umb umbVar2 = this.b;
                                final int i3 = i;
                                final smb smbVar3 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar32 = smbVar3;
                                        int i32 = i3;
                                        final umb umbVar22 = umbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b5 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar22.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b5;
                                                            smb smbVar4 = smbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            umb umbVar3 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var = smbVar32.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar22.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar4 = smbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar3 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var2 = smbVar32.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar22.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar4 = smbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar3 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar4.f.document;
                                                                    String str = smbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar3.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar4.f.document, smbVar4.l, Boolean.TRUE);
                                                                    umbVar3.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar4.f.document;
                                                                    String str2 = smbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar3.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var3 = smbVar32.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final umb umbVar3 = this.b;
                                final int i4 = i;
                                final smb smbVar4 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar32 = smbVar4;
                                        int i32 = i4;
                                        final umb umbVar22 = umbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar22.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var = smbVar32.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar22.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var2 = smbVar32.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar22.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var3 = smbVar32.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar32.n = null;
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
            if (smbVar.d != null) {
                vhd vhdVar = new vhd();
                vhdVar.user_id = new TLRPC.TL_inputUserSelf();
                vhdVar.title = smbVar.d.toString();
                vhdVar.short_name = "";
                vhdVar.stickers.add(smbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(vhdVar, new RequestDelegate(this) { // from class: mmb
                    public final /* synthetic */ umb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b3 = 0;
                                final umb umbVar = this.b;
                                final int i2 = i;
                                final smb smbVar2 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b3;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar32 = smbVar2;
                                        int i32 = i2;
                                        final umb umbVar22 = umbVar;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar22.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var = smbVar32.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar22.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var2 = smbVar32.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar22.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var3 = smbVar32.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            case 1:
                                final byte b4 = 1;
                                final umb umbVar2 = this.b;
                                final int i3 = i;
                                final smb smbVar3 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b4;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar32 = smbVar3;
                                        int i32 = i3;
                                        final umb umbVar22 = umbVar2;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar22.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var = smbVar32.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar22.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var2 = smbVar32.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar22.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var3 = smbVar32.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b5 = 2;
                                final umb umbVar3 = this.b;
                                final int i4 = i;
                                final smb smbVar4 = smbVar;
                                an.h3(new Runnable() { // from class: nmb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b42 = b5;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final smb smbVar32 = smbVar4;
                                        int i32 = i4;
                                        final umb umbVar22 = umbVar3;
                                        boolean z = false;
                                        boolean z2 = false;
                                        boolean z3 = false;
                                        final byte b52 = 1;
                                        switch (b42) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var = umbVar22.h0;
                                                    if (vw3Var != null) {
                                                        vw3Var.setProgress(1.0f);
                                                    }
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b52;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var = smbVar32.n;
                                                if (pw1Var != null) {
                                                    pw1Var.a(Boolean.valueOf(z));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                    vw3 vw3Var2 = umbVar22.h0;
                                                    if (vw3Var2 != null) {
                                                        vw3Var2.setProgress(1.0f);
                                                    }
                                                    final byte b6 = z ? (byte) 1 : (byte) 0;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b6;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z3 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var2 = smbVar32.n;
                                                if (pw1Var2 != null) {
                                                    pw1Var2.a(Boolean.valueOf(z3));
                                                    smbVar32.n = null;
                                                    break;
                                                }
                                                break;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                    if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                        q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    vw3 vw3Var3 = umbVar22.h0;
                                                    if (vw3Var3 != null) {
                                                        vw3Var3.setProgress(1.0f);
                                                    }
                                                    final byte b7 = 2;
                                                    an.i3(new Runnable() { // from class: omb
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b62 = b7;
                                                            smb smbVar42 = smbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            umb umbVar32 = umbVar22;
                                                            switch (b62) {
                                                                case 0:
                                                                    e38 f = e38.f(mfe.w0);
                                                                    TLRPC.Document document = smbVar42.f.document;
                                                                    String str = smbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                    umbVar32.i();
                                                                    break;
                                                                case 1:
                                                                    e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                    umbVar32.i();
                                                                    break;
                                                                default:
                                                                    e38 f2 = e38.f(mfe.w0);
                                                                    TLRPC.Document document2 = smbVar42.f.document;
                                                                    String str2 = smbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                    umbVar32.i();
                                                                    break;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z2 = true;
                                                } else {
                                                    umbVar22.n(tL_error2);
                                                    umbVar22.i();
                                                }
                                                pw1 pw1Var3 = smbVar32.n;
                                                if (pw1Var3 != null) {
                                                    pw1Var3.a(Boolean.valueOf(z2));
                                                    smbVar32.n = null;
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
            if (smbVar.h) {
                i();
                e38.f(i).m(e38.y3, Boolean.FALSE);
                an.i3(new tcb(smbVar, (byte) 15), 350L);
                pw1 pw1Var = smbVar.n;
                if (pw1Var != null) {
                    pw1Var.a(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (smbVar.i == 0) {
                if (smbVar.j != null) {
                    shd shdVar = new shd();
                    shdVar.stickerset = q57.c0(smbVar.j);
                    shdVar.sticker = smbVar.e;
                    final byte b3 = 2;
                    ConnectionsManager.getInstance(i).sendRequest(shdVar, new RequestDelegate(this) { // from class: mmb
                        public final /* synthetic */ umb b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            switch (b3) {
                                case 0:
                                    final byte b32 = 0;
                                    final umb umbVar = this.b;
                                    final int i2 = i;
                                    final smb smbVar2 = smbVar;
                                    an.h3(new Runnable() { // from class: nmb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b32;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final smb smbVar32 = smbVar2;
                                            int i32 = i2;
                                            final umb umbVar22 = umbVar;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var = umbVar22.h0;
                                                        if (vw3Var != null) {
                                                            vw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var2 = smbVar32.n;
                                                    if (pw1Var2 != null) {
                                                        pw1Var2.a(Boolean.valueOf(z));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        vw3 vw3Var2 = umbVar22.h0;
                                                        if (vw3Var2 != null) {
                                                            vw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var22 = smbVar32.n;
                                                    if (pw1Var22 != null) {
                                                        pw1Var22.a(Boolean.valueOf(z3));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var3 = umbVar22.h0;
                                                        if (vw3Var3 != null) {
                                                            vw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var3 = smbVar32.n;
                                                    if (pw1Var3 != null) {
                                                        pw1Var3.a(Boolean.valueOf(z2));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                case 1:
                                    final byte b4 = 1;
                                    final umb umbVar2 = this.b;
                                    final int i3 = i;
                                    final smb smbVar3 = smbVar;
                                    an.h3(new Runnable() { // from class: nmb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final smb smbVar32 = smbVar3;
                                            int i32 = i3;
                                            final umb umbVar22 = umbVar2;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var = umbVar22.h0;
                                                        if (vw3Var != null) {
                                                            vw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var2 = smbVar32.n;
                                                    if (pw1Var2 != null) {
                                                        pw1Var2.a(Boolean.valueOf(z));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        vw3 vw3Var2 = umbVar22.h0;
                                                        if (vw3Var2 != null) {
                                                            vw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var22 = smbVar32.n;
                                                    if (pw1Var22 != null) {
                                                        pw1Var22.a(Boolean.valueOf(z3));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var3 = umbVar22.h0;
                                                        if (vw3Var3 != null) {
                                                            vw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var3 = smbVar32.n;
                                                    if (pw1Var3 != null) {
                                                        pw1Var3.a(Boolean.valueOf(z2));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b5 = 2;
                                    final umb umbVar3 = this.b;
                                    final int i4 = i;
                                    final smb smbVar4 = smbVar;
                                    an.h3(new Runnable() { // from class: nmb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b5;
                                            TLRPC.TL_error tL_error2 = tL_error;
                                            final smb smbVar32 = smbVar4;
                                            int i32 = i4;
                                            final umb umbVar22 = umbVar3;
                                            boolean z = false;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            final byte b52 = 1;
                                            switch (b42) {
                                                case 0:
                                                    final TLObject tLObject2 = tLObject;
                                                    if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                        q57.e0(i32).N1(tL_messages_stickerSet, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject2, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var = umbVar22.h0;
                                                        if (vw3Var != null) {
                                                            vw3Var.setProgress(1.0f);
                                                        }
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b52;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject2;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var2 = smbVar32.n;
                                                    if (pw1Var2 != null) {
                                                        pw1Var2.a(Boolean.valueOf(z));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    final TLObject tLObject3 = tLObject;
                                                    if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                        q57.e0(i32).N1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                        q57.e0(i32).j2(null, tLObject3, 2, null, false, false);
                                                        vw3 vw3Var2 = umbVar22.h0;
                                                        if (vw3Var2 != null) {
                                                            vw3Var2.setProgress(1.0f);
                                                        }
                                                        final byte b6 = z ? (byte) 1 : (byte) 0;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject3;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 250L);
                                                        z3 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var22 = smbVar32.n;
                                                    if (pw1Var22 != null) {
                                                        pw1Var22.a(Boolean.valueOf(z3));
                                                        smbVar32.n = null;
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    final TLObject tLObject4 = tLObject;
                                                    if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                        q57.e0(i32).N1(tL_messages_stickerSet2, true);
                                                        if (!q57.e0(i32).E0(tL_messages_stickerSet2.set.id, true)) {
                                                            q57.e0(i32).j2(null, tLObject4, 2, null, false, false);
                                                        }
                                                        vw3 vw3Var3 = umbVar22.h0;
                                                        if (vw3Var3 != null) {
                                                            vw3Var3.setProgress(1.0f);
                                                        }
                                                        final byte b7 = 2;
                                                        an.i3(new Runnable() { // from class: omb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b7;
                                                                smb smbVar42 = smbVar32;
                                                                TLObject tLObject32 = tLObject4;
                                                                umb umbVar32 = umbVar22;
                                                                switch (b62) {
                                                                    case 0:
                                                                        e38 f = e38.f(mfe.w0);
                                                                        TLRPC.Document document = smbVar42.f.document;
                                                                        String str = smbVar42.l;
                                                                        Boolean bool = Boolean.FALSE;
                                                                        f.m(e38.y3, bool, tLObject32, document, str, bool);
                                                                        umbVar32.i();
                                                                        break;
                                                                    case 1:
                                                                        e38.f(mfe.w0).m(e38.y3, Boolean.FALSE, tLObject32, smbVar42.f.document, smbVar42.l, Boolean.TRUE);
                                                                        umbVar32.i();
                                                                        break;
                                                                    default:
                                                                        e38 f2 = e38.f(mfe.w0);
                                                                        TLRPC.Document document2 = smbVar42.f.document;
                                                                        String str2 = smbVar42.l;
                                                                        Boolean bool2 = Boolean.FALSE;
                                                                        f2.m(e38.y3, bool2, tLObject32, document2, str2, bool2);
                                                                        umbVar32.i();
                                                                        break;
                                                                }
                                                            }
                                                        }, 450L);
                                                        z2 = true;
                                                    } else {
                                                        umbVar22.n(tL_error2);
                                                        umbVar22.i();
                                                    }
                                                    pw1 pw1Var3 = smbVar32.n;
                                                    if (pw1Var3 != null) {
                                                        pw1Var3.a(Boolean.valueOf(z2));
                                                        smbVar32.n = null;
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
            wpa.B(i).t0(smbVar.f.document, null, smbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
            vw3 vw3Var = this.h0;
            if (vw3Var != null) {
                vw3Var.setProgress(1.0f);
            }
            an.i3(new xr7(this, i, (byte) 25), 450L);
            pw1 pw1Var2 = smbVar.n;
            if (pw1Var2 != null) {
                pw1Var2.a(Boolean.TRUE);
                smbVar.n = null;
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
                rmb[] rmbVarArr = this.L;
                if (i >= rmbVarArr.length) {
                    break;
                }
                rmb rmbVar = rmbVarArr[i];
                if (rmbVar != null) {
                    rmbVar.h();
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
        smb smbVar = this.d0;
        if (smbVar != null) {
            if (!smbVar.o) {
                smbVar.a();
            }
            this.d0 = null;
        }
        i();
        this.c0 = false;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        smb smbVar;
        if (i == e38.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            smb smbVar2 = this.d0;
            if (smbVar2 == null || !str.equalsIgnoreCase(smbVar2.b)) {
                return;
            }
            smb smbVar3 = this.d0;
            smbVar3.g = inputFile;
            ncd ncdVar = new ncd();
            ncdVar.peer = new TLRPC.TL_inputPeerSelf();
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            ncdVar.media = tL_inputMediaUploadedDocument;
            tL_inputMediaUploadedDocument.file = smbVar3.g;
            if (smbVar3.s != null) {
                tL_inputMediaUploadedDocument.mime_type = "video/webm";
            } else {
                tL_inputMediaUploadedDocument.mime_type = "image/webp";
            }
            TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
            tL_documentAttributeSticker.alt = smbVar3.c;
            tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
            ncdVar.media.attributes.add(tL_documentAttributeSticker);
            ConnectionsManager.getInstance(mfe.w0).sendRequest(ncdVar, new x3b(this, smbVar3, (byte) 9), 2);
            return;
        }
        if (i == e38.Y1) {
            String str2 = (String) objArr[0];
            smb smbVar4 = this.d0;
            if (smbVar4 == null || !str2.equalsIgnoreCase(smbVar4.b)) {
                return;
            }
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            if (longValue2 > 0) {
                smb smbVar5 = this.d0;
                smbVar5.u = Utilities.i(longValue / longValue2, 1.0f, smbVar5.u);
                vw3 vw3Var = this.h0;
                if (vw3Var != null) {
                    vw3Var.setProgress(this.d0.b());
                    return;
                }
                return;
            }
            return;
        }
        if (i == e38.X1) {
            String str3 = (String) objArr[0];
            smb smbVar6 = this.d0;
            if (smbVar6 == null || !str3.equalsIgnoreCase(smbVar6.b)) {
                return;
            }
            i();
            return;
        }
        if (i == e38.c2) {
            smb smbVar7 = this.d0;
            if (smbVar7 == null || objArr[0] != smbVar7.r) {
                return;
            }
            hk4.I(mfe.w0).k0(false, 67108864, this.d0.b, true);
            return;
        }
        if (i != e38.d2) {
            if (i == e38.e2 && (smbVar = this.d0) != null && objArr[0] == smbVar.r) {
                i();
                return;
            }
            return;
        }
        smb smbVar8 = this.d0;
        if (smbVar8 == null || objArr[0] != smbVar8.r) {
            return;
        }
        String str4 = (String) objArr[1];
        long longValue3 = ((Long) objArr[2]).longValue();
        long longValue4 = ((Long) objArr[3]).longValue();
        Float f = (Float) objArr[4];
        float floatValue = f.floatValue();
        this.d0.r.r0.Y = true;
        hk4.I(this.a).p(str4, false, Math.max(1L, longValue3), longValue4, f);
        smb smbVar9 = this.d0;
        smbVar9.t = Math.max(smbVar9.t, floatValue);
        vw3 vw3Var2 = this.h0;
        if (vw3Var2 != null) {
            vw3Var2.setProgress(this.d0.b());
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
            rmb j = j(this.r0, y);
            int i = 0;
            while (true) {
                rmb[] rmbVarArr = this.L;
                if (i >= rmbVarArr.length) {
                    break;
                }
                if (rmbVarArr[i] == j && motionEvent.getAction() != 3) {
                    z = true;
                }
                z = false;
                if (z && !this.L[i].b) {
                    an.c4(this);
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
        rmb rmbVar = this.I;
        if (rmbVar != null) {
            this.O = bitmap;
            if (rmbVar.f != null && this.P) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                rmb rmbVar2 = this.I;
                if (rmbVar2.c == 0) {
                    canvas.drawBitmap(rmbVar2.d(), (Rect) null, rect, paint);
                    return createBitmap;
                }
                Matrix matrix = new Matrix();
                rmb rmbVar3 = this.I;
                matrix.postRotate(rmbVar3.c, rmbVar3.d().getWidth() / 2.0f, this.I.d().getHeight() / 2.0f);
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
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(d93.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.T;
    }

    public float getSegmentBorderImageWidth() {
        return this.S;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        rmb rmbVar;
        if (!this.P || (rmbVar = this.I) == null) {
            return null;
        }
        return rmbVar.d();
    }

    public Bitmap getSourceBitmap() {
        return this.M;
    }

    public xqd getThanosEffect() {
        if (!xqd.c()) {
            return null;
        }
        if (this.W == null) {
            xqd xqdVar = new xqd(getContext(), new kmb(this, (byte) 0));
            this.W = xqdVar;
            addView(xqdVar, tzg.c(-1.0f, -1));
        }
        return this.W;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        go goVar = this.c;
        goVar.a = viewGroup;
        boolean z3 = this.m0;
        if (z3 || goVar.c > 0.0f) {
            float e = viewGroup == null ? 1.0f : goVar.e(z3 && !z2);
            rmb[] rmbVarArr = this.L;
            if (rmbVarArr != null) {
                for (rmb rmbVar : rmbVarArr) {
                    if (rmbVar != null && rmbVar == this.I) {
                        float f = this.J;
                        if (f > 0.0f) {
                            rmbVar.c(f, e, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        vw3 vw3Var = this.h0;
        if (vw3Var != null) {
            vw3Var.a();
            this.h0 = null;
        }
    }

    public final rmb j(float f, float f2) {
        int width;
        int height;
        if (this.M == null) {
            return null;
        }
        int i = 0;
        while (true) {
            rmb[] rmbVarArr = this.L;
            if (i >= rmbVarArr.length) {
                return null;
            }
            rmb rmbVar = rmbVarArr[i];
            if (rmbVar != null) {
                int i2 = (rmbVar.c / 90) % 2;
                Bitmap bitmap = this.M;
                if (i2 != 0) {
                    width = bitmap.getHeight();
                    height = this.M.getWidth();
                } else {
                    width = bitmap.getWidth();
                    height = this.M.getHeight();
                }
                RectF rectF = an.P;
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
                    return rmbVar;
                }
            }
            i++;
        }
    }

    public final void l() {
        Bitmap bitmap;
        rmb[] rmbVarArr = this.L;
        if (rmbVarArr != null) {
            for (rmb rmbVar : rmbVarArr) {
                if (rmbVar != null && (bitmap = rmbVar.e) != null) {
                    bitmap.recycle();
                    rmbVar.e = null;
                    Bitmap bitmap2 = rmbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        rmbVar.g = null;
                    }
                    d(rmbVar, this.a0, this.b0);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, wq8 wq8Var) {
        iw7 iw7Var;
        int i4 = i2 <= 0 ? an.q.x : i2;
        int i5 = i3 <= 0 ? an.q.y : i3;
        this.a0 = i4;
        this.b0 = i5;
        if (this.H || this.y || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        this.M = bitmap;
        this.N = i;
        this.g0 = null;
        f91 f91Var = new f91((Object) this, i, (Object) wq8Var, (byte) 6);
        this.y = true;
        a30 a30Var = new a30();
        a30Var.b = true;
        a30Var.c = true;
        izf a = p7h.a(new fyb(a30Var));
        if (x94.l(getContext()).i()) {
            ArrayList arrayList = new ArrayList();
            Bitmap bitmap2 = this.M;
            tmb tmbVar = new tmb();
            int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
            tmbVar.e = min;
            tmbVar.d = min;
            tmbVar.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            new Canvas(tmbVar.a).drawRect(0.0f, 0.0f, tmbVar.d, tmbVar.e, ord.zm);
            tmbVar.b = (bitmap2.getWidth() - tmbVar.d) / 2;
            tmbVar.c = (bitmap2.getHeight() - tmbVar.e) / 2;
            arrayList.add(tmbVar);
            f91Var.a(arrayList);
            return;
        }
        p26 a2 = p26.a(i, bitmap);
        a.d(a2).addOnSuccessListener(new qha(f91Var, (byte) 20)).addOnFailureListener(new yh(this, bitmap, i, wq8Var, f91Var));
        if (this.g0 == null) {
            qy5 qy5Var = qy5.b;
            g4h.i(qy5Var, "options cannot be null");
            synchronized (iw7.class) {
                iw7Var = (iw7) bu7.c().a(iw7.class);
            }
            ke9 ke9Var = (ke9) iw7Var.a.get(qy5.class);
            g4h.h(ke9Var);
            hzf hzfVar = (hzf) ke9Var.get();
            hzfVar.getClass();
            tfh tfhVar = hzfVar.c;
            dr drVar = new dr();
            drVar.c = n4h.b;
            kuf.a(1, new cg1(tfhVar, new rz(drVar, 1), y4h.c, tfhVar.b(), (byte) 4));
            new py5((wv6) hzfVar.a.c(qy5Var), (Executor) hzfVar.b.a.get(), new ig4("vision.ica", 1L)).d(a2).addOnSuccessListener(new qha(this, (byte) 21)).addOnFailureListener(new oga((byte) 23));
        }
        ArrayList arrayList2 = q57.e0(this.a).n;
        for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
            p24.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error == null || "PACK_TITLE_INVALID".equals(tL_error.text)) {
            return;
        }
        new x51((FrameLayout) getParent(), this.e0).t(tL_error.text, null).j();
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
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.p0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.o0.addPath(this.p0, this.n0);
        this.o0.computeBounds(this.q0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.W1);
        e38.f(this.a).b(this, e38.Y1);
        e38.f(this.a).b(this, e38.X1);
        e38.f(this.a).b(this, e38.e2);
        e38.f(this.a).b(this, e38.c2);
        e38.f(this.a).b(this, e38.d2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            e38.f(i).n(this, e38.W1);
            e38.f(this.a).n(this, e38.Y1);
            e38.f(this.a).n(this, e38.X1);
            e38.f(this.a).n(this, e38.e2);
            e38.f(this.a).n(this, e38.c2);
            e38.f(this.a).n(this, e38.d2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = an.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = an.P;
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
        rectF.inset(an.M(-1.0f), an.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.Q.setTranslationY(-((getMeasuredWidth() / 2.0f) + an.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.t0;
            arrayList.clear();
            if (this.m0) {
                Rect rect = this.u0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final sje sjeVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final pw1 pw1Var, final d dVar) {
        an.i3(new Runnable() { // from class: pmb
            @Override // java.lang.Runnable
            public final void run() {
                smb smbVar;
                umb umbVar = umb.this;
                pw1 pw1Var2 = pw1Var;
                boolean z2 = pw1Var2 == null || (smbVar = umbVar.d0) == null || !smbVar.o;
                if (z2) {
                    smb smbVar2 = umbVar.d0;
                    if (smbVar2 != null) {
                        smbVar2.a();
                    }
                    smb smbVar3 = new smb();
                    smbVar3.p = new ArrayList();
                    smbVar3.q = new ArrayList();
                    smbVar3.t = 0.0f;
                    smbVar3.u = 0.0f;
                    umbVar.d0 = smbVar3;
                }
                smb smbVar4 = umbVar.d0;
                smbVar4.c = str2;
                String str4 = str;
                smbVar4.b = str4;
                smbVar4.a = str4;
                smbVar4.d = charSequence;
                smbVar4.h = z;
                smbVar4.i = j;
                smbVar4.j = stickerSet;
                smbVar4.k = document;
                sje sjeVar2 = sjeVar;
                smbVar4.s = sjeVar2;
                smbVar4.l = str3;
                smbVar4.n = pw1Var2;
                smbVar4.m = dVar;
                ArrayList arrayList = smbVar4.q;
                if (!TextUtils.isEmpty(str4)) {
                    smbVar4.p.add(new File(smbVar4.b));
                }
                if (!TextUtils.isEmpty(smbVar4.a) && !TextUtils.equals(smbVar4.a, smbVar4.b)) {
                    arrayList.add(new File(smbVar4.a));
                }
                if (!TextUtils.isEmpty(smbVar4.l)) {
                    arrayList.add(new File(smbVar4.l));
                }
                if (z2) {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        smb smbVar5 = umbVar.d0;
                        smbVar5.e = q57.d0(document3, smbVar5.c);
                        umbVar.d0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = umbVar.d0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        umbVar.b();
                    } else if (sjeVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        smb smbVar6 = umbVar.d0;
                        String absolutePath = urb.w(mfe.w0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        smbVar6.b = absolutePath;
                        umbVar.d0.r = new vh7(mfe.w0, tL_message, null, false, false);
                        umbVar.d0.r.r0 = sjeVar2;
                        MediaController.x().e0(umbVar.d0.r, false, false, false);
                    } else {
                        hk4.I(umbVar.a).k0(false, 67108864, str4, true);
                    }
                } else {
                    umbVar.b();
                }
                if (pw1Var2 == null) {
                    vw3 vw3Var = umbVar.h0;
                    if (vw3Var == null) {
                        vw3Var = new vw3(umbVar.getContext(), qo6.M0(2131746485, null));
                        umbVar.h0 = vw3Var;
                    }
                    vw3Var.setOnCancelListener(new kmb(umbVar, (byte) 1));
                    if (umbVar.h0.getParent() == null) {
                        umbVar.addView(umbVar.h0, tzg.e(-1, -1, 17));
                    }
                    vw3 vw3Var2 = umbVar.h0;
                    vw3Var2.I = true;
                    vw3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = e38.d2;
            int i4 = e38.c2;
            int i5 = e38.e2;
            int i6 = e38.X1;
            int i7 = e38.Y1;
            int i8 = e38.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                e38.f(this.a).n(this, i8);
                e38.f(this.a).n(this, i7);
                e38.f(this.a).n(this, i6);
                e38.f(this.a).n(this, i5);
                e38.f(this.a).n(this, i4);
                e38.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i < 0 || !isAttachedToWindow()) {
                return;
            }
            e38.f(this.a).b(this, i8);
            e38.f(this.a).b(this, i7);
            e38.f(this.a).b(this, i6);
            e38.f(this.a).b(this, i5);
            e38.f(this.a).b(this, i4);
            e38.f(this.a).b(this, i3);
        }
    }

    public void setOutlineVisible(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            this.l0.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : an.M(-18.0f)).setInterpolator(d93.h).setDuration(320L).start();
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
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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

    public void setStickerCutOutBtn(dmb dmbVar) {
        this.f0 = dmbVar;
    }
}
