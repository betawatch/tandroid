// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qj5 {
    public int A;
    public int B;
    public boolean C;
    public final yd2 a;
    public oj5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final gn j;
    public oh6 k;
    public final cza l;
    public int m;
    public final e61 n;
    public pj5 o;
    public boolean p;
    public vub q;
    public vub r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public qj5(yd2 yd2Var) {
        this.a = yd2Var;
        this.l = cza.e(yd2Var);
        this.j = new gn(yd2Var, 0L, 350L, f73.h);
        this.n = new e61(yd2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((pj5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        yd2 yd2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        bb7 bb7Var;
        float f6;
        long[] jArr;
        dga dgaVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            gn gnVar = this.j;
            float d = gnVar.d(z);
            float d2 = gnVar.d(this.i);
            yd2 yd2Var2 = this.a;
            bb7 messageObject = yd2Var2.getMessageObject();
            this.u.rewind();
            float f7 = Float.MAX_VALUE;
            float f8 = Float.MIN_VALUE;
            float f9 = Float.MIN_VALUE;
            int i = 0;
            float f10 = Float.MAX_VALUE;
            while (true) {
                arrayList = this.c;
                if (i >= arrayList.size()) {
                    break;
                }
                pj5 pj5Var = (pj5) arrayList.get(i);
                ImageReceiver imageReceiver = pj5Var.f;
                RadialProgress2 radialProgress2 = pj5Var.I;
                float f11 = this.d + pj5Var.a;
                int i2 = this.e;
                int i3 = pj5Var.b;
                float f12 = d;
                float f13 = d2;
                imageReceiver.i0(f11, i2 + i3, pj5Var.c - r11, pj5Var.d - i3);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!pj5Var.E && pj5Var.M != (max = Math.max(0, pj5Var.L))) {
                        pj5Var.M = max;
                        pj5Var.N = new vub(bm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + pj5Var.a, f7);
                    float min2 = Math.min(this.e + pj5Var.b, f10);
                    f8 = Math.max(this.d + pj5Var.c, f8);
                    f9 = Math.max(this.e + pj5Var.d, f9);
                    RectF rectF2 = bm.P;
                    float f14 = pj5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, pj5Var.b + i4, r9 + pj5Var.c, i4 + pj5Var.d);
                    this.u.addRoundRect(rectF2, pj5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(eyb.We, eyb.Xe, eyb.Ye, eyb.Ze);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.L0;
                float f16 = imageReceiver.N0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.M0;
                float f21 = imageReceiver.O0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean p4 = messageObject.p4();
                int i5 = messageObject.K1;
                if (p4) {
                    rga B = rga.B(i5);
                    long[] t = st5.z().t(pj5Var.H);
                    int f1 = messageObject.f1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        dga dgaVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                bb7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                bb7Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    dga dgaVar3 = (dga) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = dgaVar3.z;
                                    if (arrayList3 != null) {
                                        int size2 = arrayList3.size();
                                        f6 = f8;
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= size2) {
                                                break;
                                            }
                                            Object obj2 = arrayList3.get(i8);
                                            i8++;
                                            int i9 = size2;
                                            TLRPC.Message message = (TLRPC.Message) obj2;
                                            if (message != null && message.id == f1) {
                                                dgaVar2 = dgaVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (dgaVar2 != null) {
                                            break;
                                        }
                                        t = jArr;
                                        i6 = i7;
                                        f8 = f6;
                                    } else {
                                        t = jArr;
                                        i6 = i7;
                                    }
                                }
                                if (dgaVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = bb7Var;
                                f8 = f6;
                            }
                        }
                        dgaVar = dgaVar2;
                    } else {
                        bb7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        dgaVar = null;
                    }
                    if (dgaVar != null && i >= 0 && i < dgaVar.z.size()) {
                        f1 = ((TLRPC.Message) dgaVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(f1) >= 0 || B.d.indexOfKey(f1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.n(true, 1.0f);
                        pj5Var.b(pj5Var.y ? 6 : pj5Var.a());
                    }
                } else {
                    bb7Var = messageObject;
                    f6 = f8;
                    if (xf4.H(i5).U(pj5Var.x)) {
                        pj5Var.b(3);
                    } else {
                        pj5Var.b(pj5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f13) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f19;
                d2 = f13;
                d = f12;
                f7 = f18;
                messageObject = bb7Var;
                f8 = f6;
            }
            float f22 = d;
            float f23 = d2;
            if (f23 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i10 = (int) (f8 - f7);
                int i11 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i10, i11, (int) (f23 * 255.0f), 31);
                this.l.c(canvas, yd2Var2, i10, i11, 1.0f, yd2Var2.bd);
                canvas2 = canvas;
                yd2Var = yd2Var2;
                canvas2.restore();
                canvas2.restore();
                yd2Var.invalidate();
            } else {
                yd2Var = yd2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                pj5 pj5Var2 = (pj5) arrayList.get(i12);
                if (pj5Var2.N != null) {
                    float M = bm.M(11.4f) + pj5Var2.N.c;
                    float M2 = bm.M(17.0f);
                    float M3 = bm.M(5.0f);
                    float f24 = this.d + pj5Var2.a + M3;
                    float f25 = this.e + pj5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (bm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(eyb.p1(1.0f, TLObject.FLAG_30));
                        pj5Var2.N.c(this.d + pj5Var2.a + M3 + bm.M(5.66f), f26 + this.e + pj5Var2.b + M3, 1.0f, -1, canvas2);
                        canvas2.restore();
                        i12++;
                        f23 = f5;
                    }
                }
                f5 = f23;
                i12++;
                f23 = f5;
            }
            if (this.q == null || f22 <= 0.0f) {
                f = 5.66f;
                f2 = 11.32f;
                f3 = 5.0f;
                f4 = f22;
            } else {
                float a = this.n.a(0.05f);
                float M4 = bm.M(28.0f) + this.q.c;
                float M5 = bm.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float y = ds1.y(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(y, ds1.y(f30, M5, 2.0f, f29), jo4.f(f28, M4, 2.0f, f27), jo4.f(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(eyb.p1(f4, 1342177280));
                this.q.c(bm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (yd2Var.getDelegate() == null || !yd2Var.getDelegate().B1(yd2Var, 5)) {
                    oh6 oh6Var = this.k;
                    if (oh6Var != null && !oh6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    oh6 oh6Var2 = this.k;
                    if (oh6Var2 == null) {
                        oh6 oh6Var3 = new oh6();
                        this.k = oh6Var3;
                        oh6Var3.setCallback(yd2Var);
                        this.k.h(eyb.p1(0.1f, -1), eyb.p1(0.3f, -1), eyb.p1(0.35f, -1), eyb.p1(0.8f, -1));
                        oh6 oh6Var4 = this.k;
                        oh6Var4.D = true;
                        oh6Var4.x.setStrokeWidth(bm.O(1.25f));
                    } else if (oh6Var2.c() || this.k.d()) {
                        oh6 oh6Var5 = this.k;
                        oh6Var5.b = -1L;
                        oh6Var5.c = -1L;
                    }
                }
                oh6 oh6Var6 = this.k;
                if (oh6Var6 != null) {
                    oh6Var6.f(rectF);
                    this.k.k(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = yd2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = bm.M(f2) + this.r.c;
            float M7 = bm.M(17.0f);
            float M8 = bm.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(eyb.p1(timeAlpha, TLObject.FLAG_30));
            this.r.c(bm.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
            canvas.restore();
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        canvas.save();
        this.t.rewind();
        this.t.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t);
        canvas.drawColor(TLObject.FLAG_30);
        canvas.restore();
    }

    public final void d(Canvas canvas, float f) {
        ArrayList arrayList;
        if (this.b != null) {
            yd2 yd2Var = this.a;
            int f1 = yd2Var.getMessageObject() != null ? yd2Var.getMessageObject().f1() : 0;
            int i = this.g;
            int i2 = this.h;
            int max = (int) Math.max(1.0f, i > i2 ? 100.0f : (i / i2) * 100.0f);
            int i3 = this.h;
            int i4 = this.g;
            int max2 = (int) Math.max(1.0f, i3 <= i4 ? 100.0f * (i3 / i4) : 100.0f);
            int i5 = 0;
            int i6 = 0;
            while (true) {
                arrayList = this.c;
                if (i5 >= arrayList.size()) {
                    break;
                }
                pj5 pj5Var = (pj5) arrayList.get(i5);
                if (pj5Var.f.D() && pj5Var.f.n() != null) {
                    i6 |= 1 << i5;
                }
                i5++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != f1 || this.y != i6 || this.A != max || this.B != max2) {
                this.y = i6;
                this.z = f1;
                this.A = max;
                this.B = max2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.w = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.w);
                float f2 = max / this.g;
                canvas2.scale(f2, f2);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    pj5 pj5Var2 = (pj5) arrayList.get(i7);
                    pj5Var2.f.i0(pj5Var2.a, pj5Var2.b, pj5Var2.c - r4, pj5Var2.d - r7);
                    pj5Var2.f.h(canvas2, null);
                }
                Utilities.stackBlurBitmap(this.w, 12);
                if (this.x == null) {
                    this.x = new Paint(3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.5f);
                    this.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            if (this.w != null) {
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.scale(this.g / this.w.getWidth(), this.g / this.w.getWidth());
                this.x.setAlpha((int) (f * 255.0f));
                canvas.drawBitmap(this.w, 0.0f, 0.0f, this.x);
                canvas.restore();
            }
        }
    }

    public final pj5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((pj5) arrayList.get(i)).f.H(f, f2)) {
                return (pj5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        cza czaVar = this.l;
        if (czaVar != null) {
            czaVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            pj5 pj5Var = (pj5) arrayList.get(i);
            if (pj5Var.O) {
                pj5Var.O = false;
                pj5Var.f.K();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        pj5 pj5Var;
        yd2 yd2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            pj5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.I;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z2 = true;
                    this.p = z2;
                }
            }
            z2 = false;
            this.p = z2;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            pj5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    pj5Var = this.o;
                    if (pj5Var != null && pj5Var == e2) {
                        yd2Var = this.a;
                        if (yd2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            bb7 messageObject = yd2Var.getMessageObject();
                            if (this.p || !z || e2.I.i.q != 3 || messageObject == null) {
                                sd2 delegate = yd2Var.getDelegate();
                                pj5 pj5Var2 = this.o;
                                ImageReceiver imageReceiver = pj5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = pj5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.c0(yd2Var, messageExtendedMedia);
                            } else if (messageObject.p4()) {
                                rga.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            pj5Var = this.o;
            if (pj5Var != null) {
                yd2Var = this.a;
                if (yd2Var.getDelegate() != null) {
                    bb7 messageObject2 = yd2Var.getMessageObject();
                    if (this.p) {
                    }
                    sd2 delegate2 = yd2Var.getDelegate();
                    pj5 pj5Var22 = this.o;
                    ImageReceiver imageReceiver2 = pj5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = pj5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.c0(yd2Var, messageExtendedMedia2);
                }
            }
            this.p = false;
            this.o = null;
        }
        this.n.c(this.o != null);
        return this.o != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:375:0x0736, code lost:
    
        if (r14 > r3[2]) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0740, code lost:
    
        if (r3[2] > r3[3]) goto L186;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0751  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(bb7 bb7Var) {
        TLRPC.Message message;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        int i;
        float[] fArr;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        float f5;
        int i4;
        int i5;
        int i6;
        TLRPC.Document document;
        TLRPC.PhotoSize x;
        bb7 bb7Var2;
        ArrayList<TLRPC.MessageExtendedMedia> arrayList;
        ArrayList arrayList2;
        ta7 ta7Var;
        qj5 qj5Var = this;
        if (bb7Var == null || (message = bb7Var.k) == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            oj5 oj5Var = qj5Var.b;
            if (oj5Var == null) {
                oj5Var = new oj5();
                oj5Var.a = new ArrayList();
                oj5Var.b = new ArrayList();
                oj5Var.c = new HashMap();
                oj5Var.h = (short) 800;
                oj5Var.i = 814.0f;
                qj5Var.b = oj5Var;
            }
            oj5Var.a.clear();
            qj5Var.b.a.addAll(tL_messageMediaPaidMedia2.extended_media);
            oj5 oj5Var2 = qj5Var.b;
            float f6 = oj5Var2.i;
            ArrayList arrayList3 = oj5Var2.b;
            arrayList3.clear();
            HashMap hashMap = oj5Var2.c;
            hashMap.clear();
            boolean z = false;
            oj5Var2.e = 0;
            ArrayList arrayList4 = oj5Var2.a;
            int size = arrayList4.size();
            if (size == 0) {
                oj5Var2.d = 0;
                oj5Var2.g = 0.0f;
                oj5Var2.f = 0;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                i = 10;
            } else {
                oj5Var2.h = (short) 800;
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                boolean z2 = false;
                float f7 = 1.0f;
                while (i7 < size) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) arrayList4.get(i7);
                    ta7 ta7Var2 = new ta7();
                    ta7Var2.h = i7 == size + (-1) ? true : z;
                    if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                        TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
                        i5 = tL_messageExtendedMediaPreview.w;
                        i6 = tL_messageExtendedMediaPreview.h;
                        i4 = i7;
                    } else {
                        boolean z3 = z;
                        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                            TLRPC.MessageMedia messageMedia2 = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia2).photo;
                                if (photo == null) {
                                    i4 = i7;
                                    x = null;
                                    if (x != null) {
                                        int i8 = x.w;
                                        i6 = x.h;
                                        i5 = i8;
                                    }
                                } else {
                                    i4 = i7;
                                    x = xf4.x(photo.sizes, bm.a1(z3), z3, null, z3);
                                    if (x != null) {
                                    }
                                }
                            } else {
                                i4 = i7;
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia2).document) != null) {
                                    x = xf4.x(document.thumbs, bm.a1(z3), z3, null, z3);
                                    if (x != null) {
                                    }
                                }
                                x = null;
                                if (x != null) {
                                }
                            }
                        } else {
                            i4 = i7;
                        }
                        i5 = 100;
                        i6 = 100;
                    }
                    if (i5 <= 0 || i6 <= 0) {
                        i5 = 50;
                        i6 = 50;
                    }
                    float f8 = i5 / i6;
                    ta7Var2.g = f8;
                    if (f8 > 1.2f) {
                        sb.append("w");
                    } else if (f8 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    float f9 = ta7Var2.g;
                    f7 += f9;
                    if (f9 > 2.0f) {
                        z2 = true;
                    }
                    hashMap.put(messageExtendedMedia, ta7Var2);
                    arrayList3.add(ta7Var2);
                    i7 = i4 + 1;
                    z = false;
                }
                float f10 = 1.0f;
                int M = bm.M(120.0f);
                float M2 = bm.M(120.0f);
                Point point = bm.q;
                int min = (int) (M2 / (Math.min(point.x, point.y) / oj5Var2.h));
                float M3 = bm.M(40.0f);
                float min2 = Math.min(point.x, point.y);
                float f11 = oj5Var2.h;
                int i9 = (int) (M3 / (min2 / f11));
                float f12 = f11 / f6;
                float f13 = f7 / size;
                float M4 = bm.M(100.0f) / f6;
                if (size == 1) {
                    ta7 ta7Var3 = (ta7) arrayList3.get(0);
                    float f14 = ta7Var3.g;
                    short s = oj5Var2.h;
                    if (f14 >= 1.0f) {
                        f4 = s;
                        f5 = ((f4 / f14) / f4) * f6;
                    } else {
                        f4 = s * ((f14 * f6) / f6);
                        f5 = f6;
                    }
                    ta7Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                } else {
                    if (z2) {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                    } else {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                        if (size == 2 || size == 3 || size == 4) {
                            if (size == 2) {
                                ta7 ta7Var4 = (ta7) arrayList3.get(0);
                                ta7 ta7Var5 = (ta7) arrayList3.get(1);
                                String sb2 = sb.toString();
                                if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                    float f15 = ta7Var4.g;
                                    float f16 = ta7Var5.g;
                                    if (f15 - f16 < 0.2d) {
                                        float f17 = oj5Var2.h;
                                        float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                        ta7Var4.a(round, 0, 0, 0, 0, oj5Var2.h, 7);
                                        ta7Var5.a(round, 0, 0, 1, 1, oj5Var2.h, 11);
                                    }
                                }
                                if (sb2.equals("ww") || sb2.equals("qq")) {
                                    int i10 = oj5Var2.h / 2;
                                    float f18 = i10;
                                    float round2 = Math.round(Math.min(f18 / ta7Var4.g, Math.min(f18 / ta7Var5.g, f6))) / f6;
                                    ta7Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                    ta7Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                    oj5Var2.e = 1;
                                } else {
                                    float f19 = oj5Var2.h;
                                    float f20 = ta7Var4.g;
                                    int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / ta7Var5.g) + (1.0f / f20))));
                                    int i11 = oj5Var2.h - max;
                                    if (i11 < min) {
                                        max -= min - i11;
                                    } else {
                                        min = i11;
                                    }
                                    float min3 = Math.min(f6, Math.round(Math.min(min / ta7Var4.g, max / ta7Var5.g))) / f6;
                                    ta7Var4.a(min3, 0, 0, 0, 0, min, 13);
                                    ta7Var5.a(min3, 1, 1, 0, 0, max, 14);
                                    oj5Var2.e = 1;
                                }
                            } else if (size == 3) {
                                ta7 ta7Var6 = (ta7) arrayList3.get(0);
                                ta7 ta7Var7 = (ta7) arrayList3.get(1);
                                ta7 ta7Var8 = (ta7) arrayList3.get(2);
                                if (sb.charAt(0) == 'n') {
                                    float f21 = ta7Var7.g;
                                    float min4 = Math.min(f6 * 0.5f, Math.round((oj5Var2.h * f21) / (ta7Var8.g + f21)));
                                    float f22 = f6 - min4;
                                    int max2 = (int) Math.max(min, Math.min(oj5Var2.h * 0.5f, Math.round(Math.min(ta7Var8.g * min4, ta7Var7.g * f22))));
                                    int round3 = Math.round(Math.min((ta7Var6.g * f6) + i9, oj5Var2.h - max2));
                                    ta7Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                    float f23 = f22 / f6;
                                    ta7Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                    float f24 = min4 / f6;
                                    ta7Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                    short s2 = oj5Var2.h;
                                    ta7Var8.i = s2;
                                    ta7Var6.m = new float[]{f24, f23};
                                    ta7Var7.i = s2 - round3;
                                    ta7Var8.j = round3;
                                    oj5Var2.e = 1;
                                } else {
                                    float round4 = Math.round(Math.min(oj5Var2.h / ta7Var6.g, 0.66f * f6)) / f6;
                                    ta7Var6.a(round4, 0, 1, 0, 0, oj5Var2.h, 7);
                                    int i12 = oj5Var2.h / 2;
                                    float f25 = i12;
                                    float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / ta7Var7.g, f25 / ta7Var8.g))) / f6;
                                    float f26 = min5 < M4 ? M4 : min5;
                                    ta7Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                    ta7Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                    oj5Var2.e = 1;
                                }
                            } else {
                                ta7 ta7Var9 = (ta7) arrayList3.get(0);
                                ta7 ta7Var10 = (ta7) arrayList3.get(1);
                                ta7 ta7Var11 = (ta7) arrayList3.get(2);
                                ta7 ta7Var12 = (ta7) arrayList3.get(3);
                                if (sb.charAt(0) == 'w') {
                                    float round5 = Math.round(Math.min(oj5Var2.h / ta7Var9.g, f6 * 0.66f)) / f6;
                                    ta7Var9.a(round5, 0, 2, 0, 0, oj5Var2.h, 7);
                                    float round6 = Math.round(oj5Var2.h / ((ta7Var10.g + ta7Var11.g) + ta7Var12.g));
                                    float f27 = min;
                                    int max3 = (int) Math.max(f27, Math.min(oj5Var2.h * 0.4f, ta7Var10.g * round6));
                                    int max4 = (int) Math.max(Math.max(f27, oj5Var2.h * 0.33f), ta7Var12.g * round6);
                                    int i13 = (oj5Var2.h - max3) - max4;
                                    if (i13 < bm.M(58.0f)) {
                                        int M5 = bm.M(58.0f) - i13;
                                        i13 = bm.M(58.0f);
                                        int i14 = M5 / 2;
                                        max3 -= i14;
                                        max4 -= M5 - i14;
                                    }
                                    int i15 = max3;
                                    float min6 = Math.min(f6 - round5, round6) / f6;
                                    float f28 = min6 < M4 ? M4 : min6;
                                    ta7Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                    ta7Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                    ta7Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                    oj5Var2.e = 2;
                                } else {
                                    int max5 = Math.max(min, Math.round(f6 / ((1.0f / ta7Var12.g) + ((1.0f / ta7Var11.g) + (1.0f / ta7Var10.g)))));
                                    float f29 = M;
                                    float f30 = max5;
                                    float min7 = Math.min(0.33f, Math.max(f29, f30 / ta7Var10.g) / f6);
                                    float min8 = Math.min(0.33f, Math.max(f29, f30 / ta7Var11.g) / f6);
                                    float f31 = (1.0f - min7) - min8;
                                    int round7 = Math.round(Math.min((ta7Var9.g * f6) + i9, oj5Var2.h - max5));
                                    ta7Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                    ta7Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                    ta7Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                    ta7Var11.i = oj5Var2.h;
                                    ta7Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                    short s3 = oj5Var2.h;
                                    ta7Var12.i = s3;
                                    ta7Var10.i = s3 - round7;
                                    ta7Var11.j = round7;
                                    ta7Var12.j = round7;
                                    ta7Var9.m = new float[]{min7, min8, f31};
                                    oj5Var2.e = 1;
                                }
                            }
                        }
                    }
                    int size2 = arrayList3.size();
                    float[] fArr2 = new float[size2];
                    int i16 = 0;
                    while (i16 < size) {
                        if (f13 > 1.1f) {
                            f3 = f10;
                            fArr2[i16] = Math.max(f3, ((ta7) arrayList3.get(i16)).g);
                        } else {
                            f3 = f10;
                            fArr2[i16] = Math.min(f3, ((ta7) arrayList3.get(i16)).g);
                        }
                        fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                        i16++;
                        f10 = f3;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (int i17 = 1; i17 < size2; i17++) {
                        int i18 = size2 - i17;
                        if (i17 <= 3 && i18 <= 3) {
                            float a = oj5Var2.a(0, i17, fArr2);
                            float a2 = oj5Var2.a(i17, size2, fArr2);
                            nj5 nj5Var = new nj5();
                            nj5Var.a = new int[]{i17, i18};
                            nj5Var.b = new float[]{a, a2};
                            arrayList5.add(nj5Var);
                        }
                    }
                    int i19 = 1;
                    while (i19 < size2 - 1) {
                        int i20 = 1;
                        while (true) {
                            int i21 = size2 - i19;
                            if (i20 < i21) {
                                int i22 = i21 - i20;
                                if (i19 <= 3) {
                                    if (i20 <= (f13 < 0.85f ? 4 : 3) && i22 <= 3) {
                                        float a3 = oj5Var2.a(0, i19, fArr2);
                                        int i23 = i19 + i20;
                                        float a4 = oj5Var2.a(i19, i23, fArr2);
                                        float a5 = oj5Var2.a(i23, size2, fArr2);
                                        nj5 nj5Var2 = new nj5();
                                        nj5Var2.a = new int[]{i19, i20, i22};
                                        i3 = i19;
                                        nj5Var2.b = new float[]{a3, a4, a5};
                                        arrayList5.add(nj5Var2);
                                        i20++;
                                        i19 = i3;
                                    }
                                }
                                i3 = i19;
                                i20++;
                                i19 = i3;
                            }
                        }
                        i19++;
                    }
                    for (int i24 = 1; i24 < size2 - 2; i24++) {
                        int i25 = 1;
                        while (true) {
                            int i26 = size2 - i24;
                            if (i25 < i26) {
                                int i27 = 1;
                                while (true) {
                                    int i28 = i26 - i25;
                                    if (i27 < i28) {
                                        int i29 = i28 - i27;
                                        if (i24 > 3 || i25 > 3 || i27 > 3 || i29 > 3) {
                                            i2 = i26;
                                        } else {
                                            i2 = i26;
                                            float a6 = oj5Var2.a(0, i24, fArr2);
                                            int i30 = i24 + i25;
                                            float a7 = oj5Var2.a(i24, i30, fArr2);
                                            int i31 = i30 + i27;
                                            float a8 = oj5Var2.a(i30, i31, fArr2);
                                            float a9 = oj5Var2.a(i31, size2, fArr2);
                                            nj5 nj5Var3 = new nj5();
                                            nj5Var3.a = new int[]{i24, i25, i27, i29};
                                            nj5Var3.b = new float[]{a6, a7, a8, a9};
                                            arrayList5.add(nj5Var3);
                                        }
                                        i27++;
                                        i26 = i2;
                                    }
                                }
                                i25++;
                            }
                        }
                    }
                    float f32 = (oj5Var2.h / 3) << 2;
                    nj5 nj5Var4 = null;
                    float f33 = 0.0f;
                    int i32 = 0;
                    while (i32 < arrayList5.size()) {
                        nj5 nj5Var5 = (nj5) arrayList5.get(i32);
                        float f34 = Float.MAX_VALUE;
                        float f35 = f32;
                        int i33 = 0;
                        float f36 = 0.0f;
                        while (true) {
                            float[] fArr3 = nj5Var5.b;
                            fArr = fArr2;
                            if (i33 >= fArr3.length) {
                                break;
                            }
                            float f37 = fArr3[i33];
                            f36 += f37;
                            if (f37 < f34) {
                                f34 = f37;
                            }
                            i33++;
                            fArr2 = fArr;
                        }
                        float abs = Math.abs(f36 - f35);
                        int[] iArr = nj5Var5.a;
                        if (iArr.length > 1) {
                            int i34 = iArr[0];
                            int i35 = iArr[1];
                            if (i34 <= i35) {
                                f = abs;
                                if (iArr.length > 2) {
                                }
                                if (iArr.length > 3) {
                                }
                            } else {
                                f = abs;
                            }
                            f2 = f * 1.2f;
                            if (f34 < min) {
                                f2 *= 1.5f;
                            }
                            if (nj5Var4 != null || f2 < f33) {
                                f33 = f2;
                                nj5Var4 = nj5Var5;
                            }
                            i32++;
                            f32 = f35;
                            fArr2 = fArr;
                        } else {
                            f = abs;
                        }
                        f2 = f;
                        if (f34 < min) {
                        }
                        if (nj5Var4 != null) {
                        }
                        f33 = f2;
                        nj5Var4 = nj5Var5;
                        i32++;
                        f32 = f35;
                        fArr2 = fArr;
                    }
                    float[] fArr4 = fArr2;
                    if (nj5Var4 == null) {
                        i = 10;
                        qj5Var = this;
                    } else {
                        int[] iArr2 = nj5Var4.a;
                        int i36 = 0;
                        int i37 = 0;
                        while (i36 < iArr2.length) {
                            int i38 = iArr2[i36];
                            float f38 = nj5Var4.b[i36];
                            int i39 = oj5Var2.h;
                            int i40 = i38 - 1;
                            oj5Var2.e = Math.max(oj5Var2.e, i40);
                            ta7 ta7Var13 = null;
                            int i41 = 0;
                            while (i41 < i38) {
                                int i42 = (int) (fArr4[i37] * f38);
                                i39 -= i42;
                                ta7 ta7Var14 = (ta7) arrayList3.get(i37);
                                int i43 = i36 == 0 ? 4 : 0;
                                nj5 nj5Var6 = nj5Var4;
                                if (i36 == iArr2.length - 1) {
                                    i43 |= 8;
                                }
                                if (i41 == 0) {
                                    i43 |= 1;
                                }
                                if (i41 == i40) {
                                    i43 |= 2;
                                    ta7Var13 = ta7Var14;
                                }
                                int i44 = i41;
                                ta7Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                i37++;
                                i41 = i44 + 1;
                                nj5Var4 = nj5Var6;
                            }
                            ta7Var13.e += i39;
                            ta7Var13.i += i39;
                            i36++;
                            nj5Var4 = nj5Var4;
                        }
                    }
                }
                for (int i45 = 0; i45 < size; i45++) {
                    ta7 ta7Var15 = (ta7) arrayList3.get(i45);
                    if (ta7Var15.b == oj5Var2.e || (ta7Var15.l & 2) != 0) {
                        ta7Var15.i += sv7.d3;
                    }
                    if ((ta7Var15.l & 1) != 0) {
                        ta7Var15.k = true;
                    }
                    if (ta7Var15.k) {
                        int i46 = ta7Var15.i;
                        if (i46 != 1000) {
                            ta7Var15.i = i46 + sv7.s1;
                        }
                        ta7Var15.e += sv7.s1;
                    } else if ((ta7Var15.l & 2) != 0) {
                        int i47 = ta7Var15.i;
                        if (i47 != 1000) {
                            ta7Var15.i = i47 - 108;
                        } else {
                            int i48 = ta7Var15.j;
                            if (i48 != 0) {
                                ta7Var15.j = i48 + sv7.s1;
                            }
                        }
                    }
                }
                int i49 = 0;
                while (i49 < size) {
                    ta7 ta7Var16 = (ta7) arrayList3.get(i49);
                    if (ta7Var16.a == 0) {
                        ta7Var16.i += sv7.d3;
                    }
                    if ((ta7Var16.l & 2) != 0) {
                        ta7Var16.k = true;
                    }
                    oj5Var2.e = Math.max(oj5Var2.e, (int) ta7Var16.b);
                    oj5Var2.f = Math.max(oj5Var2.f, (int) ta7Var16.d);
                    byte b = ta7Var16.c;
                    byte b2 = ta7Var16.d;
                    byte b3 = ta7Var16.a;
                    int i50 = (b2 - b) + 1;
                    float[] fArr5 = new float[i50];
                    Arrays.fill(fArr5, 0.0f);
                    int size3 = arrayList3.size();
                    int i51 = 0;
                    while (i51 < size3) {
                        ta7 ta7Var17 = (ta7) arrayList3.get(i51);
                        if (ta7Var17 != ta7Var16 && ta7Var17.b < b3) {
                            int min9 = Math.min((int) ta7Var17.d, (int) b2) - b;
                            int max6 = Math.max(ta7Var17.c - b, 0);
                            while (max6 <= min9) {
                                fArr5[max6] = fArr5[max6] + ta7Var17.e;
                                max6++;
                                i49 = i49;
                            }
                        }
                        i51++;
                        i49 = i49;
                    }
                    int i52 = i49;
                    float f39 = 0.0f;
                    for (int i53 = 0; i53 < i50; i53++) {
                        float f40 = fArr5[i53];
                        if (f39 < f40) {
                            f39 = f40;
                        }
                    }
                    ta7Var16.o = f39;
                    i49 = i52 + 1;
                }
                for (int i54 = 0; i54 < size; i54++) {
                    ta7 ta7Var18 = (ta7) arrayList3.get(i54);
                    byte b4 = ta7Var18.c;
                    int i55 = oj5Var2.e + 1;
                    float[] fArr6 = new float[i55];
                    Arrays.fill(fArr6, 0.0f);
                    int size4 = arrayList3.size();
                    for (int i56 = 0; i56 < size4; i56++) {
                        ta7 ta7Var19 = (ta7) arrayList3.get(i56);
                        if (ta7Var19 != ta7Var18 && ta7Var19.d < b4) {
                            for (int i57 = ta7Var19.a; i57 <= ta7Var19.b; i57++) {
                                fArr6[i57] = fArr6[i57] + ta7Var19.f;
                            }
                        }
                    }
                    float f41 = 0.0f;
                    for (int i58 = 0; i58 < i55; i58++) {
                        float f42 = fArr6[i58];
                        if (f41 < f42) {
                            f41 = f42;
                        }
                    }
                    ta7Var18.n = f41;
                }
                int[] iArr3 = new int[10];
                Arrays.fill(iArr3, 0);
                int size5 = arrayList3.size();
                for (int i59 = 0; i59 < size5; i59++) {
                    ta7 ta7Var20 = (ta7) arrayList3.get(i59);
                    int i60 = ta7Var20.e;
                    for (int i61 = ta7Var20.c; i61 <= ta7Var20.d; i61++) {
                        iArr3[i61] = iArr3[i61] + i60;
                    }
                }
                int i62 = iArr3[0];
                for (int i63 = 1; i63 < 10; i63++) {
                    int i64 = iArr3[i63];
                    if (i62 < i64) {
                        i62 = i64;
                    }
                }
                oj5Var2.d = i62;
                float[] fArr7 = new float[10];
                Arrays.fill(fArr7, 0.0f);
                int size6 = arrayList3.size();
                for (int i65 = 0; i65 < size6; i65++) {
                    ta7 ta7Var21 = (ta7) arrayList3.get(i65);
                    float f43 = ta7Var21.f;
                    for (int i66 = ta7Var21.a; i66 <= ta7Var21.b; i66++) {
                        fArr7[i66] = fArr7[i66] + f43;
                    }
                }
                float f44 = fArr7[0];
                i = 10;
                for (int i67 = 1; i67 < 10; i67++) {
                    float f45 = fArr7[i67];
                    if (f44 < f45) {
                        f44 = f45;
                    }
                }
                oj5Var2.g = f44;
                qj5Var = this;
            }
            int i68 = qj5Var.m;
            yd2 yd2Var = qj5Var.a;
            if (i68 > 0) {
                qj5Var.f = i68;
                bb7Var2 = bb7Var;
            } else {
                if (bm.R1()) {
                    qj5Var.f = bm.R0() - bm.M(122.0f);
                    bb7Var2 = bb7Var;
                } else {
                    bb7Var2 = bb7Var;
                    qj5Var.f = Math.min(yd2Var.getParentWidth(), bm.q.y) - bm.M((yd2Var.U(bb7Var2) ? i : 0) + 64);
                }
                if (yd2Var.d3()) {
                    qj5Var.f -= bm.M(52.0f);
                }
            }
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia3 = tL_messageMediaPaidMedia;
            int i69 = 0;
            while (true) {
                int size7 = tL_messageMediaPaidMedia3.extended_media.size();
                arrayList = tL_messageMediaPaidMedia3.extended_media;
                arrayList2 = qj5Var.c;
                if (i69 >= size7) {
                    break;
                }
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = arrayList.get(i69);
                pj5 pj5Var = i69 >= arrayList2.size() ? null : (pj5) arrayList2.get(i69);
                if (pj5Var == null) {
                    oj5 oj5Var3 = qj5Var.b;
                    if (messageExtendedMedia2 == null) {
                        oj5Var3.getClass();
                        ta7Var = null;
                    } else {
                        ta7Var = (ta7) oj5Var3.c.get(messageExtendedMedia2);
                    }
                    pj5 pj5Var2 = new pj5(yd2Var, bb7Var2, messageExtendedMedia2, tL_messageMediaPaidMedia3.extended_media.size() != 1, (int) ((ta7Var.e / 1000.0f) * qj5Var.f), (int) (ta7Var.f * qj5Var.b.i));
                    String str = messageExtendedMedia2.attachPath;
                    if (str != null) {
                        pj5Var2.H = str;
                    } else if (tL_messageMediaPaidMedia3.extended_media.size() == 1) {
                        TLRPC.Message message2 = bb7Var2.k;
                        pj5Var2.H = message2 != null ? message2.attachPath : null;
                    }
                    if (!TextUtils.isEmpty(pj5Var2.H)) {
                        lt3.q(yd2Var.d6).a(pj5Var2.H, bb7Var2, pj5Var2);
                        if (bb7Var2.p4()) {
                            pj5Var2.I.n(false, messageExtendedMedia2.uploadProgress);
                        }
                    }
                    if (yd2Var.O0 && !pj5Var2.O) {
                        pj5Var2.O = true;
                        pj5Var2.f.I();
                    }
                    arrayList2.add(pj5Var2);
                } else {
                    pj5Var.c(messageExtendedMedia2, bb7Var2);
                }
                i69++;
            }
            int size8 = arrayList.size();
            while (size8 < arrayList2.size()) {
                pj5 pj5Var3 = size8 >= arrayList2.size() ? null : (pj5) arrayList2.get(size8);
                if (pj5Var3 != null) {
                    if (pj5Var3.O) {
                        pj5Var3.O = false;
                        pj5Var3.f.K();
                    }
                    arrayList2.remove(size8);
                    size8--;
                }
                size8++;
            }
            i(bb7Var);
            oj5 oj5Var4 = qj5Var.b;
            qj5Var.g = (int) ((oj5Var4.d / 1000.0f) * qj5Var.f);
            qj5Var.h = (int) (oj5Var4.g * oj5Var4.i);
            if (qj5Var.i) {
                vub vubVar = new vub(k9b.c1(false, ii6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, bm.o());
                qj5Var.q = vubVar;
                if (vubVar.c > qj5Var.g - bm.M(30.0f)) {
                    qj5Var.q = new vub(k9b.c1(false, ii6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, bm.o());
                }
            }
            if (qj5Var.r == null || qj5Var.s != tL_messageMediaPaidMedia3.stars_amount) {
                long j = tL_messageMediaPaidMedia3.stars_amount;
                qj5Var.s = j;
                qj5Var.r = new vub(k9b.V0(ii6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, bm.o());
            }
        }
    }

    public final void i(bb7 bb7Var) {
        float f;
        boolean z;
        boolean z2;
        int i;
        yd2 yd2Var = this.a;
        boolean z3 = false;
        boolean z4 = yd2Var.mb > 0 || (yd2Var.w1 && !TextUtils.isEmpty(bb7Var.z));
        boolean z5 = ((yd2Var.w1 || TextUtils.isEmpty(bb7Var.z)) && yd2Var.O.p && !yd2Var.C7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (bm.R1()) {
                this.f = bm.R0() - bm.M(122.0f);
            } else {
                this.f = Math.min(yd2Var.getParentWidth(), bm.q.y) - bm.M((yd2Var.U(bb7Var) ? 10 : 0) + 64);
            }
            if (yd2Var.d3()) {
                this.f -= bm.M(52.0f);
            }
            f = 1.0f;
        }
        oj5 oj5Var = this.b;
        this.g = (int) ((oj5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (oj5Var.g * oj5Var.i);
        this.i = false;
        int M = bm.M(1.0f);
        int M2 = bm.M(4.0f);
        char c = 2;
        int M3 = bm.M(r11 - (hoa.U0 > 2 ? 2 : 0));
        int min = Math.min(bm.M(3.0f), M3);
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            ta7 ta7Var = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            pj5 pj5Var = (pj5) arrayList.get(i3);
            oj5 oj5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = pj5Var.G;
            boolean z6 = z3;
            ImageReceiver imageReceiver = pj5Var.f;
            if (messageExtendedMedia == null) {
                oj5Var2.getClass();
            } else {
                ta7Var = (ta7) oj5Var2.c.get(messageExtendedMedia);
            }
            if (ta7Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (ta7Var.o / f3) * f;
                float f5 = this.f;
                int i4 = (int) (f4 * f5);
                z = z4;
                float f6 = ta7Var.n;
                float f7 = this.b.i;
                int i5 = (int) (f6 * f7);
                int i6 = (int) ((ta7Var.e / f3) * f * f5);
                int i7 = (int) (ta7Var.f * f7);
                int i8 = i6;
                int i9 = ta7Var.l;
                if ((i9 & 1) == 0) {
                    i4 += M;
                    i8 -= M;
                }
                if ((i9 & 4) == 0) {
                    i5 += M;
                    i7 -= M;
                }
                int i10 = i5;
                int i11 = i7;
                if ((i9 & 2) == 0) {
                    i8 -= M;
                }
                int i12 = i8;
                if ((i9 & 8) == 0) {
                    i11 -= M;
                }
                z2 = z5;
                int i13 = i11;
                pj5Var.a = i4;
                pj5Var.b = i10;
                i = M;
                pj5Var.c = i4 + i12;
                pj5Var.d = i10 + i13;
                imageReceiver.i0(i4, i10, i12, i13);
                int i14 = ta7Var.l;
                int i15 = i14 & 4;
                int i16 = (i15 == 0 || (i14 & 1) == 0 || z) ? M2 : M3;
                int i17 = (i15 == 0 || (i14 & 2) == 0 || z) ? M2 : M3;
                int i18 = i14 & 8;
                int i19 = (i18 == 0 || (i14 & 1) == 0 || z2) ? M2 : M3;
                int i20 = (i18 == 0 || (i14 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (bb7Var.Q3()) {
                        i20 = M2;
                    } else {
                        i19 = M2;
                    }
                }
                if (!z && yd2Var.E) {
                    if (bb7Var.Q3()) {
                        i17 = min;
                    } else {
                        i16 = min;
                    }
                }
                imageReceiver.r0(i16, i17, i20, i19);
                float[] fArr = pj5Var.s;
                float f8 = i16;
                fArr[1] = f8;
                fArr[z6 ? 1 : 0] = f8;
                float f9 = i17;
                fArr[3] = f9;
                fArr[c2] = f9;
                float f10 = i20;
                fArr[5] = f10;
                fArr[4] = f10;
                float f11 = i19;
                fArr[7] = f11;
                fArr[6] = f11;
                if (bb7Var != null && bb7Var.p4()) {
                    pj5Var.b(3);
                }
                this.i = (this.i || pj5Var.h) ? true : z6 ? 1 : 0;
            }
            i3++;
            f2 = f3;
            c = c2;
            z3 = z6 ? 1 : 0;
            z4 = z;
            M = i;
            z5 = z2;
        }
        boolean z7 = z3;
        if (this.i) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = bb7Var == null ? null : (TLRPC.TL_messageMediaPaidMedia) bb7Var.k.media;
            if (tL_messageMediaPaidMedia != null) {
                vub vubVar = new vub(k9b.c1(z7, ii6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, bm.o());
                this.q = vubVar;
                if (vubVar.c > this.g - bm.M(30.0f)) {
                    this.q = new vub(k9b.c1(false, ii6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, bm.o());
                }
            }
        }
    }
}
