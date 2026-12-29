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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class cn extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final sd w = new sd(2);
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
    public tm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public cn(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new sm(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return apa.o() == 0 ? 0 : 2;
    }

    public static ym g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        ym ymVar = (ym) hashMap.get(Integer.valueOf(i));
        if (ymVar != null) {
            return ymVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        ym ymVar2 = new ym(i);
        hashMap2.put(valueOf, ymVar2);
        return ymVar2;
    }

    public static cn l(int i, int i2, TLRPC.Document document) {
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
        cn cnVar = (cn) longSparseArray.get(document.id);
        if (cnVar != null) {
            return cnVar;
        }
        long j = document.id;
        cn cnVar2 = new cn(i2, i, document);
        longSparseArray.put(j, cnVar2);
        return cnVar2;
    }

    public static cn m(int i, long j, String str, int i2) {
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
        cn cnVar = (cn) longSparseArray.get(j);
        if (cnVar != null) {
            return cnVar;
        }
        cn cnVar2 = new cn();
        cnVar2.l = 1.0f;
        cnVar2.n = null;
        cnVar2.o = null;
        cnVar2.h = i;
        cnVar2.g = i2;
        cnVar2.w();
        cnVar2.f = j;
        cnVar2.i = str;
        g(i).b(j, new sm(cnVar2, b));
        longSparseArray.put(j, cnVar2);
        return cnVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        tm tmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                cn cnVar = (cn) longSparseArray.valueAt(i2);
                if (cnVar != null && (tmVar = cnVar.k) != null) {
                    if (z) {
                        tmVar.y0 = true;
                        tmVar.x0 = true;
                        tmVar.L(1);
                        rn l = tmVar.l();
                        if (l != null) {
                            boolean z3 = tmVar.z0;
                            if (!l.r0) {
                                l.x0 = z3;
                            }
                            l.start();
                        } else {
                            ic9 x2 = tmVar.x();
                            if (x2 != null) {
                                x2.start();
                            }
                        }
                    } else {
                        tmVar.x0 = false;
                        tmVar.y0 = false;
                        tmVar.L(0);
                        tmVar.v0();
                    }
                }
            }
        }
    }

    public static void s() {
        if (r != null) {
            v();
            for (int i = 0; i < r.size(); i++) {
                LongSparseArray longSparseArray = (LongSparseArray) r.valueAt(i);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    long keyAt = longSparseArray.keyAt(i2);
                    cn cnVar = (cn) longSparseArray.get(keyAt);
                    if (cnVar == null || !cnVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        cnVar.i(true);
                    }
                }
            }
        }
    }

    public static void v() {
        t = tuh.e(16388);
        u = tuh.e(8200);
    }

    public final void a(kn knVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(knVar)) {
            this.c.add(knVar);
        }
        t();
    }

    public final void b(View view) {
        if (view instanceof taa) {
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
        t();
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
        if (!k() && !dc7.P4(this.e)) {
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
        t();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        tm tmVar = this.k;
        if (tmVar == null) {
            return;
        }
        tmVar.h0(getBounds());
        this.k.setAlpha(this.l);
        this.k.g(canvas);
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
        return nm.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return nm.M(this.d);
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
        tqb d;
        String str;
        au5 au5Var;
        au5 b;
        gt5 gt5Var;
        au5 au5Var2;
        Drawable g;
        Drawable drawable;
        tm tmVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            tm tmVar2 = this.k;
            if (tmVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (tmVar2 == null) {
                    tm tmVar3 = new tm(this, b2);
                    this.k = tmVar3;
                    tmVar3.d = this.h;
                    tmVar3.C1 = true;
                    if (i2 == 12) {
                        tmVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.r1 = this.p;
                }
                if (i2 != 0) {
                    this.k.y1 = oq1.o(i2 == 12 ? 2 : i2, "_");
                }
                this.k.B1 = true;
                boolean z2 = (apa.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || apa.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize y = pg4.y(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = au5.b(document2);
                    str3 = str3.concat("_g");
                    d = bt3.d(this.e.thumbs, yle.g6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = bt3.d(this.e.thumbs, yle.g6, 0.2f, true);
                        if (d != null && dc7.W2(this.e, true)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = str3;
                        au5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            au5Var2 = null;
                            g = oz3.g(dc7.W(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.e0(new rn(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    tm tmVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    tmVar4.W(null, null, au5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        au5 c = i2 == 16 ? au5.c(y, this.e) : au5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            tm tmVar5 = this.k;
                                            au5 c2 = au5.c(y, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            tmVar5.W(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean W2 = dc7.W2(this.e, true);
                                            tm tmVar6 = this.k;
                                            if (W2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                tmVar6.X(au5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                au5 c3 = au5.c(y, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                tmVar6.X(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        au5 c4 = i2 == 17 ? au5.c(y, this.e) : au5Var2;
                                        tm tmVar7 = this.k;
                                        au5 c5 = au5.c(y, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        tmVar7.W(au5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                u(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.k0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.k0(6656);
                                }
                                tmVar = this.k;
                                tmVar.V0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    tmVar.x0 = false;
                                    tmVar.y0 = false;
                                    tmVar.L(0);
                                } else {
                                    tmVar.y0 = true;
                                    tmVar.x0 = true;
                                    tmVar.L(1);
                                    i = 0;
                                }
                                this.k.A0 = true;
                                this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? nm.M(6.0f) : i2 == 24 ? nm.M(14.0f) : i);
                                t();
                                j();
                            }
                        } else {
                            au5Var2 = null;
                        }
                        drawable = d;
                        if (str2 != null) {
                        }
                        u(this.k);
                        if (i2 != 13) {
                        }
                        this.k.k0(7);
                        if (i2 != 9) {
                        }
                        this.k.k0(6656);
                        tmVar = this.k;
                        tmVar.V0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        tmVar.x0 = false;
                        tmVar.y0 = false;
                        tmVar.L(0);
                        this.k.A0 = true;
                        this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? nm.M(6.0f) : i2 == 24 ? nm.M(14.0f) : i);
                        t();
                        j();
                    }
                    String str8 = (i2 != 0 ? oq1.o(i2, "_") : "") + this.f + "@" + str3;
                    if (apa.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (gt5Var = zt5.z().e) == null || !((LinkedHashMap) gt5Var.c).containsKey(str8)) {
                        tqb d2 = bt3.d(this.e.thumbs, yle.g6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && dc7.W2(this.e, true)) {
                            d2.d = 512;
                            d2.e = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = au5.b(this.e);
                }
                au5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                au5Var2 = null;
                g = oz3.g(dc7.W(this.e, null, null));
                if (g != null) {
                }
                drawable = d;
                if (str2 != null) {
                }
                u(this.k);
                if (i2 != 13) {
                }
                this.k.k0(7);
                if (i2 != 9) {
                }
                this.k.k0(6656);
                tmVar = this.k;
                tmVar.V0 = true;
                if (i2 != 12) {
                }
                i = 0;
                tmVar.x0 = false;
                tmVar.y0 = false;
                tmVar.L(0);
                this.k.A0 = true;
                this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? nm.M(6.0f) : i2 == 24 ? nm.M(14.0f) : i);
                t();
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
                kn knVar = (kn) this.c.get(i2);
                if (knVar != null) {
                    knVar.invalidate();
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
            oac n1 = dc7.n1(document);
            if (!(n1 instanceof sac)) {
                if (n1 instanceof wac) {
                    long j = n1.id;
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

    public final void n(kn knVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(knVar);
        }
        this.m = false;
        t();
    }

    public final void o(View view) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        this.m = false;
        t();
    }

    public final void p(long j) {
        tm tmVar = this.k;
        if (tmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            tmVar.s = j;
        }
    }

    public final void q(String str) {
        tm tmVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (tmVar = this.k) == null) {
            if (tmVar == null) {
                tmVar = new tm(this, (byte) 0);
                this.k = tmVar;
                tmVar.d = this.h;
                tmVar.C1 = true;
                if (i == 12) {
                    tmVar.y = true;
                }
            }
            this.j = true;
            tmVar.e0(oz3.g(str));
            this.k.E0 = true;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        tm tmVar = this.k;
        if (tmVar != null) {
            tmVar.setAlpha(f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k == null || this.e == null) {
            this.p = colorFilter;
        } else if (c()) {
            this.k.r1 = colorFilter;
        }
    }

    public final void t() {
        ArrayList arrayList;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            boolean z = (arrayList2 != null && arrayList2.size() > 0) || ((arrayList = this.c) != null && arrayList.size() > 0) || this.m;
            if (z != this.a) {
                this.a = z;
                tm tmVar = this.k;
                if (z) {
                    tmVar.H();
                } else {
                    tmVar.J();
                }
                if (this.a) {
                    return;
                }
                sd sdVar = w;
                nm.r(sdVar);
                nm.i3(sdVar, 5000L);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        return h50.k(sb, document == null ? "null" : dc7.W(document, null, null), "}");
    }

    public final void u(tm tmVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            tmVar.M(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            tmVar.M(1);
        } else if (i == 17) {
            tmVar.M(0);
        }
    }

    public final void w() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(yle.i2.descent()) + Math.abs(yle.i2.ascent())) * 1.15f) / nm.p);
            return;
        }
        TextPaint[] textPaintArr = yle.s2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(yle.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / nm.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(yle.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / nm.p);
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
            this.d = ex7.V1;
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

    public cn(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
