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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class rn extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final wd w = new wd(2);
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
    public in k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public rn(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new hn(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return yxa.o() == 0 ? 0 : 2;
    }

    public static nn g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        nn nnVar = (nn) hashMap.get(Integer.valueOf(i));
        if (nnVar != null) {
            return nnVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        nn nnVar2 = new nn(i);
        hashMap2.put(valueOf, nnVar2);
        return nnVar2;
    }

    public static rn l(int i, int i2, TLRPC.Document document) {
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
        rn rnVar = (rn) longSparseArray.get(document.id);
        if (rnVar != null) {
            return rnVar;
        }
        long j = document.id;
        rn rnVar2 = new rn(i2, i, document);
        longSparseArray.put(j, rnVar2);
        return rnVar2;
    }

    public static rn m(int i, long j, String str, int i2) {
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
        rn rnVar = (rn) longSparseArray.get(j);
        if (rnVar != null) {
            return rnVar;
        }
        rn rnVar2 = new rn();
        rnVar2.l = 1.0f;
        rnVar2.n = null;
        rnVar2.o = null;
        rnVar2.h = i;
        rnVar2.g = i2;
        rnVar2.w();
        rnVar2.f = j;
        rnVar2.i = str;
        g(i).b(j, new hn(rnVar2, b));
        longSparseArray.put(j, rnVar2);
        return rnVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        in inVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                rn rnVar = (rn) longSparseArray.valueAt(i2);
                if (rnVar != null && (inVar = rnVar.k) != null) {
                    if (z) {
                        inVar.y0 = true;
                        inVar.x0 = true;
                        inVar.L(1);
                        ho l = inVar.l();
                        if (l != null) {
                            boolean z3 = inVar.z0;
                            if (!l.r0) {
                                l.x0 = z3;
                            }
                            l.start();
                        } else {
                            vj9 x2 = inVar.x();
                            if (x2 != null) {
                                x2.start();
                            }
                        }
                    } else {
                        inVar.x0 = false;
                        inVar.y0 = false;
                        inVar.L(0);
                        inVar.w0();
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
                    rn rnVar = (rn) longSparseArray.get(keyAt);
                    if (rnVar == null || !rnVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        rnVar.i(true);
                    }
                }
            }
        }
    }

    public static void v() {
        t = ol6.e(16388);
        u = ol6.e(8200);
    }

    public final void a(zn znVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(znVar)) {
            this.c.add(znVar);
        }
        t();
    }

    public final void b(View view) {
        if (view instanceof aja) {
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
        if (!k() && !fi7.N4(this.e)) {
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
        in inVar = this.k;
        if (inVar == null) {
            return;
        }
        inVar.i0(getBounds());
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
        return cn.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return cn.M(this.d);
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
        q0c d;
        String str;
        xz5 xz5Var;
        xz5 b;
        cz5 cz5Var;
        xz5 xz5Var2;
        Drawable g;
        Drawable drawable;
        in inVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            in inVar2 = this.k;
            if (inVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (inVar2 == null) {
                    in inVar3 = new in(this, b2);
                    this.k = inVar3;
                    inVar3.d = this.h;
                    inVar3.C1 = true;
                    if (i2 == 12) {
                        inVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.r1 = this.p;
                }
                if (i2 != 0) {
                    this.k.y1 = ds1.o(i2 == 12 ? 2 : i2, "_");
                }
                this.k.B1 = true;
                boolean z2 = (yxa.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || yxa.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize y = ok4.y(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = xz5.b(document2);
                    str3 = str3.concat("_g");
                    d = hw3.d(this.e.thumbs, l8c.g6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = hw3.d(this.e.thumbs, l8c.g6, 0.2f, true);
                        if (d != null && fi7.U2(this.e, true)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = str3;
                        xz5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            xz5Var2 = null;
                            g = u24.g(fi7.W(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.f0(new ho(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    in inVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    inVar4.X(null, null, xz5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        xz5 c = i2 == 16 ? xz5.c(y, this.e) : xz5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            in inVar5 = this.k;
                                            xz5 c2 = xz5.c(y, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            inVar5.X(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean U2 = fi7.U2(this.e, true);
                                            in inVar6 = this.k;
                                            if (U2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                inVar6.Y(xz5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                xz5 c3 = xz5.c(y, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                inVar6.Y(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        xz5 c4 = i2 == 17 ? xz5.c(y, this.e) : xz5Var2;
                                        in inVar7 = this.k;
                                        xz5 c5 = xz5.c(y, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        inVar7.X(xz5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                u(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.l0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.l0(6656);
                                }
                                inVar = this.k;
                                inVar.V0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    inVar.x0 = false;
                                    inVar.y0 = false;
                                    inVar.L(0);
                                } else {
                                    inVar.y0 = true;
                                    inVar.x0 = true;
                                    inVar.L(1);
                                    i = 0;
                                }
                                this.k.A0 = true;
                                this.k.p0((i2 != 5 || i2 == 6 || i2 == 27) ? cn.M(6.0f) : i2 == 24 ? cn.M(14.0f) : i);
                                t();
                                j();
                            }
                        } else {
                            xz5Var2 = null;
                        }
                        drawable = d;
                        if (str2 != null) {
                        }
                        u(this.k);
                        if (i2 != 13) {
                        }
                        this.k.l0(7);
                        if (i2 != 9) {
                        }
                        this.k.l0(6656);
                        inVar = this.k;
                        inVar.V0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        inVar.x0 = false;
                        inVar.y0 = false;
                        inVar.L(0);
                        this.k.A0 = true;
                        this.k.p0((i2 != 5 || i2 == 6 || i2 == 27) ? cn.M(6.0f) : i2 == 24 ? cn.M(14.0f) : i);
                        t();
                        j();
                    }
                    String str8 = (i2 != 0 ? ds1.o(i2, "_") : "") + this.f + "@" + str3;
                    if (yxa.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (cz5Var = wz5.z().e) == null || !((LinkedHashMap) cz5Var.c).containsKey(str8)) {
                        q0c d2 = hw3.d(this.e.thumbs, l8c.g6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && fi7.U2(this.e, true)) {
                            d2.d = 512;
                            d2.e = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = xz5.b(this.e);
                }
                xz5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                xz5Var2 = null;
                g = u24.g(fi7.W(this.e, null, null));
                if (g != null) {
                }
                drawable = d;
                if (str2 != null) {
                }
                u(this.k);
                if (i2 != 13) {
                }
                this.k.l0(7);
                if (i2 != 9) {
                }
                this.k.l0(6656);
                inVar = this.k;
                inVar.V0 = true;
                if (i2 != 12) {
                }
                i = 0;
                inVar.x0 = false;
                inVar.y0 = false;
                inVar.L(0);
                this.k.A0 = true;
                this.k.p0((i2 != 5 || i2 == 6 || i2 == 27) ? cn.M(6.0f) : i2 == 24 ? cn.M(14.0f) : i);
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
                zn znVar = (zn) this.c.get(i2);
                if (znVar != null) {
                    znVar.invalidate();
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
            TLRPC.InputStickerSet m1 = fi7.m1(document);
            if (!(m1 instanceof TLRPC.TL_inputStickerSetEmojiDefaultStatuses)) {
                if (m1 instanceof TLRPC.TL_inputStickerSetID) {
                    long j = m1.id;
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

    public final void n(zn znVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(znVar);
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
        in inVar = this.k;
        if (inVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            inVar.s = j;
        }
    }

    public final void q(String str) {
        in inVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (inVar = this.k) == null) {
            if (inVar == null) {
                inVar = new in(this, (byte) 0);
                this.k = inVar;
                inVar.d = this.h;
                inVar.C1 = true;
                if (i == 12) {
                    inVar.y = true;
                }
            }
            this.j = true;
            inVar.f0(u24.g(str));
            this.k.E0 = true;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        in inVar = this.k;
        if (inVar != null) {
            inVar.setAlpha(f);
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
                in inVar = this.k;
                if (z) {
                    inVar.H();
                } else {
                    inVar.J();
                }
                if (this.a) {
                    return;
                }
                wd wdVar = w;
                cn.r(wdVar);
                cn.h3(wdVar, 5000L);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        return y50.k(sb, document == null ? "null" : fi7.W(document, null, null), "}");
    }

    public final void u(in inVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            inVar.M(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            inVar.M(1);
        } else if (i == 17) {
            inVar.M(0);
        }
    }

    public final void w() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(l8c.i2.descent()) + Math.abs(l8c.i2.ascent())) * 1.15f) / cn.p);
            return;
        }
        TextPaint[] textPaintArr = l8c.s2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(l8c.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / cn.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(l8c.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / cn.p);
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
            this.d = j38.V1;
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

    public rn(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
