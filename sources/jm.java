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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class jm extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final uc w = new uc(2);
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
    public am k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public jm(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new zl(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return fma.o() == 0 ? 0 : 2;
    }

    public static fm g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        fm fmVar = (fm) hashMap.get(Integer.valueOf(i));
        if (fmVar != null) {
            return fmVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        fm fmVar2 = new fm(i);
        hashMap2.put(valueOf, fmVar2);
        return fmVar2;
    }

    public static jm l(int i, int i2, TLRPC.Document document) {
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
        jm jmVar = (jm) longSparseArray.get(document.id);
        if (jmVar != null) {
            return jmVar;
        }
        long j = document.id;
        jm jmVar2 = new jm(i2, i, document);
        longSparseArray.put(j, jmVar2);
        return jmVar2;
    }

    public static jm m(int i, long j, String str, int i2) {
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
        jm jmVar = (jm) longSparseArray.get(j);
        if (jmVar != null) {
            return jmVar;
        }
        jm jmVar2 = new jm();
        jmVar2.l = 1.0f;
        jmVar2.n = null;
        jmVar2.o = null;
        jmVar2.h = i;
        jmVar2.g = i2;
        jmVar2.x();
        jmVar2.f = j;
        jmVar2.i = str;
        g(i).b(j, new zl(jmVar2, b));
        longSparseArray.put(j, jmVar2);
        return jmVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        am amVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                jm jmVar = (jm) longSparseArray.valueAt(i2);
                if (jmVar != null && (amVar = jmVar.k) != null) {
                    if (z) {
                        amVar.v0 = true;
                        amVar.u0 = true;
                        amVar.M(1);
                        ym m = amVar.m();
                        if (m != null) {
                            boolean z3 = amVar.w0;
                            if (!m.o0) {
                                m.w0 = z3;
                            }
                            m.start();
                        } else {
                            d99 y = amVar.y();
                            if (y != null) {
                                y.start();
                            }
                        }
                    } else {
                        amVar.u0 = false;
                        amVar.v0 = false;
                        amVar.M(0);
                        amVar.x0();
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
                    jm jmVar = (jm) longSparseArray.get(keyAt);
                    if (jmVar == null || !jmVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        jmVar.i(true);
                    }
                }
            }
        }
    }

    public static void w() {
        t = wc6.e(16388);
        u = wc6.e(8200);
    }

    public final void a(rm rmVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(rmVar)) {
            this.c.add(rmVar);
        }
        u();
    }

    public final void b(View view) {
        if (view instanceof t7a) {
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
        if (!k() && !k97.C4(this.e)) {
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
        am amVar = this.k;
        if (amVar == null) {
            return;
        }
        amVar.j0(getBounds());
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
        return ul.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return ul.M(this.d);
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
        xnb d;
        String str;
        sr5 sr5Var;
        sr5 b;
        xq5 xq5Var;
        sr5 sr5Var2;
        Drawable g;
        Drawable drawable;
        am amVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            am amVar2 = this.k;
            if (amVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (amVar2 == null) {
                    am amVar3 = new am(this, b2);
                    this.k = amVar3;
                    amVar3.d = this.h;
                    amVar3.A1 = true;
                    if (i2 == 12) {
                        amVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.p1 = this.p;
                }
                if (i2 != 0) {
                    this.k.w1 = iq1.p(i2 == 12 ? 2 : i2, "_");
                }
                this.k.z1 = true;
                boolean z2 = (fma.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || fma.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize x2 = df4.x(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = sr5.b(document2);
                    str3 = str3.concat("_g");
                    d = sr3.d(this.e.thumbs, svb.m6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = sr3.d(this.e.thumbs, svb.m6, 0.2f, true);
                        if (d != null && k97.L2(this.e, true)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = str3;
                        sr5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            sr5Var2 = null;
                            g = yx3.g(k97.V(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.g0(new ym(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    am amVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    amVar4.Y(null, null, sr5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        sr5 c = i2 == 16 ? sr5.c(x2, this.e) : sr5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            am amVar5 = this.k;
                                            sr5 c2 = sr5.c(x2, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            amVar5.Y(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean L2 = k97.L2(this.e, true);
                                            am amVar6 = this.k;
                                            if (L2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                amVar6.Z(sr5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                sr5 c3 = sr5.c(x2, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                amVar6.Z(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        sr5 c4 = i2 == 17 ? sr5.c(x2, this.e) : sr5Var2;
                                        am amVar7 = this.k;
                                        sr5 c5 = sr5.c(x2, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        amVar7.Y(sr5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                v(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.m0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.m0(6656);
                                }
                                amVar = this.k;
                                amVar.S0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    amVar.u0 = false;
                                    amVar.v0 = false;
                                    amVar.M(0);
                                } else {
                                    amVar.v0 = true;
                                    amVar.u0 = true;
                                    amVar.M(1);
                                    i = 0;
                                }
                                this.k.x0 = true;
                                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ul.M(6.0f) : i2 == 24 ? ul.M(14.0f) : i);
                                u();
                                j();
                            }
                        } else {
                            sr5Var2 = null;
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
                        amVar = this.k;
                        amVar.S0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        amVar.u0 = false;
                        amVar.v0 = false;
                        amVar.M(0);
                        this.k.x0 = true;
                        this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ul.M(6.0f) : i2 == 24 ? ul.M(14.0f) : i);
                        u();
                        j();
                    }
                    String str8 = (i2 != 0 ? iq1.p(i2, "_") : "") + this.f + "@" + str3;
                    if (fma.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (xq5Var = rr5.z().e) == null || !((LinkedHashMap) xq5Var.c).containsKey(str8)) {
                        xnb d2 = sr3.d(this.e.thumbs, svb.m6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && k97.L2(this.e, true)) {
                            d2.e = 512;
                            d2.f = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = sr5.b(this.e);
                }
                sr5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                sr5Var2 = null;
                g = yx3.g(k97.V(this.e, null, null));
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
                amVar = this.k;
                amVar.S0 = true;
                if (i2 != 12) {
                }
                i = 0;
                amVar.u0 = false;
                amVar.v0 = false;
                amVar.M(0);
                this.k.x0 = true;
                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ul.M(6.0f) : i2 == 24 ? ul.M(14.0f) : i);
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
                rm rmVar = (rm) this.c.get(i2);
                if (rmVar != null) {
                    rmVar.invalidate();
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
            TLRPC.InputStickerSet j1 = k97.j1(document);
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

    public final void n(rm rmVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(rmVar);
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
        am amVar = this.k;
        if (amVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            amVar.s = j;
        }
    }

    public final void q(String str) {
        am amVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (amVar = this.k) == null) {
            if (amVar == null) {
                amVar = new am(this, (byte) 0);
                this.k = amVar;
                amVar.d = this.h;
                amVar.A1 = true;
                if (i == 12) {
                    amVar.y = true;
                }
            }
            this.j = true;
            amVar.g0(yx3.g(str));
            this.k.B0 = true;
        }
    }

    public final void s(long j) {
        am amVar = this.k;
        if (amVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (amVar.y() != null) {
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
        am amVar = this.k;
        if (amVar != null) {
            amVar.setAlpha(f);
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
        return f10.k(sb, document == null ? "null" : k97.V(document, null, null), "}");
    }

    public final void u() {
        ArrayList arrayList;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            boolean z = (arrayList2 != null && arrayList2.size() > 0) || ((arrayList = this.c) != null && arrayList.size() > 0) || this.m;
            if (z != this.a) {
                this.a = z;
                am amVar = this.k;
                if (z) {
                    amVar.I();
                } else {
                    amVar.K();
                }
                if (this.a) {
                    return;
                }
                uc ucVar = w;
                ul.r(ucVar);
                ul.f3(ucVar, 5000L);
            }
        }
    }

    public final void v(am amVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            amVar.N(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            amVar.N(1);
        } else if (i == 17) {
            amVar.N(0);
        }
    }

    public final void x() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(svb.o2.descent()) + Math.abs(svb.o2.ascent())) * 1.15f) / ul.p);
            return;
        }
        TextPaint[] textPaintArr = svb.y2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(svb.y2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / ul.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(svb.y2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / ul.p);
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
            this.d = yt7.V1;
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

    public jm(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}
