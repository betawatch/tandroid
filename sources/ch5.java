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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ch5 {
    public int A;
    public int B;
    public boolean C;
    public final md2 a;
    public ah5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final um j;
    public we6 k;
    public final eva l;
    public int m;
    public final u51 n;
    public bh5 o;
    public boolean p;
    public nqb q;
    public nqb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public ch5(md2 md2Var) {
        this.a = md2Var;
        this.l = eva.e(md2Var);
        this.j = new um(md2Var, 0L, 350L, k63.h);
        this.n = new u51(md2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((bh5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        md2 md2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        u87 u87Var;
        float f6;
        long[] jArr;
        pca pcaVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            um umVar = this.j;
            float d = umVar.d(z);
            float d2 = umVar.d(this.i);
            md2 md2Var2 = this.a;
            u87 messageObject = md2Var2.getMessageObject();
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
                bh5 bh5Var = (bh5) arrayList.get(i);
                ImageReceiver imageReceiver = bh5Var.f;
                RadialProgress2 radialProgress2 = bh5Var.I;
                float f11 = this.d + bh5Var.a;
                int i2 = this.e;
                int i3 = bh5Var.b;
                float f12 = d;
                float f13 = d2;
                imageReceiver.i0(f11, i2 + i3, bh5Var.c - r11, bh5Var.d - i3);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!bh5Var.E && bh5Var.M != (max = Math.max(0, bh5Var.L))) {
                        bh5Var.M = max;
                        bh5Var.N = new nqb(pl.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + bh5Var.a, f7);
                    float min2 = Math.min(this.e + bh5Var.b, f10);
                    f8 = Math.max(this.d + bh5Var.c, f8);
                    f9 = Math.max(this.e + bh5Var.d, f9);
                    RectF rectF2 = pl.P;
                    float f14 = bh5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, bh5Var.b + i4, r9 + bh5Var.c, i4 + bh5Var.d);
                    this.u.addRoundRect(rectF2, bh5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(wtb.cf, wtb.df, wtb.ef, wtb.ff);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.L0;
                float f16 = imageReceiver.N0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.M0;
                float f21 = imageReceiver.O0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean o4 = messageObject.o4();
                int i5 = messageObject.K1;
                if (o4) {
                    dda B = dda.B(i5);
                    long[] t = dr5.z().t(bh5Var.H);
                    int f1 = messageObject.f1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        pca pcaVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                u87Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                u87Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    pca pcaVar3 = (pca) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = pcaVar3.z;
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
                                                pcaVar2 = pcaVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (pcaVar2 != null) {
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
                                if (pcaVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = u87Var;
                                f8 = f6;
                            }
                        }
                        pcaVar = pcaVar2;
                    } else {
                        u87Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        pcaVar = null;
                    }
                    if (pcaVar != null && i >= 0 && i < pcaVar.z.size()) {
                        f1 = ((TLRPC.Message) pcaVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(f1) >= 0 || B.d.indexOfKey(f1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.o(true, 1.0f);
                        bh5Var.b(bh5Var.y ? 6 : bh5Var.a());
                    }
                } else {
                    u87Var = messageObject;
                    f6 = f8;
                    if (qe4.H(i5).U(bh5Var.x)) {
                        bh5Var.b(3);
                    } else {
                        bh5Var.b(bh5Var.a());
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
                messageObject = u87Var;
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
                this.l.c(canvas, md2Var2, i10, i11, 1.0f, md2Var2.Xc);
                canvas2 = canvas;
                md2Var = md2Var2;
                canvas2.restore();
                canvas2.restore();
                md2Var.invalidate();
            } else {
                md2Var = md2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                bh5 bh5Var2 = (bh5) arrayList.get(i12);
                if (bh5Var2.N != null) {
                    float M = pl.M(11.4f) + bh5Var2.N.c;
                    float M2 = pl.M(17.0f);
                    float M3 = pl.M(5.0f);
                    float f24 = this.d + bh5Var2.a + M3;
                    float f25 = this.e + bh5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (pl.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(wtb.p1(1.0f, TLObject.FLAG_30));
                        bh5Var2.N.c(this.d + bh5Var2.a + M3 + pl.M(5.66f), f26 + this.e + bh5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = pl.M(28.0f) + this.q.c;
                float M5 = pl.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float z3 = dq1.z(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(z3, dq1.z(f30, M5, 2.0f, f29), en4.e(f28, M4, 2.0f, f27), en4.e(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(wtb.p1(f4, 1342177280));
                this.q.c(pl.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (md2Var.getDelegate() == null || !md2Var.getDelegate().k1(md2Var, 5)) {
                    we6 we6Var = this.k;
                    if (we6Var != null && !we6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    we6 we6Var2 = this.k;
                    if (we6Var2 == null) {
                        we6 we6Var3 = new we6();
                        this.k = we6Var3;
                        we6Var3.setCallback(md2Var);
                        this.k.g(wtb.p1(0.1f, -1), wtb.p1(0.3f, -1), wtb.p1(0.35f, -1), wtb.p1(0.8f, -1));
                        we6 we6Var4 = this.k;
                        we6Var4.D = true;
                        we6Var4.x.setStrokeWidth(pl.O(1.25f));
                    } else if (we6Var2.c() || this.k.d()) {
                        we6 we6Var5 = this.k;
                        we6Var5.b = -1L;
                        we6Var5.c = -1L;
                    }
                }
                we6 we6Var6 = this.k;
                if (we6Var6 != null) {
                    we6Var6.e(rectF);
                    this.k.j(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = md2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = pl.M(f2) + this.r.c;
            float M7 = pl.M(17.0f);
            float M8 = pl.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(wtb.p1(timeAlpha, TLObject.FLAG_30));
            this.r.c(pl.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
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
            md2 md2Var = this.a;
            int f1 = md2Var.getMessageObject() != null ? md2Var.getMessageObject().f1() : 0;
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
                bh5 bh5Var = (bh5) arrayList.get(i5);
                if (bh5Var.f.D() && bh5Var.f.n() != null) {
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
                    bh5 bh5Var2 = (bh5) arrayList.get(i7);
                    bh5Var2.f.i0(bh5Var2.a, bh5Var2.b, bh5Var2.c - r4, bh5Var2.d - r7);
                    bh5Var2.f.h(canvas2, null);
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

    public final bh5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((bh5) arrayList.get(i)).f.H(f, f2)) {
                return (bh5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        eva evaVar = this.l;
        if (evaVar != null) {
            evaVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            bh5 bh5Var = (bh5) arrayList.get(i);
            if (bh5Var.O) {
                bh5Var.O = false;
                bh5Var.f.K();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        bh5 bh5Var;
        md2 md2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            bh5 e = e(x, y);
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
            bh5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    bh5Var = this.o;
                    if (bh5Var != null && bh5Var == e2) {
                        md2Var = this.a;
                        if (md2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            u87 messageObject = md2Var.getMessageObject();
                            if (this.p || !z || e2.I.i.q != 3 || messageObject == null) {
                                gd2 delegate = md2Var.getDelegate();
                                bh5 bh5Var2 = this.o;
                                ImageReceiver imageReceiver = bh5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = bh5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(md2Var, messageExtendedMedia);
                            } else if (messageObject.o4()) {
                                dda.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            bh5Var = this.o;
            if (bh5Var != null) {
                md2Var = this.a;
                if (md2Var.getDelegate() != null) {
                    u87 messageObject2 = md2Var.getMessageObject();
                    if (this.p) {
                    }
                    gd2 delegate2 = md2Var.getDelegate();
                    bh5 bh5Var22 = this.o;
                    ImageReceiver imageReceiver2 = bh5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = bh5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(md2Var, messageExtendedMedia2);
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
    public final void h(u87 u87Var) {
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
        u87 u87Var2;
        ArrayList<TLRPC.MessageExtendedMedia> arrayList;
        ArrayList arrayList2;
        m87 m87Var;
        ch5 ch5Var = this;
        if (u87Var == null || (message = u87Var.k) == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            ah5 ah5Var = ch5Var.b;
            if (ah5Var == null) {
                ah5Var = new ah5();
                ah5Var.a = new ArrayList();
                ah5Var.b = new ArrayList();
                ah5Var.c = new HashMap();
                ah5Var.h = (short) 800;
                ah5Var.i = 814.0f;
                ch5Var.b = ah5Var;
            }
            ah5Var.a.clear();
            ch5Var.b.a.addAll(tL_messageMediaPaidMedia2.extended_media);
            ah5 ah5Var2 = ch5Var.b;
            float f6 = ah5Var2.i;
            ArrayList arrayList3 = ah5Var2.b;
            arrayList3.clear();
            HashMap hashMap = ah5Var2.c;
            hashMap.clear();
            boolean z = false;
            ah5Var2.e = 0;
            ArrayList arrayList4 = ah5Var2.a;
            int size = arrayList4.size();
            if (size == 0) {
                ah5Var2.d = 0;
                ah5Var2.g = 0.0f;
                ah5Var2.f = 0;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                i = 10;
            } else {
                ah5Var2.h = (short) 800;
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                boolean z2 = false;
                float f7 = 1.0f;
                while (i7 < size) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) arrayList4.get(i7);
                    m87 m87Var2 = new m87();
                    m87Var2.h = i7 == size + (-1) ? true : z;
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
                                    x = qe4.x(photo.sizes, pl.Z0(z3), z3, null, z3);
                                    if (x != null) {
                                    }
                                }
                            } else {
                                i4 = i7;
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia2).document) != null) {
                                    x = qe4.x(document.thumbs, pl.Z0(z3), z3, null, z3);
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
                    m87Var2.g = f8;
                    if (f8 > 1.2f) {
                        sb.append("w");
                    } else if (f8 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    float f9 = m87Var2.g;
                    f7 += f9;
                    if (f9 > 2.0f) {
                        z2 = true;
                    }
                    hashMap.put(messageExtendedMedia, m87Var2);
                    arrayList3.add(m87Var2);
                    i7 = i4 + 1;
                    z = false;
                }
                float f10 = 1.0f;
                int M = pl.M(120.0f);
                float M2 = pl.M(120.0f);
                Point point = pl.q;
                int min = (int) (M2 / (Math.min(point.x, point.y) / ah5Var2.h));
                float M3 = pl.M(40.0f);
                float min2 = Math.min(point.x, point.y);
                float f11 = ah5Var2.h;
                int i9 = (int) (M3 / (min2 / f11));
                float f12 = f11 / f6;
                float f13 = f7 / size;
                float M4 = pl.M(100.0f) / f6;
                if (size == 1) {
                    m87 m87Var3 = (m87) arrayList3.get(0);
                    float f14 = m87Var3.g;
                    short s = ah5Var2.h;
                    if (f14 >= 1.0f) {
                        f4 = s;
                        f5 = ((f4 / f14) / f4) * f6;
                    } else {
                        f4 = s * ((f14 * f6) / f6);
                        f5 = f6;
                    }
                    m87Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                } else {
                    if (z2) {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                    } else {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                        if (size == 2 || size == 3 || size == 4) {
                            if (size == 2) {
                                m87 m87Var4 = (m87) arrayList3.get(0);
                                m87 m87Var5 = (m87) arrayList3.get(1);
                                String sb2 = sb.toString();
                                if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                    float f15 = m87Var4.g;
                                    float f16 = m87Var5.g;
                                    if (f15 - f16 < 0.2d) {
                                        float f17 = ah5Var2.h;
                                        float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                        m87Var4.a(round, 0, 0, 0, 0, ah5Var2.h, 7);
                                        m87Var5.a(round, 0, 0, 1, 1, ah5Var2.h, 11);
                                    }
                                }
                                if (sb2.equals("ww") || sb2.equals("qq")) {
                                    int i10 = ah5Var2.h / 2;
                                    float f18 = i10;
                                    float round2 = Math.round(Math.min(f18 / m87Var4.g, Math.min(f18 / m87Var5.g, f6))) / f6;
                                    m87Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                    m87Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                    ah5Var2.e = 1;
                                } else {
                                    float f19 = ah5Var2.h;
                                    float f20 = m87Var4.g;
                                    int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / m87Var5.g) + (1.0f / f20))));
                                    int i11 = ah5Var2.h - max;
                                    if (i11 < min) {
                                        max -= min - i11;
                                    } else {
                                        min = i11;
                                    }
                                    float min3 = Math.min(f6, Math.round(Math.min(min / m87Var4.g, max / m87Var5.g))) / f6;
                                    m87Var4.a(min3, 0, 0, 0, 0, min, 13);
                                    m87Var5.a(min3, 1, 1, 0, 0, max, 14);
                                    ah5Var2.e = 1;
                                }
                            } else if (size == 3) {
                                m87 m87Var6 = (m87) arrayList3.get(0);
                                m87 m87Var7 = (m87) arrayList3.get(1);
                                m87 m87Var8 = (m87) arrayList3.get(2);
                                if (sb.charAt(0) == 'n') {
                                    float f21 = m87Var7.g;
                                    float min4 = Math.min(f6 * 0.5f, Math.round((ah5Var2.h * f21) / (m87Var8.g + f21)));
                                    float f22 = f6 - min4;
                                    int max2 = (int) Math.max(min, Math.min(ah5Var2.h * 0.5f, Math.round(Math.min(m87Var8.g * min4, m87Var7.g * f22))));
                                    int round3 = Math.round(Math.min((m87Var6.g * f6) + i9, ah5Var2.h - max2));
                                    m87Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                    float f23 = f22 / f6;
                                    m87Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                    float f24 = min4 / f6;
                                    m87Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                    short s2 = ah5Var2.h;
                                    m87Var8.i = s2;
                                    m87Var6.m = new float[]{f24, f23};
                                    m87Var7.i = s2 - round3;
                                    m87Var8.j = round3;
                                    ah5Var2.e = 1;
                                } else {
                                    float round4 = Math.round(Math.min(ah5Var2.h / m87Var6.g, 0.66f * f6)) / f6;
                                    m87Var6.a(round4, 0, 1, 0, 0, ah5Var2.h, 7);
                                    int i12 = ah5Var2.h / 2;
                                    float f25 = i12;
                                    float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / m87Var7.g, f25 / m87Var8.g))) / f6;
                                    float f26 = min5 < M4 ? M4 : min5;
                                    m87Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                    m87Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                    ah5Var2.e = 1;
                                }
                            } else {
                                m87 m87Var9 = (m87) arrayList3.get(0);
                                m87 m87Var10 = (m87) arrayList3.get(1);
                                m87 m87Var11 = (m87) arrayList3.get(2);
                                m87 m87Var12 = (m87) arrayList3.get(3);
                                if (sb.charAt(0) == 'w') {
                                    float round5 = Math.round(Math.min(ah5Var2.h / m87Var9.g, f6 * 0.66f)) / f6;
                                    m87Var9.a(round5, 0, 2, 0, 0, ah5Var2.h, 7);
                                    float round6 = Math.round(ah5Var2.h / ((m87Var10.g + m87Var11.g) + m87Var12.g));
                                    float f27 = min;
                                    int max3 = (int) Math.max(f27, Math.min(ah5Var2.h * 0.4f, m87Var10.g * round6));
                                    int max4 = (int) Math.max(Math.max(f27, ah5Var2.h * 0.33f), m87Var12.g * round6);
                                    int i13 = (ah5Var2.h - max3) - max4;
                                    if (i13 < pl.M(58.0f)) {
                                        int M5 = pl.M(58.0f) - i13;
                                        i13 = pl.M(58.0f);
                                        int i14 = M5 / 2;
                                        max3 -= i14;
                                        max4 -= M5 - i14;
                                    }
                                    int i15 = max3;
                                    float min6 = Math.min(f6 - round5, round6) / f6;
                                    float f28 = min6 < M4 ? M4 : min6;
                                    m87Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                    m87Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                    m87Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                    ah5Var2.e = 2;
                                } else {
                                    int max5 = Math.max(min, Math.round(f6 / ((1.0f / m87Var12.g) + ((1.0f / m87Var11.g) + (1.0f / m87Var10.g)))));
                                    float f29 = M;
                                    float f30 = max5;
                                    float min7 = Math.min(0.33f, Math.max(f29, f30 / m87Var10.g) / f6);
                                    float min8 = Math.min(0.33f, Math.max(f29, f30 / m87Var11.g) / f6);
                                    float f31 = (1.0f - min7) - min8;
                                    int round7 = Math.round(Math.min((m87Var9.g * f6) + i9, ah5Var2.h - max5));
                                    m87Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                    m87Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                    m87Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                    m87Var11.i = ah5Var2.h;
                                    m87Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                    short s3 = ah5Var2.h;
                                    m87Var12.i = s3;
                                    m87Var10.i = s3 - round7;
                                    m87Var11.j = round7;
                                    m87Var12.j = round7;
                                    m87Var9.m = new float[]{min7, min8, f31};
                                    ah5Var2.e = 1;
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
                            fArr2[i16] = Math.max(f3, ((m87) arrayList3.get(i16)).g);
                        } else {
                            f3 = f10;
                            fArr2[i16] = Math.min(f3, ((m87) arrayList3.get(i16)).g);
                        }
                        fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                        i16++;
                        f10 = f3;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (int i17 = 1; i17 < size2; i17++) {
                        int i18 = size2 - i17;
                        if (i17 <= 3 && i18 <= 3) {
                            float a = ah5Var2.a(0, i17, fArr2);
                            float a2 = ah5Var2.a(i17, size2, fArr2);
                            zg5 zg5Var = new zg5();
                            zg5Var.a = new int[]{i17, i18};
                            zg5Var.b = new float[]{a, a2};
                            arrayList5.add(zg5Var);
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
                                        float a3 = ah5Var2.a(0, i19, fArr2);
                                        int i23 = i19 + i20;
                                        float a4 = ah5Var2.a(i19, i23, fArr2);
                                        float a5 = ah5Var2.a(i23, size2, fArr2);
                                        zg5 zg5Var2 = new zg5();
                                        zg5Var2.a = new int[]{i19, i20, i22};
                                        i3 = i19;
                                        zg5Var2.b = new float[]{a3, a4, a5};
                                        arrayList5.add(zg5Var2);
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
                                            float a6 = ah5Var2.a(0, i24, fArr2);
                                            int i30 = i24 + i25;
                                            float a7 = ah5Var2.a(i24, i30, fArr2);
                                            int i31 = i30 + i27;
                                            float a8 = ah5Var2.a(i30, i31, fArr2);
                                            float a9 = ah5Var2.a(i31, size2, fArr2);
                                            zg5 zg5Var3 = new zg5();
                                            zg5Var3.a = new int[]{i24, i25, i27, i29};
                                            zg5Var3.b = new float[]{a6, a7, a8, a9};
                                            arrayList5.add(zg5Var3);
                                        }
                                        i27++;
                                        i26 = i2;
                                    }
                                }
                                i25++;
                            }
                        }
                    }
                    float f32 = (ah5Var2.h / 3) << 2;
                    zg5 zg5Var4 = null;
                    float f33 = 0.0f;
                    int i32 = 0;
                    while (i32 < arrayList5.size()) {
                        zg5 zg5Var5 = (zg5) arrayList5.get(i32);
                        float f34 = Float.MAX_VALUE;
                        float f35 = f32;
                        int i33 = 0;
                        float f36 = 0.0f;
                        while (true) {
                            float[] fArr3 = zg5Var5.b;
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
                        int[] iArr = zg5Var5.a;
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
                            if (zg5Var4 != null || f2 < f33) {
                                f33 = f2;
                                zg5Var4 = zg5Var5;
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
                        if (zg5Var4 != null) {
                        }
                        f33 = f2;
                        zg5Var4 = zg5Var5;
                        i32++;
                        f32 = f35;
                        fArr2 = fArr;
                    }
                    float[] fArr4 = fArr2;
                    if (zg5Var4 == null) {
                        i = 10;
                        ch5Var = this;
                    } else {
                        int[] iArr2 = zg5Var4.a;
                        int i36 = 0;
                        int i37 = 0;
                        while (i36 < iArr2.length) {
                            int i38 = iArr2[i36];
                            float f38 = zg5Var4.b[i36];
                            int i39 = ah5Var2.h;
                            int i40 = i38 - 1;
                            ah5Var2.e = Math.max(ah5Var2.e, i40);
                            m87 m87Var13 = null;
                            int i41 = 0;
                            while (i41 < i38) {
                                int i42 = (int) (fArr4[i37] * f38);
                                i39 -= i42;
                                m87 m87Var14 = (m87) arrayList3.get(i37);
                                int i43 = i36 == 0 ? 4 : 0;
                                zg5 zg5Var6 = zg5Var4;
                                if (i36 == iArr2.length - 1) {
                                    i43 |= 8;
                                }
                                if (i41 == 0) {
                                    i43 |= 1;
                                }
                                if (i41 == i40) {
                                    i43 |= 2;
                                    m87Var13 = m87Var14;
                                }
                                int i44 = i41;
                                m87Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                i37++;
                                i41 = i44 + 1;
                                zg5Var4 = zg5Var6;
                            }
                            m87Var13.e += i39;
                            m87Var13.i += i39;
                            i36++;
                            zg5Var4 = zg5Var4;
                        }
                    }
                }
                for (int i45 = 0; i45 < size; i45++) {
                    m87 m87Var15 = (m87) arrayList3.get(i45);
                    if (m87Var15.b == ah5Var2.e || (m87Var15.l & 2) != 0) {
                        m87Var15.i += es7.d3;
                    }
                    if ((m87Var15.l & 1) != 0) {
                        m87Var15.k = true;
                    }
                    if (m87Var15.k) {
                        int i46 = m87Var15.i;
                        if (i46 != 1000) {
                            m87Var15.i = i46 + es7.s1;
                        }
                        m87Var15.e += es7.s1;
                    } else if ((m87Var15.l & 2) != 0) {
                        int i47 = m87Var15.i;
                        if (i47 != 1000) {
                            m87Var15.i = i47 - 108;
                        } else {
                            int i48 = m87Var15.j;
                            if (i48 != 0) {
                                m87Var15.j = i48 + es7.s1;
                            }
                        }
                    }
                }
                int i49 = 0;
                while (i49 < size) {
                    m87 m87Var16 = (m87) arrayList3.get(i49);
                    if (m87Var16.a == 0) {
                        m87Var16.i += es7.d3;
                    }
                    if ((m87Var16.l & 2) != 0) {
                        m87Var16.k = true;
                    }
                    ah5Var2.e = Math.max(ah5Var2.e, (int) m87Var16.b);
                    ah5Var2.f = Math.max(ah5Var2.f, (int) m87Var16.d);
                    byte b = m87Var16.c;
                    byte b2 = m87Var16.d;
                    byte b3 = m87Var16.a;
                    int i50 = (b2 - b) + 1;
                    float[] fArr5 = new float[i50];
                    Arrays.fill(fArr5, 0.0f);
                    int size3 = arrayList3.size();
                    int i51 = 0;
                    while (i51 < size3) {
                        m87 m87Var17 = (m87) arrayList3.get(i51);
                        if (m87Var17 != m87Var16 && m87Var17.b < b3) {
                            int min9 = Math.min((int) m87Var17.d, (int) b2) - b;
                            int max6 = Math.max(m87Var17.c - b, 0);
                            while (max6 <= min9) {
                                fArr5[max6] = fArr5[max6] + m87Var17.e;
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
                    m87Var16.o = f39;
                    i49 = i52 + 1;
                }
                for (int i54 = 0; i54 < size; i54++) {
                    m87 m87Var18 = (m87) arrayList3.get(i54);
                    byte b4 = m87Var18.c;
                    int i55 = ah5Var2.e + 1;
                    float[] fArr6 = new float[i55];
                    Arrays.fill(fArr6, 0.0f);
                    int size4 = arrayList3.size();
                    for (int i56 = 0; i56 < size4; i56++) {
                        m87 m87Var19 = (m87) arrayList3.get(i56);
                        if (m87Var19 != m87Var18 && m87Var19.d < b4) {
                            for (int i57 = m87Var19.a; i57 <= m87Var19.b; i57++) {
                                fArr6[i57] = fArr6[i57] + m87Var19.f;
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
                    m87Var18.n = f41;
                }
                int[] iArr3 = new int[10];
                Arrays.fill(iArr3, 0);
                int size5 = arrayList3.size();
                for (int i59 = 0; i59 < size5; i59++) {
                    m87 m87Var20 = (m87) arrayList3.get(i59);
                    int i60 = m87Var20.e;
                    for (int i61 = m87Var20.c; i61 <= m87Var20.d; i61++) {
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
                ah5Var2.d = i62;
                float[] fArr7 = new float[10];
                Arrays.fill(fArr7, 0.0f);
                int size6 = arrayList3.size();
                for (int i65 = 0; i65 < size6; i65++) {
                    m87 m87Var21 = (m87) arrayList3.get(i65);
                    float f43 = m87Var21.f;
                    for (int i66 = m87Var21.a; i66 <= m87Var21.b; i66++) {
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
                ah5Var2.g = f44;
                ch5Var = this;
            }
            int i68 = ch5Var.m;
            md2 md2Var = ch5Var.a;
            if (i68 > 0) {
                ch5Var.f = i68;
                u87Var2 = u87Var;
            } else {
                if (pl.Q1()) {
                    ch5Var.f = pl.Q0() - pl.M(122.0f);
                    u87Var2 = u87Var;
                } else {
                    u87Var2 = u87Var;
                    ch5Var.f = Math.min(md2Var.getParentWidth(), pl.q.y) - pl.M((md2Var.X(u87Var2) ? i : 0) + 64);
                }
                if (md2Var.b3()) {
                    ch5Var.f -= pl.M(52.0f);
                }
            }
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia3 = tL_messageMediaPaidMedia;
            int i69 = 0;
            while (true) {
                int size7 = tL_messageMediaPaidMedia3.extended_media.size();
                arrayList = tL_messageMediaPaidMedia3.extended_media;
                arrayList2 = ch5Var.c;
                if (i69 >= size7) {
                    break;
                }
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = arrayList.get(i69);
                bh5 bh5Var = i69 >= arrayList2.size() ? null : (bh5) arrayList2.get(i69);
                if (bh5Var == null) {
                    ah5 ah5Var3 = ch5Var.b;
                    if (messageExtendedMedia2 == null) {
                        ah5Var3.getClass();
                        m87Var = null;
                    } else {
                        m87Var = (m87) ah5Var3.c.get(messageExtendedMedia2);
                    }
                    bh5 bh5Var2 = new bh5(md2Var, u87Var2, messageExtendedMedia2, tL_messageMediaPaidMedia3.extended_media.size() != 1, (int) ((m87Var.e / 1000.0f) * ch5Var.f), (int) (m87Var.f * ch5Var.b.i));
                    String str = messageExtendedMedia2.attachPath;
                    if (str != null) {
                        bh5Var2.H = str;
                    } else if (tL_messageMediaPaidMedia3.extended_media.size() == 1) {
                        TLRPC.Message message2 = u87Var2.k;
                        bh5Var2.H = message2 != null ? message2.attachPath : null;
                    }
                    if (!TextUtils.isEmpty(bh5Var2.H)) {
                        ns3.q(md2Var.d6).a(bh5Var2.H, u87Var2, bh5Var2);
                        if (u87Var2.o4()) {
                            bh5Var2.I.o(false, messageExtendedMedia2.uploadProgress);
                        }
                    }
                    if (md2Var.O0 && !bh5Var2.O) {
                        bh5Var2.O = true;
                        bh5Var2.f.I();
                    }
                    arrayList2.add(bh5Var2);
                } else {
                    bh5Var.c(messageExtendedMedia2, u87Var2);
                }
                i69++;
            }
            int size8 = arrayList.size();
            while (size8 < arrayList2.size()) {
                bh5 bh5Var3 = size8 >= arrayList2.size() ? null : (bh5) arrayList2.get(size8);
                if (bh5Var3 != null) {
                    if (bh5Var3.O) {
                        bh5Var3.O = false;
                        bh5Var3.f.K();
                    }
                    arrayList2.remove(size8);
                    size8--;
                }
                size8++;
            }
            i(u87Var);
            ah5 ah5Var4 = ch5Var.b;
            ch5Var.g = (int) ((ah5Var4.d / 1000.0f) * ch5Var.f);
            ch5Var.h = (int) (ah5Var4.g * ah5Var4.i);
            if (ch5Var.i) {
                nqb nqbVar = new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, pl.o());
                ch5Var.q = nqbVar;
                if (nqbVar.c > ch5Var.g - pl.M(30.0f)) {
                    ch5Var.q = new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, pl.o());
                }
            }
            if (ch5Var.r == null || ch5Var.s != tL_messageMediaPaidMedia3.stars_amount) {
                long j = tL_messageMediaPaidMedia3.stars_amount;
                ch5Var.s = j;
                ch5Var.r = new nqb(f5b.U0(qf6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, pl.o());
            }
        }
    }

    public final void i(u87 u87Var) {
        float f;
        boolean z;
        boolean z2;
        int i;
        md2 md2Var = this.a;
        boolean z3 = false;
        boolean z4 = md2Var.kb > 0 || (md2Var.w1 && !TextUtils.isEmpty(u87Var.z));
        boolean z5 = ((md2Var.w1 || TextUtils.isEmpty(u87Var.z)) && md2Var.O.p && !md2Var.A7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (pl.Q1()) {
                this.f = pl.Q0() - pl.M(122.0f);
            } else {
                this.f = Math.min(md2Var.getParentWidth(), pl.q.y) - pl.M((md2Var.X(u87Var) ? 10 : 0) + 64);
            }
            if (md2Var.b3()) {
                this.f -= pl.M(52.0f);
            }
            f = 1.0f;
        }
        ah5 ah5Var = this.b;
        this.g = (int) ((ah5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (ah5Var.g * ah5Var.i);
        this.i = false;
        int M = pl.M(1.0f);
        int M2 = pl.M(4.0f);
        char c = 2;
        int M3 = pl.M(r11 - (mka.T0 > 2 ? 2 : 0));
        int min = Math.min(pl.M(3.0f), M3);
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            m87 m87Var = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            bh5 bh5Var = (bh5) arrayList.get(i3);
            ah5 ah5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = bh5Var.G;
            boolean z6 = z3;
            ImageReceiver imageReceiver = bh5Var.f;
            if (messageExtendedMedia == null) {
                ah5Var2.getClass();
            } else {
                m87Var = (m87) ah5Var2.c.get(messageExtendedMedia);
            }
            if (m87Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (m87Var.o / f3) * f;
                float f5 = this.f;
                int i4 = (int) (f4 * f5);
                z = z4;
                float f6 = m87Var.n;
                float f7 = this.b.i;
                int i5 = (int) (f6 * f7);
                int i6 = (int) ((m87Var.e / f3) * f * f5);
                int i7 = (int) (m87Var.f * f7);
                int i8 = i6;
                int i9 = m87Var.l;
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
                bh5Var.a = i4;
                bh5Var.b = i10;
                i = M;
                bh5Var.c = i4 + i12;
                bh5Var.d = i10 + i13;
                imageReceiver.i0(i4, i10, i12, i13);
                int i14 = m87Var.l;
                int i15 = i14 & 4;
                int i16 = (i15 == 0 || (i14 & 1) == 0 || z) ? M2 : M3;
                int i17 = (i15 == 0 || (i14 & 2) == 0 || z) ? M2 : M3;
                int i18 = i14 & 8;
                int i19 = (i18 == 0 || (i14 & 1) == 0 || z2) ? M2 : M3;
                int i20 = (i18 == 0 || (i14 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (u87Var.P3()) {
                        i20 = M2;
                    } else {
                        i19 = M2;
                    }
                }
                if (!z && md2Var.F) {
                    if (u87Var.P3()) {
                        i17 = min;
                    } else {
                        i16 = min;
                    }
                }
                imageReceiver.r0(i16, i17, i20, i19);
                float[] fArr = bh5Var.s;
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
                if (u87Var != null && u87Var.o4()) {
                    bh5Var.b(3);
                }
                this.i = (this.i || bh5Var.h) ? true : z6 ? 1 : 0;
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
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = u87Var == null ? null : (TLRPC.TL_messageMediaPaidMedia) u87Var.k.media;
            if (tL_messageMediaPaidMedia != null) {
                nqb nqbVar = new nqb(f5b.b1(z7, qf6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, pl.o());
                this.q = nqbVar;
                if (nqbVar.c > this.g - pl.M(30.0f)) {
                    this.q = new nqb(f5b.b1(false, qf6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, pl.o());
                }
            }
        }
    }
}
