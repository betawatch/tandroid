// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class qm extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final vc w = new vc(2);
    public static HashMap x;
    public boolean a;
    public ArrayList b;
    public ArrayList c;
    public int d;
    public TLRPC.Document e;
    public long f;
    public int g;
    public int h;
    public String i;
    public boolean j;
    public hm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public qm(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new gm(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return doa.o() == 0 ? 0 : 2;
    }

    public static mm g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        mm mmVar = (mm) hashMap.get(Integer.valueOf(i));
        if (mmVar != null) {
            return mmVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        mm mmVar2 = new mm(i);
        hashMap2.put(valueOf, mmVar2);
        return mmVar2;
    }

    public static qm l(int i, int i2, TLRPC.Document document) {
        if (r == null) {
            r = new SparseArray();
        }
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        qm qmVar = (qm) longSparseArray.get(document.id);
        if (qmVar != null) {
            return qmVar;
        }
        long j = document.id;
        qm qmVar2 = new qm(i2, i, document);
        longSparseArray.put(j, qmVar2);
        return qmVar2;
    }

    public static qm m(int i, long j, String str, int i2) {
        if (r == null) {
            r = new SparseArray();
        }
        byte b = 1;
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        qm qmVar = (qm) longSparseArray.get(j);
        if (qmVar != null) {
            return qmVar;
        }
        qm qmVar2 = new qm();
        qmVar2.l = 1.0f;
        qmVar2.n = null;
        qmVar2.o = null;
        qmVar2.h = i;
        qmVar2.g = i2;
        qmVar2.x();
        qmVar2.f = j;
        qmVar2.i = str;
        g(i).b(j, new gm(qmVar2, b));
        longSparseArray.put(j, qmVar2);
        return qmVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        hm hmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                qm qmVar = (qm) longSparseArray.valueAt(i2);
                if (qmVar != null && (hmVar = qmVar.k) != null) {
                    if (z) {
                        hmVar.v0 = true;
                        hmVar.u0 = true;
                        hmVar.M(1);
                        fn m = hmVar.m();
                        if (m != null) {
                            boolean z3 = hmVar.w0;
                            if (!m.o0) {
                                m.w0 = z3;
                            }
                            m.start();
                        } else {
                            ab9 y = hmVar.y();
                            if (y != null) {
                                y.start();
                            }
                        }
                    } else {
                        hmVar.u0 = false;
                        hmVar.v0 = false;
                        hmVar.M(0);
                        hmVar.x0();
                    }
                }
            }
        }
    }

    public static void t() {
        if (r != null) {
            w();
            for (int i = 0; i < r.size(); i++) {
                LongSparseArray longSparseArray = (LongSparseArray) r.valueAt(i);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    long keyAt = longSparseArray.keyAt(i2);
                    qm qmVar = (qm) longSparseArray.get(keyAt);
                    if (qmVar == null || !qmVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        qmVar.i(true);
                    }
                }
            }
        }
    }

    public static void w() {
        t = we6.e(16388);
        u = we6.e(8200);
    }

    public final void a(ym ymVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(ymVar)) {
            this.c.add(ymVar);
        }
        u();
    }

    public final void b(View view) {
        if (view instanceof k9a) {
            throw new RuntimeException();
        }
        this.m = false;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.b = arrayList;
        }
        if (!arrayList.contains(view)) {
            this.b.add(view);
        }
        u();
    }

    public final boolean c() {
        boolean z = true;
        if (this.g == 19) {
            return true;
        }
        Boolean bool = this.n;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.e == null) {
            return false;
        }
        if (!k() && !xa7.D4(this.e)) {
            z = false;
        }
        this.n = Boolean.valueOf(z);
        return z;
    }

    public final void d() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.m = false;
        u();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        hm hmVar = this.k;
        if (hmVar == null) {
            return;
        }
        hmVar.j0(getBounds());
        this.k.setAlpha(this.l);
        this.k.h(canvas, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return (int) (this.l * 255.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return bm.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return bm.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final long h() {
        TLRPC.Document document = this.e;
        return document != null ? document.id : this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x03a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z) {
        aqb d;
        String str;
        qt5 qt5Var;
        qt5 b;
        vs5 vs5Var;
        qt5 qt5Var2;
        Drawable g;
        Drawable drawable;
        hm hmVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            hm hmVar2 = this.k;
            if (hmVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (hmVar2 == null) {
                    hm hmVar3 = new hm(this, b2);
                    this.k = hmVar3;
                    hmVar3.d = this.h;
                    hmVar3.A1 = true;
                    if (i2 == 12) {
                        hmVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.p1 = this.p;
                }
                if (i2 != 0) {
                    this.k.w1 = ds1.q(i2 == 12 ? 2 : i2, "_");
                }
                this.k.z1 = true;
                boolean z2 = (doa.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
                if (i2 == 13 || i2 == 16) {
                    z2 = true;
                }
                if (i2 == 24 || i2 == 27) {
                    z2 = false;
                }
                String str3 = this.d + "_" + this.d;
                if (i2 == 12) {
                    str3 = str3.concat("_d_nostream");
                }
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || doa.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize x2 = uf4.x(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = qt5.b(document2);
                    str3 = str3.concat("_g");
                    d = is3.d(this.e.thumbs, vxb.g6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = is3.d(this.e.thumbs, vxb.g6, 0.2f, true);
                        if (d != null && xa7.M2(this.e, true)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = str3;
                        qt5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            qt5Var2 = null;
                            g = oy3.g(xa7.V(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.g0(new fn(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    hm hmVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    hmVar4.Y(null, null, qt5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        qt5 c = i2 == 16 ? qt5.c(x2, this.e) : qt5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            hm hmVar5 = this.k;
                                            qt5 c2 = qt5.c(x2, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            hmVar5.Y(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean M2 = xa7.M2(this.e, true);
                                            hm hmVar6 = this.k;
                                            if (M2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                hmVar6.Z(qt5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                qt5 c3 = qt5.c(x2, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                hmVar6.Z(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        qt5 c4 = i2 == 17 ? qt5.c(x2, this.e) : qt5Var2;
                                        hm hmVar7 = this.k;
                                        qt5 c5 = qt5.c(x2, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        hmVar7.Y(qt5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                v(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.m0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.m0(6656);
                                }
                                hmVar = this.k;
                                hmVar.S0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    hmVar.u0 = false;
                                    hmVar.v0 = false;
                                    hmVar.M(0);
                                } else {
                                    hmVar.v0 = true;
                                    hmVar.u0 = true;
                                    hmVar.M(1);
                                    i = 0;
                                }
                                this.k.x0 = true;
                                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? bm.M(6.0f) : i2 == 24 ? bm.M(14.0f) : i);
                                u();
                                j();
                            }
                        } else {
                            qt5Var2 = null;
                        }
                        drawable = d;
                        if (str2 != null) {
                        }
                        v(this.k);
                        if (i2 != 13) {
                        }
                        this.k.m0(7);
                        if (i2 != 9) {
                        }
                        this.k.m0(6656);
                        hmVar = this.k;
                        hmVar.S0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        hmVar.u0 = false;
                        hmVar.v0 = false;
                        hmVar.M(0);
                        this.k.x0 = true;
                        this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? bm.M(6.0f) : i2 == 24 ? bm.M(14.0f) : i);
                        u();
                        j();
                    }
                    String str8 = (i2 != 0 ? ds1.q(i2, "_") : "") + this.f + "@" + str3;
                    if (doa.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (vs5Var = pt5.z().e) == null || !((LinkedHashMap) vs5Var.c).containsKey(str8)) {
                        aqb d2 = is3.d(this.e.thumbs, vxb.g6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && xa7.M2(this.e, true)) {
                            d2.e = 512;
                            d2.f = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = qt5.b(this.e);
                }
                qt5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                qt5Var2 = null;
                g = oy3.g(xa7.V(this.e, null, null));
                if (g != null) {
                }
                drawable = d;
                if (str2 != null) {
                }
                v(this.k);
                if (i2 != 13) {
                }
                this.k.m0(7);
                if (i2 != 9) {
                }
                this.k.m0(6656);
                hmVar = this.k;
                hmVar.S0 = true;
                if (i2 != 12) {
                }
                i = 0;
                hmVar.u0 = false;
                hmVar.v0 = false;
                hmVar.M(0);
                this.k.x0 = true;
                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? bm.M(6.0f) : i2 == 24 ? bm.M(14.0f) : i);
                u();
                j();
            }
        }
    }

    public final void j() {
        if (this.b != null) {
            for (int i = 0; i < this.b.size(); i++) {
                View view = (View) this.b.get(i);
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (this.c != null) {
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                ym ymVar = (ym) this.c.get(i2);
                if (ymVar != null) {
                    ymVar.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r2 != 2964141614563343L) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k() {
        Boolean bool = this.o;
        if (bool != null) {
            return bool.booleanValue();
        }
        TLRPC.Document document = this.e;
        boolean z = false;
        if (document != null) {
            TLRPC.InputStickerSet j1 = xa7.j1(document);
            if (!(j1 instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses)) {
                if (j1 instanceof TLRPC.TL_inputStickerSetID) {
                    long j = j1.id;
                    if (j != 773947703670341676L) {
                    }
                }
                this.o = Boolean.valueOf(z);
            }
            z = true;
            this.o = Boolean.valueOf(z);
        }
        return z;
    }

    public final void n(ym ymVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(ymVar);
        }
        this.m = false;
        u();
    }

    public final void o(View view) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        this.m = false;
        u();
    }

    public final void p(long j) {
        hm hmVar = this.k;
        if (hmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            hmVar.s = j;
        }
    }

    public final void q(String str) {
        hm hmVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (hmVar = this.k) == null) {
            if (hmVar == null) {
                hmVar = new hm(this, (byte) 0);
                this.k = hmVar;
                hmVar.d = this.h;
                hmVar.A1 = true;
                if (i == 12) {
                    hmVar.y = true;
                }
            }
            this.j = true;
            hmVar.g0(oy3.g(str));
            this.k.B0 = true;
        }
    }

    public final void s(long j) {
        hm hmVar = this.k;
        if (hmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (hmVar.y() != null) {
                this.k.y().R(j);
            }
            if (this.k.m() != null) {
                this.k.m().D(j);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        hm hmVar = this.k;
        if (hmVar != null) {
            hmVar.setAlpha(f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k == null || this.e == null) {
            this.p = colorFilter;
        } else if (c()) {
            this.k.p1 = colorFilter;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        return o40.l(sb, document == null ? "null" : xa7.V(document, null, null), "}");
    }

    public final void u() {
        ArrayList arrayList;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            boolean z = (arrayList2 != null && arrayList2.size() > 0) || ((arrayList = this.c) != null && arrayList.size() > 0) || this.m;
            if (z != this.a) {
                this.a = z;
                hm hmVar = this.k;
                if (z) {
                    hmVar.I();
                } else {
                    hmVar.K();
                }
                if (this.a) {
                    return;
                }
                vc vcVar = w;
                bm.r(vcVar);
                bm.g3(vcVar, 5000L);
            }
        }
    }

    public final void v(hm hmVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            hmVar.N(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            hmVar.N(1);
        } else if (i == 17) {
            hmVar.N(0);
        }
    }

    public final void x() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(vxb.i2.descent()) + Math.abs(vxb.i2.ascent())) * 1.15f) / bm.p);
            return;
        }
        TextPaint[] textPaintArr = vxb.s2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(vxb.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / bm.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(vxb.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / bm.p);
            return;
        }
        if (i == 14 || i == 15 || i == 17) {
            this.d = 100;
            return;
        }
        if (i == 11 || i == 22) {
            this.d = 56;
            return;
        }
        if (i == 27) {
            this.d = 50;
            return;
        }
        if (i == 24) {
            this.d = ov7.V1;
            return;
        }
        if (i == 23) {
            this.d = 14;
        } else if (i == 21) {
            this.d = 90;
        } else {
            this.d = 34;
        }
    }

    public qm(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}
