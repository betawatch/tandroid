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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cf5 {
    public int A;
    public int B;
    public boolean C;
    public final nb2 a;
    public af5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final un j;
    public ec6 k;
    public final vna l;
    public int m;
    public final u51 n;
    public bf5 o;
    public boolean p;
    public tre q;
    public tre r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public cf5(nb2 nb2Var) {
        this.a = nb2Var;
        this.l = vna.e(nb2Var);
        this.j = new un(nb2Var, 0L, 350L, q33.h);
        this.n = new u51(nb2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((bf5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        nb2 nb2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        n57 n57Var;
        float f6;
        long[] jArr;
        k6a k6aVar;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z = this.i;
            un unVar = this.j;
            float e = unVar.e(z);
            float e2 = unVar.e(this.i);
            nb2 nb2Var2 = this.a;
            n57 messageObject = nb2Var2.getMessageObject();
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
                bf5 bf5Var = (bf5) arrayList.get(i);
                ImageReceiver imageReceiver = bf5Var.f;
                RadialProgress2 radialProgress2 = bf5Var.L;
                float f11 = this.d + bf5Var.a;
                int i2 = this.e;
                int i3 = bf5Var.b;
                float f12 = e;
                float f13 = e2;
                imageReceiver.g0(f11, i2 + i3, bf5Var.c - r11, bf5Var.d - i3);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!bf5Var.H && bf5Var.P != (max = Math.max(0, bf5Var.O))) {
                        bf5Var.P = max;
                        bf5Var.Q = new tre(pm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f13 > 0.0f) {
                    float min = Math.min(this.d + bf5Var.a, f7);
                    float min2 = Math.min(this.e + bf5Var.b, f10);
                    f8 = Math.max(this.d + bf5Var.c, f8);
                    f9 = Math.max(this.e + bf5Var.d, f9);
                    RectF rectF2 = pm.P;
                    float f14 = bf5Var.a + this.d;
                    int i4 = this.e;
                    rectF2.set(f14, bf5Var.b + i4, r9 + bf5Var.c, i4 + bf5Var.d);
                    this.u.addRoundRect(rectF2, bf5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
                RectF rectF3 = radialProgress2.a;
                float f15 = imageReceiver.O0;
                float f16 = imageReceiver.Q0 / 2.0f;
                float f17 = radialProgress2.x;
                float f18 = f7;
                float f19 = f10;
                float f20 = imageReceiver.P0;
                float f21 = imageReceiver.R0 / 2.0f;
                rectF3.set((f16 - f17) + f15, (f21 - f17) + f20, f16 + f17 + f15, f21 + f17 + f20);
                boolean B4 = messageObject.B4();
                int i5 = messageObject.K1;
                if (B4) {
                    u6a B = u6a.B(i5);
                    long[] t = uo5.z().t(bf5Var.K);
                    int j1 = messageObject.j1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        k6a k6aVar2 = null;
                        while (true) {
                            if (!it.hasNext()) {
                                n57Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                            ArrayList arrayList2 = (ArrayList) it.next();
                            if (arrayList2 != null) {
                                int size = arrayList2.size();
                                n57Var = messageObject;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size) {
                                        jArr = t;
                                        f6 = f8;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i6);
                                    int i7 = i6 + 1;
                                    k6a k6aVar3 = (k6a) obj;
                                    jArr = t;
                                    ArrayList arrayList3 = k6aVar3.z;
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
                                            a9c a9cVar = (a9c) obj2;
                                            if (a9cVar != null && a9cVar.id == j1) {
                                                k6aVar2 = k6aVar3;
                                                break;
                                            }
                                            size2 = i9;
                                        }
                                        if (k6aVar2 != null) {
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
                                if (k6aVar2 != null) {
                                    break;
                                }
                                t = jArr;
                                messageObject = n57Var;
                                f8 = f6;
                            }
                        }
                        k6aVar = k6aVar2;
                    } else {
                        n57Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        k6aVar = null;
                    }
                    if (k6aVar != null && i >= 0 && i < k6aVar.z.size()) {
                        j1 = ((a9c) k6aVar.z.get(i)).id;
                    }
                    boolean z2 = B.c.indexOfKey(j1) >= 0 || B.d.indexOfKey(j1) >= 0;
                    if (jArr == null && z2) {
                        radialProgress2.n(true, 1.0f);
                        bf5Var.b(bf5Var.y ? 6 : bf5Var.a());
                    }
                } else {
                    n57Var = messageObject;
                    f6 = f8;
                    if (sc4.I(i5).V(bf5Var.x)) {
                        bf5Var.b(3);
                    } else {
                        bf5Var.b(bf5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f13) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f19;
                e2 = f13;
                e = f12;
                f7 = f18;
                messageObject = n57Var;
                f8 = f6;
            }
            float f22 = e;
            float f23 = e2;
            if (f23 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i10 = (int) (f8 - f7);
                int i11 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i10, i11, (int) (f23 * 255.0f), 31);
                this.l.c(canvas, nb2Var2, i10, i11, 1.0f, nb2Var2.Fd);
                canvas2 = canvas;
                nb2Var = nb2Var2;
                canvas2.restore();
                canvas2.restore();
                nb2Var.invalidate();
            } else {
                nb2Var = nb2Var2;
            }
            int i12 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i12 >= size3) {
                    break;
                }
                bf5 bf5Var2 = (bf5) arrayList.get(i12);
                if (bf5Var2.Q != null) {
                    float M = pm.M(11.4f) + bf5Var2.Q.c;
                    float M2 = pm.M(17.0f);
                    float M3 = pm.M(5.0f);
                    float f24 = this.d + bf5Var2.a + M3;
                    float f25 = this.e + bf5Var2.b + M3;
                    rectF.set(f24, f25, M + f24, f25 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (pm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f26 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f26, f26, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f23;
                        d(canvas2, f5);
                        canvas2.drawColor(eve.q1(1.0f, TLObject.FLAG_30));
                        bf5Var2.Q.c(this.d + bf5Var2.a + M3 + pm.M(5.66f), f26 + this.e + bf5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = pm.M(28.0f) + this.q.c;
                float M5 = pm.M(32.0f);
                float f27 = this.d;
                float f28 = this.g;
                float x = op1.x(f28, M4, 2.0f, f27);
                f = 5.66f;
                float f29 = this.e;
                f2 = 11.32f;
                float f30 = this.h;
                f3 = 5.0f;
                rectF.set(x, op1.x(f30, M5, 2.0f, f29), vd4.y(f28, M4, 2.0f, f27), vd4.y(f30, M5, 2.0f, f29));
                this.t.rewind();
                float f31 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f31, f31, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a, a, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f22;
                d(canvas2, f4);
                canvas2.drawColor(eve.q1(f4, 1342177280));
                this.q.c(pm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (nb2Var.getDelegate() == null || !nb2Var.getDelegate().R1(nb2Var, 5)) {
                    ec6 ec6Var = this.k;
                    if (ec6Var != null && !ec6Var.d() && !this.k.c()) {
                        this.k.a();
                    }
                } else {
                    ec6 ec6Var2 = this.k;
                    if (ec6Var2 == null) {
                        ec6 ec6Var3 = new ec6();
                        this.k = ec6Var3;
                        ec6Var3.setCallback(nb2Var);
                        this.k.g(eve.q1(0.1f, -1), eve.q1(0.3f, -1), eve.q1(0.35f, -1), eve.q1(0.8f, -1));
                        ec6 ec6Var4 = this.k;
                        ec6Var4.D = true;
                        ec6Var4.x.setStrokeWidth(pm.O(1.25f));
                    } else if (ec6Var2.c() || this.k.d()) {
                        ec6 ec6Var5 = this.k;
                        ec6Var5.b = -1L;
                        ec6Var5.c = -1L;
                    }
                }
                ec6 ec6Var6 = this.k;
                if (ec6Var6 != null) {
                    ec6Var6.e(rectF);
                    this.k.j(f31);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            }
            if (this.r == null || f4 >= 1.0f || !a()) {
                return;
            }
            float timeAlpha = nb2Var.getTimeAlpha() * (1.0f - f4);
            float M6 = pm.M(f2) + this.r.c;
            float M7 = pm.M(17.0f);
            float M8 = pm.M(f3);
            float f32 = this.d + this.g;
            float f33 = this.e + M8;
            rectF.set((f32 - M6) - M8, f33, f32 - M8, f33 + M7);
            this.t.rewind();
            float f34 = M7 / 2.0f;
            this.t.addRoundRect(rectF, f34, f34, Path.Direction.CW);
            canvas2.save();
            canvas2.clipPath(this.t);
            canvas2.drawColor(eve.q1(timeAlpha, TLObject.FLAG_30));
            this.r.c(pm.M(f) + (((this.d + this.g) - M6) - M8), f34 + this.e + M8, timeAlpha, -1, canvas2);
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
            nb2 nb2Var = this.a;
            int j1 = nb2Var.getMessageObject() != null ? nb2Var.getMessageObject().j1() : 0;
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
                bf5 bf5Var = (bf5) arrayList.get(i5);
                if (bf5Var.f.C() && bf5Var.f.m() != null) {
                    i6 |= 1 << i5;
                }
                i5++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != j1 || this.y != i6 || this.A != max || this.B != max2) {
                this.y = i6;
                this.z = j1;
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
                    bf5 bf5Var2 = (bf5) arrayList.get(i7);
                    bf5Var2.f.g0(bf5Var2.a, bf5Var2.b, bf5Var2.c - r4, bf5Var2.d - r7);
                    bf5Var2.f.g(canvas2);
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

    public final bf5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            if (((bf5) arrayList.get(i)).f.G(f, f2)) {
                return (bf5) arrayList.get(i);
            }
            i++;
        }
    }

    public final void f() {
        if (!this.C) {
            return;
        }
        this.C = false;
        vna vnaVar = this.l;
        if (vnaVar != null) {
            vnaVar.a(this.a);
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return;
            }
            bf5 bf5Var = (bf5) arrayList.get(i);
            if (bf5Var.R) {
                bf5Var.R = false;
                bf5Var.f.J();
            }
            i++;
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        bf5 bf5Var;
        nb2 nb2Var;
        boolean z2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            bf5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.L;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z2 = true;
                    this.p = z2;
                }
            }
            z2 = false;
            this.p = z2;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bf5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    bf5Var = this.o;
                    if (bf5Var != null && bf5Var == e2) {
                        nb2Var = this.a;
                        if (nb2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            n57 messageObject = nb2Var.getMessageObject();
                            if (this.p || !z || e2.L.i.q != 3 || messageObject == null) {
                                gb2 delegate = nb2Var.getDelegate();
                                bf5 bf5Var2 = this.o;
                                ImageReceiver imageReceiver = bf5Var2.f;
                                zdc zdcVar = bf5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.A(nb2Var, zdcVar);
                            } else if (messageObject.B4()) {
                                u6a.B(messageObject.K1).f(messageObject);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            bf5Var = this.o;
            if (bf5Var != null) {
                nb2Var = this.a;
                if (nb2Var.getDelegate() != null) {
                    n57 messageObject2 = nb2Var.getMessageObject();
                    if (this.p) {
                    }
                    gb2 delegate2 = nb2Var.getDelegate();
                    bf5 bf5Var22 = this.o;
                    ImageReceiver imageReceiver2 = bf5Var22.f;
                    zdc zdcVar2 = bf5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.A(nb2Var, zdcVar2);
                }
            }
            this.p = false;
            this.o = null;
        }
        this.n.c(this.o != null);
        return this.o != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:374:0x0734, code lost:
    
        if (r14 > r3[2]) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x073e, code lost:
    
        if (r3[2] > r3[3]) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x074f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(n57 n57Var) {
        yec yecVar;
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
        dsb dsbVar;
        qnc y;
        n57 n57Var2;
        ArrayList<zdc> arrayList;
        ArrayList arrayList2;
        f57 f57Var;
        cf5 cf5Var = this;
        a9c a9cVar = n57Var.k;
        if (a9cVar != null) {
            fec fecVar = a9cVar.media;
            if (fecVar instanceof yec) {
                yec yecVar2 = (yec) fecVar;
                af5 af5Var = cf5Var.b;
                if (af5Var == null) {
                    af5Var = new af5();
                    af5Var.a = new ArrayList();
                    af5Var.b = new ArrayList();
                    af5Var.c = new HashMap();
                    af5Var.h = (short) 800;
                    af5Var.i = 814.0f;
                    cf5Var.b = af5Var;
                }
                af5Var.a.clear();
                cf5Var.b.a.addAll(yecVar2.extended_media);
                af5 af5Var2 = cf5Var.b;
                float f6 = af5Var2.i;
                ArrayList arrayList3 = af5Var2.b;
                arrayList3.clear();
                HashMap hashMap = af5Var2.c;
                hashMap.clear();
                boolean z = false;
                af5Var2.e = 0;
                ArrayList arrayList4 = af5Var2.a;
                int size = arrayList4.size();
                if (size == 0) {
                    af5Var2.d = 0;
                    af5Var2.g = 0.0f;
                    af5Var2.f = 0;
                    yecVar = yecVar2;
                    i = 10;
                } else {
                    af5Var2.h = (short) 800;
                    StringBuilder sb = new StringBuilder();
                    int i7 = 0;
                    boolean z2 = false;
                    float f7 = 1.0f;
                    while (i7 < size) {
                        zdc zdcVar = (zdc) arrayList4.get(i7);
                        f57 f57Var2 = new f57();
                        f57Var2.h = i7 == size + (-1) ? true : z;
                        if (zdcVar instanceof bec) {
                            bec becVar = (bec) zdcVar;
                            i5 = becVar.w;
                            i6 = becVar.h;
                            i4 = i7;
                        } else {
                            boolean z3 = z;
                            if (zdcVar instanceof aec) {
                                fec fecVar2 = ((aec) zdcVar).media;
                                if (fecVar2 instanceof zec) {
                                    TLRPC.Photo photo = ((zec) fecVar2).photo;
                                    if (photo == null) {
                                        i4 = i7;
                                        y = null;
                                        if (y != null) {
                                            int i8 = y.w;
                                            i6 = y.h;
                                            i5 = i8;
                                        }
                                    } else {
                                        i4 = i7;
                                        y = sc4.y(photo.sizes, pm.b1(z3), z3, null, z3);
                                        if (y != null) {
                                        }
                                    }
                                } else {
                                    i4 = i7;
                                    if ((fecVar2 instanceof kec) && (dsbVar = ((kec) fecVar2).document) != null) {
                                        y = sc4.y(dsbVar.thumbs, pm.b1(z3), z3, null, z3);
                                        if (y != null) {
                                        }
                                    }
                                    y = null;
                                    if (y != null) {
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
                        f57Var2.g = f8;
                        if (f8 > 1.2f) {
                            sb.append("w");
                        } else if (f8 < 0.8f) {
                            sb.append("n");
                        } else {
                            sb.append("q");
                        }
                        float f9 = f57Var2.g;
                        f7 += f9;
                        if (f9 > 2.0f) {
                            z2 = true;
                        }
                        hashMap.put(zdcVar, f57Var2);
                        arrayList3.add(f57Var2);
                        i7 = i4 + 1;
                        z = false;
                    }
                    float f10 = 1.0f;
                    int M = pm.M(120.0f);
                    float M2 = pm.M(120.0f);
                    Point point = pm.q;
                    int min = (int) (M2 / (Math.min(point.x, point.y) / af5Var2.h));
                    float M3 = pm.M(40.0f);
                    float min2 = Math.min(point.x, point.y);
                    float f11 = af5Var2.h;
                    int i9 = (int) (M3 / (min2 / f11));
                    float f12 = f11 / f6;
                    float f13 = f7 / size;
                    float M4 = pm.M(100.0f) / f6;
                    if (size == 1) {
                        f57 f57Var3 = (f57) arrayList3.get(0);
                        float f14 = f57Var3.g;
                        short s = af5Var2.h;
                        if (f14 >= 1.0f) {
                            f4 = s;
                            f5 = ((f4 / f14) / f4) * f6;
                        } else {
                            f4 = s * ((f14 * f6) / f6);
                            f5 = f6;
                        }
                        f57Var3.a(f5 / f6, 0, 0, 0, 0, (int) f4, 15);
                        yecVar = yecVar2;
                    } else {
                        if (z2) {
                            yecVar = yecVar2;
                        } else {
                            yecVar = yecVar2;
                            if (size == 2 || size == 3 || size == 4) {
                                if (size == 2) {
                                    f57 f57Var4 = (f57) arrayList3.get(0);
                                    f57 f57Var5 = (f57) arrayList3.get(1);
                                    String sb2 = sb.toString();
                                    if (sb2.equals("ww") && f13 > f12 * 1.4d) {
                                        float f15 = f57Var4.g;
                                        float f16 = f57Var5.g;
                                        if (f15 - f16 < 0.2d) {
                                            float f17 = af5Var2.h;
                                            float round = Math.round(Math.min(f17 / f15, Math.min(f17 / f16, f6 / 2.0f))) / f6;
                                            f57Var4.a(round, 0, 0, 0, 0, af5Var2.h, 7);
                                            f57Var5.a(round, 0, 0, 1, 1, af5Var2.h, 11);
                                        }
                                    }
                                    if (sb2.equals("ww") || sb2.equals("qq")) {
                                        int i10 = af5Var2.h / 2;
                                        float f18 = i10;
                                        float round2 = Math.round(Math.min(f18 / f57Var4.g, Math.min(f18 / f57Var5.g, f6))) / f6;
                                        f57Var4.a(round2, 0, 0, 0, 0, i10, 13);
                                        f57Var5.a(round2, 1, 1, 0, 0, i10, 14);
                                        af5Var2.e = 1;
                                    } else {
                                        float f19 = af5Var2.h;
                                        float f20 = f57Var4.g;
                                        int max = (int) Math.max(f19 * 0.4f, Math.round((f19 / f20) / ((1.0f / f57Var5.g) + (1.0f / f20))));
                                        int i11 = af5Var2.h - max;
                                        if (i11 < min) {
                                            max -= min - i11;
                                        } else {
                                            min = i11;
                                        }
                                        float min3 = Math.min(f6, Math.round(Math.min(min / f57Var4.g, max / f57Var5.g))) / f6;
                                        f57Var4.a(min3, 0, 0, 0, 0, min, 13);
                                        f57Var5.a(min3, 1, 1, 0, 0, max, 14);
                                        af5Var2.e = 1;
                                    }
                                } else if (size == 3) {
                                    f57 f57Var6 = (f57) arrayList3.get(0);
                                    f57 f57Var7 = (f57) arrayList3.get(1);
                                    f57 f57Var8 = (f57) arrayList3.get(2);
                                    if (sb.charAt(0) == 'n') {
                                        float f21 = f57Var7.g;
                                        float min4 = Math.min(f6 * 0.5f, Math.round((af5Var2.h * f21) / (f57Var8.g + f21)));
                                        float f22 = f6 - min4;
                                        int max2 = (int) Math.max(min, Math.min(af5Var2.h * 0.5f, Math.round(Math.min(f57Var8.g * min4, f57Var7.g * f22))));
                                        int round3 = Math.round(Math.min((f57Var6.g * f6) + i9, af5Var2.h - max2));
                                        f57Var6.a(1.0f, 0, 0, 0, 1, round3, 13);
                                        float f23 = f22 / f6;
                                        f57Var7.a(f23, 1, 1, 0, 0, max2, 6);
                                        float f24 = min4 / f6;
                                        f57Var8.a(f24, 1, 1, 1, 1, max2, 10);
                                        short s2 = af5Var2.h;
                                        f57Var8.i = s2;
                                        f57Var6.m = new float[]{f24, f23};
                                        f57Var7.i = s2 - round3;
                                        f57Var8.j = round3;
                                        af5Var2.e = 1;
                                    } else {
                                        float round4 = Math.round(Math.min(af5Var2.h / f57Var6.g, 0.66f * f6)) / f6;
                                        f57Var6.a(round4, 0, 1, 0, 0, af5Var2.h, 7);
                                        int i12 = af5Var2.h / 2;
                                        float f25 = i12;
                                        float min5 = Math.min(f6 - round4, Math.round(Math.min(f25 / f57Var7.g, f25 / f57Var8.g))) / f6;
                                        float f26 = min5 < M4 ? M4 : min5;
                                        f57Var7.a(f26, 0, 0, 1, 1, i12, 9);
                                        f57Var8.a(f26, 1, 1, 1, 1, i12, 10);
                                        af5Var2.e = 1;
                                    }
                                } else {
                                    f57 f57Var9 = (f57) arrayList3.get(0);
                                    f57 f57Var10 = (f57) arrayList3.get(1);
                                    f57 f57Var11 = (f57) arrayList3.get(2);
                                    f57 f57Var12 = (f57) arrayList3.get(3);
                                    if (sb.charAt(0) == 'w') {
                                        float round5 = Math.round(Math.min(af5Var2.h / f57Var9.g, f6 * 0.66f)) / f6;
                                        f57Var9.a(round5, 0, 2, 0, 0, af5Var2.h, 7);
                                        float round6 = Math.round(af5Var2.h / ((f57Var10.g + f57Var11.g) + f57Var12.g));
                                        float f27 = min;
                                        int max3 = (int) Math.max(f27, Math.min(af5Var2.h * 0.4f, f57Var10.g * round6));
                                        int max4 = (int) Math.max(Math.max(f27, af5Var2.h * 0.33f), f57Var12.g * round6);
                                        int i13 = (af5Var2.h - max3) - max4;
                                        if (i13 < pm.M(58.0f)) {
                                            int M5 = pm.M(58.0f) - i13;
                                            i13 = pm.M(58.0f);
                                            int i14 = M5 / 2;
                                            max3 -= i14;
                                            max4 -= M5 - i14;
                                        }
                                        int i15 = max3;
                                        float min6 = Math.min(f6 - round5, round6) / f6;
                                        float f28 = min6 < M4 ? M4 : min6;
                                        f57Var10.a(f28, 0, 0, 1, 1, i15, 9);
                                        f57Var11.a(f28, 1, 1, 1, 1, i13, 8);
                                        f57Var12.a(f28, 2, 2, 1, 1, max4, 10);
                                        af5Var2.e = 2;
                                    } else {
                                        int max5 = Math.max(min, Math.round(f6 / ((1.0f / f57Var12.g) + ((1.0f / f57Var11.g) + (1.0f / f57Var10.g)))));
                                        float f29 = M;
                                        float f30 = max5;
                                        float min7 = Math.min(0.33f, Math.max(f29, f30 / f57Var10.g) / f6);
                                        float min8 = Math.min(0.33f, Math.max(f29, f30 / f57Var11.g) / f6);
                                        float f31 = (1.0f - min7) - min8;
                                        int round7 = Math.round(Math.min((f57Var9.g * f6) + i9, af5Var2.h - max5));
                                        f57Var9.a(min7 + min8 + f31, 0, 0, 0, 2, round7, 13);
                                        f57Var10.a(min7, 1, 1, 0, 0, max5, 6);
                                        f57Var11.a(min8, 1, 1, 1, 1, max5, 2);
                                        f57Var11.i = af5Var2.h;
                                        f57Var12.a(f31, 1, 1, 2, 2, max5, 10);
                                        short s3 = af5Var2.h;
                                        f57Var12.i = s3;
                                        f57Var10.i = s3 - round7;
                                        f57Var11.j = round7;
                                        f57Var12.j = round7;
                                        f57Var9.m = new float[]{min7, min8, f31};
                                        af5Var2.e = 1;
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
                                fArr2[i16] = Math.max(f3, ((f57) arrayList3.get(i16)).g);
                            } else {
                                f3 = f10;
                                fArr2[i16] = Math.min(f3, ((f57) arrayList3.get(i16)).g);
                            }
                            fArr2[i16] = Math.max(0.66667f, Math.min(1.7f, fArr2[i16]));
                            i16++;
                            f10 = f3;
                        }
                        ArrayList arrayList5 = new ArrayList();
                        for (int i17 = 1; i17 < size2; i17++) {
                            int i18 = size2 - i17;
                            if (i17 <= 3 && i18 <= 3) {
                                float a = af5Var2.a(0, i17, fArr2);
                                float a2 = af5Var2.a(i17, size2, fArr2);
                                ze5 ze5Var = new ze5();
                                ze5Var.a = new int[]{i17, i18};
                                ze5Var.b = new float[]{a, a2};
                                arrayList5.add(ze5Var);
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
                                            float a3 = af5Var2.a(0, i19, fArr2);
                                            int i23 = i19 + i20;
                                            float a4 = af5Var2.a(i19, i23, fArr2);
                                            float a5 = af5Var2.a(i23, size2, fArr2);
                                            ze5 ze5Var2 = new ze5();
                                            ze5Var2.a = new int[]{i19, i20, i22};
                                            i3 = i19;
                                            ze5Var2.b = new float[]{a3, a4, a5};
                                            arrayList5.add(ze5Var2);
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
                                                float a6 = af5Var2.a(0, i24, fArr2);
                                                int i30 = i24 + i25;
                                                float a7 = af5Var2.a(i24, i30, fArr2);
                                                int i31 = i30 + i27;
                                                float a8 = af5Var2.a(i30, i31, fArr2);
                                                float a9 = af5Var2.a(i31, size2, fArr2);
                                                ze5 ze5Var3 = new ze5();
                                                ze5Var3.a = new int[]{i24, i25, i27, i29};
                                                ze5Var3.b = new float[]{a6, a7, a8, a9};
                                                arrayList5.add(ze5Var3);
                                            }
                                            i27++;
                                            i26 = i2;
                                        }
                                    }
                                    i25++;
                                }
                            }
                        }
                        float f32 = (af5Var2.h / 3) << 2;
                        ze5 ze5Var4 = null;
                        float f33 = 0.0f;
                        int i32 = 0;
                        while (i32 < arrayList5.size()) {
                            ze5 ze5Var5 = (ze5) arrayList5.get(i32);
                            float f34 = Float.MAX_VALUE;
                            float f35 = f32;
                            int i33 = 0;
                            float f36 = 0.0f;
                            while (true) {
                                float[] fArr3 = ze5Var5.b;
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
                            int[] iArr = ze5Var5.a;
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
                                if (ze5Var4 != null || f2 < f33) {
                                    f33 = f2;
                                    ze5Var4 = ze5Var5;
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
                            if (ze5Var4 != null) {
                            }
                            f33 = f2;
                            ze5Var4 = ze5Var5;
                            i32++;
                            f32 = f35;
                            fArr2 = fArr;
                        }
                        float[] fArr4 = fArr2;
                        if (ze5Var4 == null) {
                            i = 10;
                            cf5Var = this;
                        } else {
                            int[] iArr2 = ze5Var4.a;
                            int i36 = 0;
                            int i37 = 0;
                            while (i36 < iArr2.length) {
                                int i38 = iArr2[i36];
                                float f38 = ze5Var4.b[i36];
                                int i39 = af5Var2.h;
                                int i40 = i38 - 1;
                                af5Var2.e = Math.max(af5Var2.e, i40);
                                f57 f57Var13 = null;
                                int i41 = 0;
                                while (i41 < i38) {
                                    int i42 = (int) (fArr4[i37] * f38);
                                    i39 -= i42;
                                    f57 f57Var14 = (f57) arrayList3.get(i37);
                                    int i43 = i36 == 0 ? 4 : 0;
                                    ze5 ze5Var6 = ze5Var4;
                                    if (i36 == iArr2.length - 1) {
                                        i43 |= 8;
                                    }
                                    if (i41 == 0) {
                                        i43 |= 1;
                                    }
                                    if (i41 == i40) {
                                        i43 |= 2;
                                        f57Var13 = f57Var14;
                                    }
                                    int i44 = i41;
                                    f57Var14.a(Math.max(M4, f38 / f6), i44, i41, i36, i36, i42, i43);
                                    i37++;
                                    i41 = i44 + 1;
                                    ze5Var4 = ze5Var6;
                                }
                                f57Var13.e += i39;
                                f57Var13.i += i39;
                                i36++;
                                ze5Var4 = ze5Var4;
                            }
                        }
                    }
                    for (int i45 = 0; i45 < size; i45++) {
                        f57 f57Var15 = (f57) arrayList3.get(i45);
                        if (f57Var15.b == af5Var2.e || (f57Var15.l & 2) != 0) {
                            f57Var15.i += jq7.d3;
                        }
                        if ((f57Var15.l & 1) != 0) {
                            f57Var15.k = true;
                        }
                        if (f57Var15.k) {
                            int i46 = f57Var15.i;
                            if (i46 != 1000) {
                                f57Var15.i = i46 + jq7.s1;
                            }
                            f57Var15.e += jq7.s1;
                        } else if ((f57Var15.l & 2) != 0) {
                            int i47 = f57Var15.i;
                            if (i47 != 1000) {
                                f57Var15.i = i47 - 108;
                            } else {
                                int i48 = f57Var15.j;
                                if (i48 != 0) {
                                    f57Var15.j = i48 + jq7.s1;
                                }
                            }
                        }
                    }
                    int i49 = 0;
                    while (i49 < size) {
                        f57 f57Var16 = (f57) arrayList3.get(i49);
                        if (f57Var16.a == 0) {
                            f57Var16.i += jq7.d3;
                        }
                        if ((f57Var16.l & 2) != 0) {
                            f57Var16.k = true;
                        }
                        af5Var2.e = Math.max(af5Var2.e, (int) f57Var16.b);
                        af5Var2.f = Math.max(af5Var2.f, (int) f57Var16.d);
                        byte b = f57Var16.c;
                        byte b2 = f57Var16.d;
                        byte b3 = f57Var16.a;
                        int i50 = (b2 - b) + 1;
                        float[] fArr5 = new float[i50];
                        Arrays.fill(fArr5, 0.0f);
                        int size3 = arrayList3.size();
                        int i51 = 0;
                        while (i51 < size3) {
                            f57 f57Var17 = (f57) arrayList3.get(i51);
                            if (f57Var17 != f57Var16 && f57Var17.b < b3) {
                                int min9 = Math.min((int) f57Var17.d, (int) b2) - b;
                                int max6 = Math.max(f57Var17.c - b, 0);
                                while (max6 <= min9) {
                                    fArr5[max6] = fArr5[max6] + f57Var17.e;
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
                        f57Var16.o = f39;
                        i49 = i52 + 1;
                    }
                    for (int i54 = 0; i54 < size; i54++) {
                        f57 f57Var18 = (f57) arrayList3.get(i54);
                        byte b4 = f57Var18.c;
                        int i55 = af5Var2.e + 1;
                        float[] fArr6 = new float[i55];
                        Arrays.fill(fArr6, 0.0f);
                        int size4 = arrayList3.size();
                        for (int i56 = 0; i56 < size4; i56++) {
                            f57 f57Var19 = (f57) arrayList3.get(i56);
                            if (f57Var19 != f57Var18 && f57Var19.d < b4) {
                                for (int i57 = f57Var19.a; i57 <= f57Var19.b; i57++) {
                                    fArr6[i57] = fArr6[i57] + f57Var19.f;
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
                        f57Var18.n = f41;
                    }
                    int[] iArr3 = new int[10];
                    Arrays.fill(iArr3, 0);
                    int size5 = arrayList3.size();
                    for (int i59 = 0; i59 < size5; i59++) {
                        f57 f57Var20 = (f57) arrayList3.get(i59);
                        int i60 = f57Var20.e;
                        for (int i61 = f57Var20.c; i61 <= f57Var20.d; i61++) {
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
                    af5Var2.d = i62;
                    float[] fArr7 = new float[10];
                    Arrays.fill(fArr7, 0.0f);
                    int size6 = arrayList3.size();
                    for (int i65 = 0; i65 < size6; i65++) {
                        f57 f57Var21 = (f57) arrayList3.get(i65);
                        float f43 = f57Var21.f;
                        for (int i66 = f57Var21.a; i66 <= f57Var21.b; i66++) {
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
                    af5Var2.g = f44;
                    cf5Var = this;
                }
                int i68 = cf5Var.m;
                nb2 nb2Var = cf5Var.a;
                if (i68 > 0) {
                    cf5Var.f = i68;
                    n57Var2 = n57Var;
                } else {
                    if (pm.S1()) {
                        cf5Var.f = pm.S0() - pm.M(122.0f);
                        n57Var2 = n57Var;
                    } else {
                        n57Var2 = n57Var;
                        cf5Var.f = Math.min(nb2Var.getParentWidth(), pm.q.y) - pm.M((nb2Var.Q(n57Var2) ? i : 0) + 64);
                    }
                    boolean q3 = nb2Var.q3();
                    int i69 = cf5Var.f;
                    if (q3) {
                        cf5Var.f = i69 - pm.M(52.0f);
                    } else {
                        cf5Var.f = i69 - nb2Var.getCompactAvatarColumnWidth();
                    }
                }
                yec yecVar3 = yecVar;
                int i70 = 0;
                while (true) {
                    int size7 = yecVar3.extended_media.size();
                    arrayList = yecVar3.extended_media;
                    arrayList2 = cf5Var.c;
                    if (i70 >= size7) {
                        break;
                    }
                    zdc zdcVar2 = arrayList.get(i70);
                    bf5 bf5Var = i70 >= arrayList2.size() ? null : (bf5) arrayList2.get(i70);
                    if (bf5Var == null) {
                        af5 af5Var3 = cf5Var.b;
                        if (zdcVar2 == null) {
                            af5Var3.getClass();
                            f57Var = null;
                        } else {
                            f57Var = (f57) af5Var3.c.get(zdcVar2);
                        }
                        bf5 bf5Var2 = new bf5(nb2Var, n57Var2, zdcVar2, yecVar3.extended_media.size() != 1, (int) ((f57Var.e / 1000.0f) * cf5Var.f), (int) (f57Var.f * cf5Var.b.i));
                        String str = zdcVar2.attachPath;
                        if (str != null) {
                            bf5Var2.K = str;
                        } else if (yecVar3.extended_media.size() == 1) {
                            a9c a9cVar2 = n57Var2.k;
                            bf5Var2.K = a9cVar2 != null ? a9cVar2.attachPath : null;
                        }
                        if (!TextUtils.isEmpty(bf5Var2.K)) {
                            cr3.q(nb2Var.g6).a(bf5Var2.K, n57Var2, bf5Var2);
                            if (n57Var2.B4()) {
                                bf5Var2.L.n(false, zdcVar2.uploadProgress);
                            }
                        }
                        if (nb2Var.R0 && !bf5Var2.R) {
                            bf5Var2.R = true;
                            bf5Var2.f.H();
                        }
                        arrayList2.add(bf5Var2);
                    } else {
                        bf5Var.c(zdcVar2, n57Var2);
                    }
                    i70++;
                }
                int size8 = arrayList.size();
                while (size8 < arrayList2.size()) {
                    bf5 bf5Var3 = size8 >= arrayList2.size() ? null : (bf5) arrayList2.get(size8);
                    if (bf5Var3 != null) {
                        if (bf5Var3.R) {
                            bf5Var3.R = false;
                            bf5Var3.f.J();
                        }
                        arrayList2.remove(size8);
                        size8--;
                    }
                    size8++;
                }
                i(n57Var);
                af5 af5Var4 = cf5Var.b;
                cf5Var.g = (int) ((af5Var4.d / 1000.0f) * cf5Var.f);
                cf5Var.h = (int) (af5Var4.g * af5Var4.i);
                if (cf5Var.i) {
                    tre treVar = new tre(oxa.j1(false, md6.H(',', "UnlockPaidContent", (int) yecVar3.stars_amount), 0.7f, null), 14.0f, pm.o());
                    cf5Var.q = treVar;
                    if (treVar.c > cf5Var.g - pm.M(30.0f)) {
                        cf5Var.q = new tre(oxa.j1(false, md6.H(',', "UnlockPaidContentShort", (int) yecVar3.stars_amount), 0.7f, null), 14.0f, pm.o());
                    }
                }
                if (cf5Var.r == null || cf5Var.s != yecVar3.stars_amount) {
                    long j = yecVar3.stars_amount;
                    cf5Var.s = j;
                    cf5Var.r = new tre(oxa.d1(md6.H(',', "PaidMediaPrice", (int) j), 0.9f, null), 12.0f, pm.o());
                }
            }
        }
    }

    public final void i(n57 n57Var) {
        int compactAvatarColumnWidth;
        float f;
        yec yecVar;
        boolean z;
        boolean z2;
        int i;
        nb2 nb2Var = this.a;
        boolean z3 = false;
        boolean z4 = nb2Var.Gb > 0 || (nb2Var.z1 && !TextUtils.isEmpty(n57Var.z));
        boolean z5 = ((nb2Var.z1 || TextUtils.isEmpty(n57Var.z)) && nb2Var.R.p && !nb2Var.F7) ? false : true;
        int i2 = this.m;
        float f2 = 1000.0f;
        if (i2 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i2;
        } else {
            if (pm.S1()) {
                this.f = pm.S0() - pm.M(122.0f);
            } else {
                this.f = Math.min(nb2Var.getParentWidth(), pm.q.y) - pm.M((nb2Var.Q(n57Var) ? 10 : 0) + 64);
            }
            boolean q3 = nb2Var.q3();
            int i3 = this.f;
            if (q3) {
                compactAvatarColumnWidth = i3 - pm.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i3 - nb2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i2 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        af5 af5Var = this.b;
        this.g = (int) ((af5Var.d / 1000.0f) * f * i2);
        this.h = (int) (af5Var.g * af5Var.i);
        this.i = false;
        int M = pm.M(1.0f);
        int M2 = pm.M(4.0f);
        char c = 2;
        int M3 = pm.M(r11 - (yda.U0 > 2 ? 2 : 0));
        int min = Math.min(pm.M(3.0f), M3);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            f57 f57Var = null;
            if (i4 >= arrayList.size()) {
                break;
            }
            bf5 bf5Var = (bf5) arrayList.get(i4);
            af5 af5Var2 = this.b;
            char c2 = c;
            zdc zdcVar = bf5Var.J;
            boolean z6 = z3;
            ImageReceiver imageReceiver = bf5Var.f;
            if (zdcVar == null) {
                af5Var2.getClass();
            } else {
                f57Var = (f57) af5Var2.c.get(zdcVar);
            }
            if (f57Var == null) {
                z = z4;
                z2 = z5;
                i = M;
            } else {
                float f4 = (f57Var.o / f3) * f;
                float f5 = this.f;
                int i5 = (int) (f4 * f5);
                z = z4;
                float f6 = f57Var.n;
                float f7 = this.b.i;
                int i6 = (int) (f6 * f7);
                int i7 = (int) ((f57Var.e / f3) * f * f5);
                int i8 = (int) (f57Var.f * f7);
                int i9 = i7;
                int i10 = f57Var.l;
                if ((i10 & 1) == 0) {
                    i5 += M;
                    i9 -= M;
                }
                if ((i10 & 4) == 0) {
                    i6 += M;
                    i8 -= M;
                }
                int i11 = i6;
                int i12 = i8;
                if ((i10 & 2) == 0) {
                    i9 -= M;
                }
                int i13 = i9;
                if ((i10 & 8) == 0) {
                    i12 -= M;
                }
                z2 = z5;
                int i14 = i12;
                bf5Var.a = i5;
                bf5Var.b = i11;
                i = M;
                bf5Var.c = i5 + i13;
                bf5Var.d = i11 + i14;
                imageReceiver.g0(i5, i11, i13, i14);
                int i15 = f57Var.l;
                int i16 = i15 & 4;
                int i17 = (i16 == 0 || (i15 & 1) == 0 || z) ? M2 : M3;
                int i18 = (i16 == 0 || (i15 & 2) == 0 || z) ? M2 : M3;
                int i19 = i15 & 8;
                int i20 = (i19 == 0 || (i15 & 1) == 0 || z2) ? M2 : M3;
                int i21 = (i19 == 0 || (i15 & 2) == 0 || z2) ? M2 : M3;
                if (!z2) {
                    if (n57Var.c4()) {
                        i21 = M2;
                    } else {
                        i20 = M2;
                    }
                }
                if (!z && nb2Var.H) {
                    if (n57Var.c4()) {
                        i18 = min;
                    } else {
                        i17 = min;
                    }
                }
                imageReceiver.p0(i17, i18, i21, i20);
                float[] fArr = bf5Var.s;
                float f8 = i17;
                fArr[1] = f8;
                fArr[z6 ? 1 : 0] = f8;
                float f9 = i18;
                fArr[3] = f9;
                fArr[c2] = f9;
                float f10 = i21;
                fArr[5] = f10;
                fArr[4] = f10;
                float f11 = i20;
                fArr[7] = f11;
                fArr[6] = f11;
                if (n57Var.B4()) {
                    bf5Var.b(3);
                }
                this.i = (this.i || bf5Var.h) ? true : z6 ? 1 : 0;
            }
            i4++;
            f2 = f3;
            c = c2;
            z3 = z6 ? 1 : 0;
            z4 = z;
            M = i;
            z5 = z2;
        }
        boolean z7 = z3;
        if (!this.i || (yecVar = (yec) n57Var.k.media) == null) {
            return;
        }
        tre treVar = new tre(oxa.j1(z7, md6.H(',', "UnlockPaidContent", (int) yecVar.stars_amount), 0.7f, null), 14.0f, pm.o());
        this.q = treVar;
        if (treVar.c > this.g - pm.M(30.0f)) {
            this.q = new tre(oxa.j1(false, md6.H(',', "UnlockPaidContentShort", (int) yecVar.stars_amount), 0.7f, null), 14.0f, pm.o());
        }
    }
}
