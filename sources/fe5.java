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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fe5 {
    public int A;
    public int B;
    public boolean C;
    public final ec2 a;
    public de5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final lm j;
    public zb6 k;
    public final yra l;
    public int m;
    public final w41 n;
    public ee5 o;
    public boolean p;
    public enb q;
    public enb r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public fe5(ec2 ec2Var) {
        this.a = ec2Var;
        this.l = yra.e(ec2Var);
        this.j = new lm(ec2Var, 0L, 350L, t43.h);
        this.n = new w41(ec2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((ee5) obj).f.R0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        ec2 ec2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        y57 y57Var;
        float f6;
        long[] jArr;
        p9a p9aVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            lm lmVar = this.j;
            float d = lmVar.d(z);
            float d2 = lmVar.d(this.i);
            ec2 ec2Var2 = this.a;
            y57 messageObject = ec2Var2.getMessageObject();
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
                ee5 ee5Var = (ee5) arrayList.get(i);
                ImageReceiver imageReceiver = ee5Var.f;
                RadialProgress2 radialProgress2 = ee5Var.I;
                float f11 = this.d + ee5Var.a;
                int i2 = this.e;
                int i3 = ee5Var.b;
                float f12 = d;
                float f13 = d2;
                imageReceiver.i0(f11, i2 + i3, ee5Var.c - r11, ee5Var.d - i3);
                imageReceiver.h(canvas2, null);
                if (imageReceiver.m() != null) {
                    imageReceiver.m().getClass();
                    if (!ee5Var.E && ee5Var.M != (max = Math.max(0, ee5Var.L))) {
                        ee5Var.M = max;
                        ee5Var.N = new enb(gl.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + ee5Var.a, f7);
                    float min2 = Math.min(this.e + ee5Var.b, f10);
                    f8 = Math.max(this.d + ee5Var.c, f8);
                    f9 = Math.max(this.e + ee5Var.d, f9);
                    RectF rectF2 = gl.P;
                    float f14 = ee5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, ee5Var.b + i4, r9 + ee5Var.c, i4 + ee5Var.d);
                    this.u.addRoundRect(rectF2, ee5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.L0;
                float f16 = imageReceiver.N0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.M0;
                float f21 = imageReceiver.O0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean n4 = messageObject.n4();
                int i5 = messageObject.K1;
                if (n4) {
                    eaa B = eaa.B(i5);
                    long[] t = ho5.z().t(ee5Var.H);
                    int e1 = messageObject.e1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        p9a p9aVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                y57Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                y57Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    p9a p9aVar3 = (p9a) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = p9aVar3.z;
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
                                            if (message != null && message.id == e1) {
                                                p9aVar2 = p9aVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (p9aVar2 != null) {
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
                                if (p9aVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = y57Var;
                                f8 = f6;
                            }
                        }
                        p9aVar = p9aVar2;
                    } else {
                        y57Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        p9aVar = null;
                    }
                    if (p9aVar != null && i >= 0 && i < p9aVar.z.size()) {
                        e1 = ((TLRPC.Message) p9aVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(e1) >= 0 || B.d.indexOfKey(e1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.o(true, 1.0f);
                        ee5Var.b(ee5Var.y ? 6 : ee5Var.a());
                    }
                } else {
                    y57Var = messageObject;
                    f6 = f8;
                    if (tc4.H(i5).T(ee5Var.x)) {
                        ee5Var.b(3);
                    } else {
                        ee5Var.b(ee5Var.a());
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
                messageObject = y57Var;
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
                this.l.c(canvas, ec2Var2, i10, i11, 1.0f, ec2Var2.Uc);
                canvas2 = canvas;
                ec2Var = ec2Var2;
                canvas2.restore();
                canvas2.restore();
                ec2Var.invalidate();
            } else {
                ec2Var = ec2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                ee5 ee5Var2 = (ee5) arrayList.get(i12);
                if (ee5Var2.N != null) {
                    float M = gl.M(11.4f) + ee5Var2.N.c;
                    float M2 = gl.M(17.0f);
                    float M3 = gl.M(5.0f);
                    float f24 = this.d + ee5Var2.a + M3;
                    float f25 = this.e + ee5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (gl.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(pqb.p1(1.0f, TLObject.FLAG_30));
                        ee5Var2.N.c(this.d + ee5Var2.a + M3 + gl.M(5.66f), f26 + this.e + ee5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = gl.M(28.0f) + this.q.c;
                float M5 = gl.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float z3 = dp1.z(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(z3, dp1.z(f30, M5, 2.0f, f29), me4.e(f28, M4, 2.0f, f27), me4.e(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(pqb.p1(f4, 1342177280));
                this.q.c(gl.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (ec2Var.getDelegate() == null || !ec2Var.getDelegate().k1(ec2Var, 5)) {
                    zb6 zb6Var = this.k;
                    if (zb6Var != null && !zb6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    zb6 zb6Var2 = this.k;
                    if (zb6Var2 == null) {
                        zb6 zb6Var3 = new zb6();
                        this.k = zb6Var3;
                        zb6Var3.setCallback(ec2Var);
                        this.k.g(pqb.p1(0.1f, -1), pqb.p1(0.3f, -1), pqb.p1(0.35f, -1), pqb.p1(0.8f, -1));
                        zb6 zb6Var4 = this.k;
                        zb6Var4.D = true;
                        zb6Var4.x.setStrokeWidth(gl.O(1.25f));
                    } else if (zb6Var2.c() || this.k.d()) {
                        zb6 zb6Var5 = this.k;
                        zb6Var5.b = -1L;
                        zb6Var5.c = -1L;
                    }
                }
                zb6 zb6Var6 = this.k;
                if (zb6Var6 != null) {
                    zb6Var6.e(rectF);
                    this.k.j(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = ec2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = gl.M(f2) + this.r.c;
            float M7 = gl.M(17.0f);
            float M8 = gl.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(pqb.p1(timeAlpha, TLObject.FLAG_30));
            this.r.c(gl.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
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
            ec2 ec2Var = this.a;
            int e1 = ec2Var.getMessageObject() != null ? ec2Var.getMessageObject().e1() : 0;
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
                ee5 ee5Var = (ee5) arrayList.get(i5);
                if (ee5Var.f.D() && ee5Var.f.n() != null) {
                    i6 |= 1 << i5;
                }
                i5++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != e1 || this.y != i6 || this.A != max || this.B != max2) {
                this.y = i6;
                this.z = e1;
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
                    ee5 ee5Var2 = (ee5) arrayList.get(i7);
                    ee5Var2.f.i0(ee5Var2.a, ee5Var2.b, ee5Var2.c - r4, ee5Var2.d - r7);
                    ee5Var2.f.h(canvas2, null);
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

    public final ee5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((ee5) arrayList.get(i)).f.H(f, f2)) {
                return (ee5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        yra yraVar = this.l;
        if (yraVar != null) {
            yraVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            ee5 ee5Var = (ee5) arrayList.get(i);
            if (ee5Var.O) {
                ee5Var.O = false;
                ee5Var.f.K();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        ee5 ee5Var;
        ec2 ec2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            ee5 e = e(x, y);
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
            ee5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.I;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    ee5Var = this.o;
                    if (ee5Var != null && ee5Var == e2) {
                        ec2Var = this.a;
                        if (ec2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            y57 messageObject = ec2Var.getMessageObject();
                            if (this.p || !z || e2.I.i.q != 3 || messageObject == null) {
                                yb2 delegate = ec2Var.getDelegate();
                                ee5 ee5Var2 = this.o;
                                ImageReceiver imageReceiver = ee5Var2.f;
                                TLRPC.MessageExtendedMedia messageExtendedMedia = ee5Var2.G;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.U(ec2Var, messageExtendedMedia);
                            } else if (messageObject.n4()) {
                                eaa.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            ee5Var = this.o;
            if (ee5Var != null) {
                ec2Var = this.a;
                if (ec2Var.getDelegate() != null) {
                    y57 messageObject2 = ec2Var.getMessageObject();
                    if (this.p) {
                    }
                    yb2 delegate2 = ec2Var.getDelegate();
                    ee5 ee5Var22 = this.o;
                    ImageReceiver imageReceiver2 = ee5Var22.f;
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = ee5Var22.G;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.U(ec2Var, messageExtendedMedia2);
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
    public final void h(y57 y57Var) {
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
        y57 y57Var2;
        ArrayList<TLRPC.MessageExtendedMedia> arrayList;
        ArrayList arrayList2;
        q57 q57Var;
        fe5 fe5Var = this;
        if (y57Var == null || (message = y57Var.k) == null) {
            return;
        }
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia2 = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            de5 de5Var = fe5Var.b;
            if (de5Var == null) {
                de5Var = new de5();
                de5Var.a = new ArrayList();
                de5Var.b = new ArrayList();
                de5Var.c = new HashMap();
                de5Var.h = (short) 800;
                de5Var.i = 814.0f;
                fe5Var.b = de5Var;
            }
            de5Var.a.clear();
            fe5Var.b.a.addAll(tL_messageMediaPaidMedia2.extended_media);
            de5 de5Var2 = fe5Var.b;
            float f6 = de5Var2.i;
            ArrayList arrayList3 = de5Var2.b;
            arrayList3.clear();
            HashMap hashMap = de5Var2.c;
            hashMap.clear();
            boolean z = false;
            de5Var2.e = 0;
            ArrayList arrayList4 = de5Var2.a;
            int size = arrayList4.size();
            if (size == 0) {
                de5Var2.d = 0;
                de5Var2.g = 0.0f;
                de5Var2.f = 0;
                tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                i = 10;
            } else {
                de5Var2.h = (short) 800;
                StringBuilder sb = new StringBuilder();
                int i7 = 0;
                boolean z2 = false;
                float f7 = 1.0f;
                while (i7 < size) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) arrayList4.get(i7);
                    q57 q57Var2 = new q57();
                    q57Var2.h = i7 == size + (-1) ? true : z;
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
                                    x = tc4.x(photo.sizes, gl.Z0(z3), z3, null, z3);
                                    if (x != null) {
                                    }
                                }
                            } else {
                                i4 = i7;
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia2).document) != null) {
                                    x = tc4.x(document.thumbs, gl.Z0(z3), z3, null, z3);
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
                    q57Var2.g = f8;
                    if (f8 > 1.2f) {
                        sb.append("w");
                    } else if (f8 < 0.8f) {
                        sb.append("n");
                    } else {
                        sb.append("q");
                    }
                    float f9 = q57Var2.g;
                    f7 += f9;
                    if (f9 > 2.0f) {
                        z2 = true;
                    }
                    hashMap.put(messageExtendedMedia, q57Var2);
                    arrayList3.add(q57Var2);
                    i7 = i4 + 1;
                    z = false;
                }
                float f10 = 1.0f;
                int M = gl.M(120.0f);
                float M2 = gl.M(120.0f);
                Point point = gl.q;
                int min = (int) (M2 / (Math.min(point.x, point.y) / de5Var2.h));
                float M3 = gl.M(40.0f);
                float min2 = Math.min(point.x, point.y);
                float f11 = de5Var2.h;
                int i9 = (int) (M3 / (min2 / f11));
                float f12 = f11 / f6;
                float f13 = f7 / size;
                float M4 = gl.M(100.0f) / f6;
                if (size == 1) {
                    q57 q57Var3 = (q57) arrayList3.get(0);
                    float f14 = q57Var3.g;
                    short s = de5Var2.h;
                    if (f14 >= 1.0f) {
                        f4 = s;
                        f5 = ((f4 / f14) / f4) * f6;
                    } else {
                        f4 = s * ((f14 * f6) / f6);
                        f5 = f6;
                    }
                    q57Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                    tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                } else {
                    if (z2) {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                    } else {
                        tL_messageMediaPaidMedia = tL_messageMediaPaidMedia2;
                        if (size == 2 || size == 3 || size == 4) {
                            if (size == 2) {
                                q57 q57Var4 = (q57) arrayList3.get(0);
                                q57 q57Var5 = (q57) arrayList3.get(1);
                                String sb2 = sb.toString();
                                if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                    float f15 = q57Var4.g;
                                    float f16 = q57Var5.g;
                                    if (f15 - f16 < 0.2d) {
                                        float f17 = de5Var2.h;
                                        float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                        q57Var4.a(round, 0, 0, 0, 0, de5Var2.h, 7);
                                        q57Var5.a(round, 0, 0, 1, 1, de5Var2.h, 11);
                                    }
                                }
                                if (sb2.equals("ww") || sb2.equals("qq")) {
                                    int i10 = de5Var2.h / 2;
                                    float f18 = i10;
                                    float round2 = Math.round(Math.min(f18 / q57Var4.g, Math.min(f18 / q57Var5.g, f6))) / f6;
                                    q57Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                    q57Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                    de5Var2.e = 1;
                                } else {
                                    float f19 = de5Var2.h;
                                    float f20 = q57Var4.g;
                                    int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / q57Var5.g) + (1.0f / f20))));
                                    int i11 = de5Var2.h - max;
                                    if (i11 < min) {
                                        max -= min - i11;
                                    } else {
                                        min = i11;
                                    }
                                    float min3 = Math.min(f6, Math.round(Math.min(min / q57Var4.g, max / q57Var5.g))) / f6;
                                    q57Var4.a(min3, 0, 0, 0, 0, min, 13);
                                    q57Var5.a(min3, 1, 1, 0, 0, max, 14);
                                    de5Var2.e = 1;
                                }
                            } else if (size == 3) {
                                q57 q57Var6 = (q57) arrayList3.get(0);
                                q57 q57Var7 = (q57) arrayList3.get(1);
                                q57 q57Var8 = (q57) arrayList3.get(2);
                                if (sb.charAt(0) == 'n') {
                                    float f21 = q57Var7.g;
                                    float min4 = Math.min(f6 * 0.5f, Math.round((de5Var2.h * f21) / (q57Var8.g + f21)));
                                    float f22 = f6 - min4;
                                    int max2 = (int) Math.max(min, Math.min(de5Var2.h * 0.5f, Math.round(Math.min(q57Var8.g * min4, q57Var7.g * f22))));
                                    int round3 = Math.round(Math.min((q57Var6.g * f6) + i9, de5Var2.h - max2));
                                    q57Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                    float f23 = f22 / f6;
                                    q57Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                    float f24 = min4 / f6;
                                    q57Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                    short s2 = de5Var2.h;
                                    q57Var8.i = s2;
                                    q57Var6.m = new float[]{f24, f23};
                                    q57Var7.i = s2 - round3;
                                    q57Var8.j = round3;
                                    de5Var2.e = 1;
                                } else {
                                    float round4 = Math.round(Math.min(de5Var2.h / q57Var6.g, 0.66f * f6)) / f6;
                                    q57Var6.a(round4, 0, 1, 0, 0, de5Var2.h, 7);
                                    int i12 = de5Var2.h / 2;
                                    float f25 = i12;
                                    float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / q57Var7.g, f25 / q57Var8.g))) / f6;
                                    float f26 = min5 < M4 ? M4 : min5;
                                    q57Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                    q57Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                    de5Var2.e = 1;
                                }
                            } else {
                                q57 q57Var9 = (q57) arrayList3.get(0);
                                q57 q57Var10 = (q57) arrayList3.get(1);
                                q57 q57Var11 = (q57) arrayList3.get(2);
                                q57 q57Var12 = (q57) arrayList3.get(3);
                                if (sb.charAt(0) == 'w') {
                                    float round5 = Math.round(Math.min(de5Var2.h / q57Var9.g, f6 * 0.66f)) / f6;
                                    q57Var9.a(round5, 0, 2, 0, 0, de5Var2.h, 7);
                                    float round6 = Math.round(de5Var2.h / ((q57Var10.g + q57Var11.g) + q57Var12.g));
                                    float f27 = min;
                                    int max3 = (int) Math.max(f27, Math.min(de5Var2.h * 0.4f, q57Var10.g * round6));
                                    int max4 = (int) Math.max(Math.max(f27, de5Var2.h * 0.33f), q57Var12.g * round6);
                                    int i13 = (de5Var2.h - max3) - max4;
                                    if (i13 < gl.M(58.0f)) {
                                        int M5 = gl.M(58.0f) - i13;
                                        i13 = gl.M(58.0f);
                                        int i14 = M5 / 2;
                                        max3 -= i14;
                                        max4 -= M5 - i14;
                                    }
                                    int i15 = max3;
                                    float min6 = Math.min(f6 - round5, round6) / f6;
                                    float f28 = min6 < M4 ? M4 : min6;
                                    q57Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                    q57Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                    q57Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                    de5Var2.e = 2;
                                } else {
                                    int max5 = Math.max(min, Math.round(f6 / ((1.0f / q57Var12.g) + ((1.0f / q57Var11.g) + (1.0f / q57Var10.g)))));
                                    float f29 = M;
                                    float f30 = max5;
                                    float min7 = Math.min(0.33f, Math.max(f29, f30 / q57Var10.g) / f6);
                                    float min8 = Math.min(0.33f, Math.max(f29, f30 / q57Var11.g) / f6);
                                    float f31 = (1.0f - min7) - min8;
                                    int round7 = Math.round(Math.min((q57Var9.g * f6) + i9, de5Var2.h - max5));
                                    q57Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                    q57Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                    q57Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                    q57Var11.i = de5Var2.h;
                                    q57Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                    short s3 = de5Var2.h;
                                    q57Var12.i = s3;
                                    q57Var10.i = s3 - round7;
                                    q57Var11.j = round7;
                                    q57Var12.j = round7;
                                    q57Var9.m = new float[]{min7, min8, f31};
                                    de5Var2.e = 1;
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
                            fArr2[i16] = Math.max(f3, ((q57) arrayList3.get(i16)).g);
                        } else {
                            f3 = f10;
                            fArr2[i16] = Math.min(f3, ((q57) arrayList3.get(i16)).g);
                        }
                        fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                        i16++;
                        f10 = f3;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (int i17 = 1; i17 < size2; i17++) {
                        int i18 = size2 - i17;
                        if (i17 <= 3 && i18 <= 3) {
                            float a = de5Var2.a(0, i17, fArr2);
                            float a2 = de5Var2.a(i17, size2, fArr2);
                            ce5 ce5Var = new ce5();
                            ce5Var.a = new int[]{i17, i18};
                            ce5Var.b = new float[]{a, a2};
                            arrayList5.add(ce5Var);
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
                                        float a3 = de5Var2.a(0, i19, fArr2);
                                        int i23 = i19 + i20;
                                        float a4 = de5Var2.a(i19, i23, fArr2);
                                        float a5 = de5Var2.a(i23, size2, fArr2);
                                        ce5 ce5Var2 = new ce5();
                                        ce5Var2.a = new int[]{i19, i20, i22};
                                        i3 = i19;
                                        ce5Var2.b = new float[]{a3, a4, a5};
                                        arrayList5.add(ce5Var2);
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
                                            float a6 = de5Var2.a(0, i24, fArr2);
                                            int i30 = i24 + i25;
                                            float a7 = de5Var2.a(i24, i30, fArr2);
                                            int i31 = i30 + i27;
                                            float a8 = de5Var2.a(i30, i31, fArr2);
                                            float a9 = de5Var2.a(i31, size2, fArr2);
                                            ce5 ce5Var3 = new ce5();
                                            ce5Var3.a = new int[]{i24, i25, i27, i29};
                                            ce5Var3.b = new float[]{a6, a7, a8, a9};
                                            arrayList5.add(ce5Var3);
                                        }
                                        i27++;
                                        i26 = i2;
                                    }
                                }
                                i25++;
                            }
                        }
                    }
                    float f32 = (de5Var2.h / 3) << 2;
                    ce5 ce5Var4 = null;
                    float f33 = 0.0f;
                    int i32 = 0;
                    while (i32 < arrayList5.size()) {
                        ce5 ce5Var5 = (ce5) arrayList5.get(i32);
                        float f34 = Float.MAX_VALUE;
                        float f35 = f32;
                        int i33 = 0;
                        float f36 = 0.0f;
                        while (true) {
                            float[] fArr3 = ce5Var5.b;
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
                        int[] iArr = ce5Var5.a;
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
                            if (ce5Var4 != null || f2 < f33) {
                                f33 = f2;
                                ce5Var4 = ce5Var5;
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
                        if (ce5Var4 != null) {
                        }
                        f33 = f2;
                        ce5Var4 = ce5Var5;
                        i32++;
                        f32 = f35;
                        fArr2 = fArr;
                    }
                    float[] fArr4 = fArr2;
                    if (ce5Var4 == null) {
                        i = 10;
                        fe5Var = this;
                    } else {
                        int[] iArr2 = ce5Var4.a;
                        int i36 = 0;
                        int i37 = 0;
                        while (i36 < iArr2.length) {
                            int i38 = iArr2[i36];
                            float f38 = ce5Var4.b[i36];
                            int i39 = de5Var2.h;
                            int i40 = i38 - 1;
                            de5Var2.e = Math.max(de5Var2.e, i40);
                            q57 q57Var13 = null;
                            int i41 = 0;
                            while (i41 < i38) {
                                int i42 = (int) (fArr4[i37] * f38);
                                i39 -= i42;
                                q57 q57Var14 = (q57) arrayList3.get(i37);
                                int i43 = i36 == 0 ? 4 : 0;
                                ce5 ce5Var6 = ce5Var4;
                                if (i36 == iArr2.length - 1) {
                                    i43 |= 8;
                                }
                                if (i41 == 0) {
                                    i43 |= 1;
                                }
                                if (i41 == i40) {
                                    i43 |= 2;
                                    q57Var13 = q57Var14;
                                }
                                int i44 = i41;
                                q57Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                i37++;
                                i41 = i44 + 1;
                                ce5Var4 = ce5Var6;
                            }
                            q57Var13.e += i39;
                            q57Var13.i += i39;
                            i36++;
                            ce5Var4 = ce5Var4;
                        }
                    }
                }
                for (int i45 = 0; i45 < size; i45++) {
                    q57 q57Var15 = (q57) arrayList3.get(i45);
                    if (q57Var15.b == de5Var2.e || (q57Var15.l & 2) != 0) {
                        q57Var15.i += ep7.d3;
                    }
                    if ((q57Var15.l & 1) != 0) {
                        q57Var15.k = true;
                    }
                    if (q57Var15.k) {
                        int i46 = q57Var15.i;
                        if (i46 != 1000) {
                            q57Var15.i = i46 + ep7.s1;
                        }
                        q57Var15.e += ep7.s1;
                    } else if ((q57Var15.l & 2) != 0) {
                        int i47 = q57Var15.i;
                        if (i47 != 1000) {
                            q57Var15.i = i47 - 108;
                        } else {
                            int i48 = q57Var15.j;
                            if (i48 != 0) {
                                q57Var15.j = i48 + ep7.s1;
                            }
                        }
                    }
                }
                int i49 = 0;
                while (i49 < size) {
                    q57 q57Var16 = (q57) arrayList3.get(i49);
                    if (q57Var16.a == 0) {
                        q57Var16.i += ep7.d3;
                    }
                    if ((q57Var16.l & 2) != 0) {
                        q57Var16.k = true;
                    }
                    de5Var2.e = Math.max(de5Var2.e, (int) q57Var16.b);
                    de5Var2.f = Math.max(de5Var2.f, (int) q57Var16.d);
                    byte b = q57Var16.c;
                    byte b2 = q57Var16.d;
                    byte b3 = q57Var16.a;
                    int i50 = (b2 - b) + 1;
                    float[] fArr5 = new float[i50];
                    Arrays.fill(fArr5, 0.0f);
                    int size3 = arrayList3.size();
                    int i51 = 0;
                    while (i51 < size3) {
                        q57 q57Var17 = (q57) arrayList3.get(i51);
                        if (q57Var17 != q57Var16 && q57Var17.b < b3) {
                            int min9 = Math.min((int) q57Var17.d, (int) b2) - b;
                            int max6 = Math.max(q57Var17.c - b, 0);
                            while (max6 <= min9) {
                                fArr5[max6] = fArr5[max6] + q57Var17.e;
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
                    q57Var16.o = f39;
                    i49 = i52 + 1;
                }
                for (int i54 = 0; i54 < size; i54++) {
                    q57 q57Var18 = (q57) arrayList3.get(i54);
                    byte b4 = q57Var18.c;
                    int i55 = de5Var2.e + 1;
                    float[] fArr6 = new float[i55];
                    Arrays.fill(fArr6, 0.0f);
                    int size4 = arrayList3.size();
                    for (int i56 = 0; i56 < size4; i56++) {
                        q57 q57Var19 = (q57) arrayList3.get(i56);
                        if (q57Var19 != q57Var18 && q57Var19.d < b4) {
                            for (int i57 = q57Var19.a; i57 <= q57Var19.b; i57++) {
                                fArr6[i57] = fArr6[i57] + q57Var19.f;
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
                    q57Var18.n = f41;
                }
                int[] iArr3 = new int[10];
                Arrays.fill(iArr3, 0);
                int size5 = arrayList3.size();
                for (int i59 = 0; i59 < size5; i59++) {
                    q57 q57Var20 = (q57) arrayList3.get(i59);
                    int i60 = q57Var20.e;
                    for (int i61 = q57Var20.c; i61 <= q57Var20.d; i61++) {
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
                de5Var2.d = i62;
                float[] fArr7 = new float[10];
                Arrays.fill(fArr7, 0.0f);
                int size6 = arrayList3.size();
                for (int i65 = 0; i65 < size6; i65++) {
                    q57 q57Var21 = (q57) arrayList3.get(i65);
                    float f43 = q57Var21.f;
                    for (int i66 = q57Var21.a; i66 <= q57Var21.b; i66++) {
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
                de5Var2.g = f44;
                fe5Var = this;
            }
            int i68 = fe5Var.m;
            ec2 ec2Var = fe5Var.a;
            if (i68 > 0) {
                fe5Var.f = i68;
                y57Var2 = y57Var;
            } else {
                if (gl.P1()) {
                    fe5Var.f = gl.Q0() - gl.M(122.0f);
                    y57Var2 = y57Var;
                } else {
                    y57Var2 = y57Var;
                    fe5Var.f = Math.min(ec2Var.getParentWidth(), gl.q.y) - gl.M((ec2Var.W(y57Var2) ? i : 0) + 64);
                }
                if (ec2Var.b3()) {
                    fe5Var.f -= gl.M(52.0f);
                }
            }
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia3 = tL_messageMediaPaidMedia;
            int i69 = 0;
            while (true) {
                int size7 = tL_messageMediaPaidMedia3.extended_media.size();
                arrayList = tL_messageMediaPaidMedia3.extended_media;
                arrayList2 = fe5Var.c;
                if (i69 >= size7) {
                    break;
                }
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = arrayList.get(i69);
                ee5 ee5Var = i69 >= arrayList2.size() ? null : (ee5) arrayList2.get(i69);
                if (ee5Var == null) {
                    de5 de5Var3 = fe5Var.b;
                    if (messageExtendedMedia2 == null) {
                        de5Var3.getClass();
                        q57Var = null;
                    } else {
                        q57Var = (q57) de5Var3.c.get(messageExtendedMedia2);
                    }
                    ee5 ee5Var2 = new ee5(ec2Var, y57Var2, messageExtendedMedia2, tL_messageMediaPaidMedia3.extended_media.size() != 1, (int) ((q57Var.e / 1000.0f) * fe5Var.f), (int) (q57Var.f * fe5Var.b.i));
                    String str = messageExtendedMedia2.attachPath;
                    if (str != null) {
                        ee5Var2.H = str;
                    } else if (tL_messageMediaPaidMedia3.extended_media.size() == 1) {
                        TLRPC.Message message2 = y57Var2.k;
                        ee5Var2.H = message2 != null ? message2.attachPath : null;
                    }
                    if (!TextUtils.isEmpty(ee5Var2.H)) {
                        vq3.q(ec2Var.a6).a(ee5Var2.H, y57Var2, ee5Var2);
                        if (y57Var2.n4()) {
                            ee5Var2.I.o(false, messageExtendedMedia2.uploadProgress);
                        }
                    }
                    if (ec2Var.O0 && !ee5Var2.O) {
                        ee5Var2.O = true;
                        ee5Var2.f.I();
                    }
                    arrayList2.add(ee5Var2);
                } else {
                    ee5Var.c(messageExtendedMedia2, y57Var2);
                }
                i69++;
            }
            int size8 = arrayList.size();
            while (size8 < arrayList2.size()) {
                ee5 ee5Var3 = size8 >= arrayList2.size() ? null : (ee5) arrayList2.get(size8);
                if (ee5Var3 != null) {
                    if (ee5Var3.O) {
                        ee5Var3.O = false;
                        ee5Var3.f.K();
                    }
                    arrayList2.remove(size8);
                    size8--;
                }
                size8++;
            }
            i(y57Var);
            de5 de5Var4 = fe5Var.b;
            fe5Var.g = (int) ((de5Var4.d / 1000.0f) * fe5Var.f);
            fe5Var.h = (int) (de5Var4.g * de5Var4.i);
            if (fe5Var.i) {
                enb enbVar = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, gl.o());
                fe5Var.q = enbVar;
                if (enbVar.c > fe5Var.g - gl.M(30.0f)) {
                    fe5Var.q = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia3.stars_amount), 0.7f, null), 14.0f, gl.o());
                }
            }
            if (fe5Var.r == null || fe5Var.s != tL_messageMediaPaidMedia3.stars_amount) {
                long j = tL_messageMediaPaidMedia3.stars_amount;
                fe5Var.s = j;
                fe5Var.r = new enb(b2b.T0(sc6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, gl.o());
            }
        }
    }

    public final void i(y57 y57Var) {
        float f;
        boolean z;
        boolean z2;
        int i;
        ec2 ec2Var = this.a;
        boolean z3 = false;
        boolean z4 = ec2Var.hb > 0 || (ec2Var.w1 && !TextUtils.isEmpty(y57Var.z));
        boolean z5 = ((ec2Var.w1 || TextUtils.isEmpty(y57Var.z)) && ec2Var.O.p && !ec2Var.x7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (gl.P1()) {
                this.f = gl.Q0() - gl.M(122.0f);
            } else {
                this.f = Math.min(ec2Var.getParentWidth(), gl.q.y) - gl.M((ec2Var.W(y57Var) ? 10 : 0) + 64);
            }
            if (ec2Var.b3()) {
                this.f -= gl.M(52.0f);
            }
            f = 1.0f;
        }
        de5 de5Var = this.b;
        this.g = (int) ((de5Var.d / 1000.0f) * f * this.f);
        this.h = (int) (de5Var.g * de5Var.i);
        this.i = false;
        int M = gl.M(1.0f);
        int M2 = gl.M(4.0f);
        char c = 2;
        int M3 = gl.M(r11 - (kha.U0 > 2 ? 2 : 0));
        int min = Math.min(gl.M(3.0f), M3);
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            q57 q57Var = null;
            if (i3 >= arrayList.size()) {
                break;
            }
            ee5 ee5Var = (ee5) arrayList.get(i3);
            de5 de5Var2 = this.b;
            char c2 = c;
            TLRPC.MessageExtendedMedia messageExtendedMedia = ee5Var.G;
            boolean z6 = z3;
            ImageReceiver imageReceiver = ee5Var.f;
            if (messageExtendedMedia == null) {
                de5Var2.getClass();
            } else {
                q57Var = (q57) de5Var2.c.get(messageExtendedMedia);
            }
            if (q57Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (q57Var.o / f3) * f;
                float f5 = this.f;
                int i4 = (int) (f4 * f5);
                z = z4;
                float f6 = q57Var.n;
                float f7 = this.b.i;
                int i5 = (int) (f6 * f7);
                int i6 = (int) ((q57Var.e / f3) * f * f5);
                int i7 = (int) (q57Var.f * f7);
                int i8 = i6;
                int i9 = q57Var.l;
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
                ee5Var.a = i4;
                ee5Var.b = i10;
                i = M;
                ee5Var.c = i4 + i12;
                ee5Var.d = i10 + i13;
                imageReceiver.i0(i4, i10, i12, i13);
                int i14 = q57Var.l;
                int i15 = i14 & 4;
                int i16 = (i15 == 0 || (i14 & 1) == 0 || z) ? M2 : M3;
                int i17 = (i15 == 0 || (i14 & 2) == 0 || z) ? M2 : M3;
                int i18 = i14 & 8;
                int i19 = (i18 == 0 || (i14 & 1) == 0 || z2) ? M2 : M3;
                int i20 = (i18 == 0 || (i14 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (y57Var.O3()) {
                        i20 = M2;
                    } else {
                        i19 = M2;
                    }
                }
                if (!z && ec2Var.F) {
                    if (y57Var.O3()) {
                        i17 = min;
                    } else {
                        i16 = min;
                    }
                }
                imageReceiver.r0(i16, i17, i20, i19);
                float[] fArr = ee5Var.s;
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
                if (y57Var != null && y57Var.n4()) {
                    ee5Var.b(3);
                }
                this.i = (this.i || ee5Var.h) ? true : z6 ? 1 : 0;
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
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = y57Var == null ? null : (TLRPC.TL_messageMediaPaidMedia) y57Var.k.media;
            if (tL_messageMediaPaidMedia != null) {
                enb enbVar = new enb(b2b.a1(z7, sc6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, gl.o());
                this.q = enbVar;
                if (enbVar.c > this.g - gl.M(30.0f)) {
                    this.q = new enb(b2b.a1(false, sc6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, gl.o());
                }
            }
        }
    }
}
