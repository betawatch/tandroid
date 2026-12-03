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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class dm extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final rc w = new rc(2);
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
    public ul k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public dm(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new tl(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return mka.o() == 0 ? 0 : 2;
    }

    public static zl g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        zl zlVar = (zl) hashMap.get(Integer.valueOf(i));
        if (zlVar != null) {
            return zlVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        zl zlVar2 = new zl(i);
        hashMap2.put(valueOf, zlVar2);
        return zlVar2;
    }

    public static dm l(int i, int i2, TLRPC.Document document) {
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
        dm dmVar = (dm) longSparseArray.get(document.id);
        if (dmVar != null) {
            return dmVar;
        }
        long j = document.id;
        dm dmVar2 = new dm(i2, i, document);
        longSparseArray.put(j, dmVar2);
        return dmVar2;
    }

    public static dm m(int i, long j, String str, int i2) {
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
        dm dmVar = (dm) longSparseArray.get(j);
        if (dmVar != null) {
            return dmVar;
        }
        dm dmVar2 = new dm();
        dmVar2.l = 1.0f;
        dmVar2.n = null;
        dmVar2.o = null;
        dmVar2.h = i;
        dmVar2.g = i2;
        dmVar2.x();
        dmVar2.f = j;
        dmVar2.i = str;
        g(i).b(j, new tl(dmVar2, b));
        longSparseArray.put(j, dmVar2);
        return dmVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        ul ulVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                dm dmVar = (dm) longSparseArray.valueAt(i2);
                if (dmVar != null && (ulVar = dmVar.k) != null) {
                    if (z) {
                        ulVar.v0 = true;
                        ulVar.u0 = true;
                        ulVar.M(1);
                        sm m = ulVar.m();
                        if (m != null) {
                            boolean z3 = ulVar.w0;
                            if (!m.o0) {
                                m.w0 = z3;
                            }
                            m.start();
                        } else {
                            l79 y = ulVar.y();
                            if (y != null) {
                                y.start();
                            }
                        }
                    } else {
                        ulVar.u0 = false;
                        ulVar.v0 = false;
                        ulVar.M(0);
                        ulVar.x0();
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
                    dm dmVar = (dm) longSparseArray.get(keyAt);
                    if (dmVar == null || !dmVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        dmVar.i(true);
                    }
                }
            }
        }
    }

    public static void w() {
        t = gc6.e(16388);
        u = gc6.e(8200);
    }

    public final void a(lm lmVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(lmVar)) {
            this.c.add(lmVar);
        }
        u();
    }

    public final void b(View view) {
        if (view instanceof a6a) {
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
        if (!k() && !t87.B4(this.e)) {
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
        ul ulVar = this.k;
        if (ulVar == null) {
            return;
        }
        ulVar.j0(getBounds());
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
        return ol.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return ol.M(this.d);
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
        cmb d;
        String str;
        dr5 dr5Var;
        dr5 b;
        iq5 iq5Var;
        dr5 dr5Var2;
        Drawable g;
        Drawable drawable;
        ul ulVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            ul ulVar2 = this.k;
            if (ulVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (ulVar2 == null) {
                    ul ulVar3 = new ul(this, b2);
                    this.k = ulVar3;
                    ulVar3.d = this.h;
                    ulVar3.A1 = true;
                    if (i2 == 12) {
                        ulVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.p1 = this.p;
                }
                if (i2 != 0) {
                    this.k.w1 = cq1.n(i2 == 12 ? 2 : i2, "_");
                }
                this.k.z1 = true;
                boolean z2 = (mka.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || mka.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize x2 = qe4.x(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = dr5.b(document2);
                    str3 = str3.concat("_g");
                    d = mr3.d(this.e.thumbs, xtb.m6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = mr3.d(this.e.thumbs, xtb.m6, 0.2f, true);
                        if (d != null && t87.K2(this.e, true)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = str3;
                        dr5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            dr5Var2 = null;
                            g = sx3.g(t87.V(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.g0(new sm(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    ul ulVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    ulVar4.Y(null, null, dr5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        dr5 c = i2 == 16 ? dr5.c(x2, this.e) : dr5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            ul ulVar5 = this.k;
                                            dr5 c2 = dr5.c(x2, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            ulVar5.Y(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean K2 = t87.K2(this.e, true);
                                            ul ulVar6 = this.k;
                                            if (K2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                ulVar6.Z(dr5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                dr5 c3 = dr5.c(x2, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                ulVar6.Z(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        dr5 c4 = i2 == 17 ? dr5.c(x2, this.e) : dr5Var2;
                                        ul ulVar7 = this.k;
                                        dr5 c5 = dr5.c(x2, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        ulVar7.Y(dr5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                v(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.m0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.m0(6656);
                                }
                                ulVar = this.k;
                                ulVar.S0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    ulVar.u0 = false;
                                    ulVar.v0 = false;
                                    ulVar.M(0);
                                } else {
                                    ulVar.v0 = true;
                                    ulVar.u0 = true;
                                    ulVar.M(1);
                                    i = 0;
                                }
                                this.k.x0 = true;
                                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ol.M(6.0f) : i2 == 24 ? ol.M(14.0f) : i);
                                u();
                                j();
                            }
                        } else {
                            dr5Var2 = null;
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
                        ulVar = this.k;
                        ulVar.S0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        ulVar.u0 = false;
                        ulVar.v0 = false;
                        ulVar.M(0);
                        this.k.x0 = true;
                        this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ol.M(6.0f) : i2 == 24 ? ol.M(14.0f) : i);
                        u();
                        j();
                    }
                    String str8 = (i2 != 0 ? cq1.n(i2, "_") : "") + this.f + "@" + str3;
                    if (mka.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (iq5Var = cr5.z().e) == null || !((LinkedHashMap) iq5Var.c).containsKey(str8)) {
                        cmb d2 = mr3.d(this.e.thumbs, xtb.m6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && t87.K2(this.e, true)) {
                            d2.e = 512;
                            d2.f = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = dr5.b(this.e);
                }
                dr5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                dr5Var2 = null;
                g = sx3.g(t87.V(this.e, null, null));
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
                ulVar = this.k;
                ulVar.S0 = true;
                if (i2 != 12) {
                }
                i = 0;
                ulVar.u0 = false;
                ulVar.v0 = false;
                ulVar.M(0);
                this.k.x0 = true;
                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? ol.M(6.0f) : i2 == 24 ? ol.M(14.0f) : i);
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
                lm lmVar = (lm) this.c.get(i2);
                if (lmVar != null) {
                    lmVar.invalidate();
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
            TLRPC.InputStickerSet i1 = t87.i1(document);
            if (!(i1 instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses)) {
                if (i1 instanceof TLRPC.TL_inputStickerSetID) {
                    long j = i1.id;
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

    public final void n(lm lmVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(lmVar);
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
        ul ulVar = this.k;
        if (ulVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            ulVar.s = j;
        }
    }

    public final void q(String str) {
        ul ulVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (ulVar = this.k) == null) {
            if (ulVar == null) {
                ulVar = new ul(this, (byte) 0);
                this.k = ulVar;
                ulVar.d = this.h;
                ulVar.A1 = true;
                if (i == 12) {
                    ulVar.y = true;
                }
            }
            this.j = true;
            ulVar.g0(sx3.g(str));
            this.k.B0 = true;
        }
    }

    public final void s(long j) {
        ul ulVar = this.k;
        if (ulVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (ulVar.y() != null) {
                this.k.y().Q(j);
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
        ul ulVar = this.k;
        if (ulVar != null) {
            ulVar.setAlpha(f);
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
        return z00.k(sb, document == null ? "null" : t87.V(document, null, null), "}");
    }

    public final void u() {
        ArrayList arrayList;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            boolean z = (arrayList2 != null && arrayList2.size() > 0) || ((arrayList = this.c) != null && arrayList.size() > 0) || this.m;
            if (z != this.a) {
                this.a = z;
                ul ulVar = this.k;
                if (z) {
                    ulVar.I();
                } else {
                    ulVar.K();
                }
                if (this.a) {
                    return;
                }
                rc rcVar = w;
                ol.r(rcVar);
                ol.e3(rcVar, 5000L);
            }
        }
    }

    public final void v(ul ulVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            ulVar.N(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            ulVar.N(1);
        } else if (i == 17) {
            ulVar.N(0);
        }
    }

    public final void x() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(xtb.o2.descent()) + Math.abs(xtb.o2.ascent())) * 1.15f) / ol.p);
            return;
        }
        TextPaint[] textPaintArr = xtb.y2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(xtb.y2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / ol.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(xtb.y2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / ol.p);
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
            this.d = es7.V1;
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

    public dm(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}
