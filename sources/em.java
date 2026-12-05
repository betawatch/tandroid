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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class em extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final sc w = new sc(2);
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
    public vl k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public em(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new ul(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return tla.o() == 0 ? 0 : 2;
    }

    public static am g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        am amVar = (am) hashMap.get(Integer.valueOf(i));
        if (amVar != null) {
            return amVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        am amVar2 = new am(i);
        hashMap2.put(valueOf, amVar2);
        return amVar2;
    }

    public static em l(int i, int i2, TLRPC.Document document) {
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
        em emVar = (em) longSparseArray.get(document.id);
        if (emVar != null) {
            return emVar;
        }
        long j = document.id;
        em emVar2 = new em(i2, i, document);
        longSparseArray.put(j, emVar2);
        return emVar2;
    }

    public static em m(int i, long j, String str, int i2) {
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
        em emVar = (em) longSparseArray.get(j);
        if (emVar != null) {
            return emVar;
        }
        em emVar2 = new em();
        emVar2.l = 1.0f;
        emVar2.n = null;
        emVar2.o = null;
        emVar2.h = i;
        emVar2.g = i2;
        emVar2.x();
        emVar2.f = j;
        emVar2.i = str;
        g(i).b(j, new ul(emVar2, b));
        longSparseArray.put(j, emVar2);
        return emVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        vl vlVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                em emVar = (em) longSparseArray.valueAt(i2);
                if (emVar != null && (vlVar = emVar.k) != null) {
                    if (z) {
                        vlVar.v0 = true;
                        vlVar.u0 = true;
                        vlVar.M(1);
                        tm m = vlVar.m();
                        if (m != null) {
                            boolean z3 = vlVar.w0;
                            if (!m.o0) {
                                m.w0 = z3;
                            }
                            m.start();
                        } else {
                            u89 y = vlVar.y();
                            if (y != null) {
                                y.start();
                            }
                        }
                    } else {
                        vlVar.u0 = false;
                        vlVar.v0 = false;
                        vlVar.M(0);
                        vlVar.x0();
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
                    em emVar = (em) longSparseArray.get(keyAt);
                    if (emVar == null || !emVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        emVar.i(true);
                    }
                }
            }
        }
    }

    public static void w() {
        t = rc6.e(16388);
        u = rc6.e(8200);
    }

    public final void a(mm mmVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(mmVar)) {
            this.c.add(mmVar);
        }
        u();
    }

    public final void b(View view) {
        if (view instanceof i7a) {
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
        if (!k() && !e97.C4(this.e)) {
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
        vl vlVar = this.k;
        if (vlVar == null) {
            return;
        }
        vlVar.j0(getBounds());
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
        return pl.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return pl.M(this.d);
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
        pnb d;
        String str;
        lr5 lr5Var;
        lr5 b;
        qq5 qq5Var;
        lr5 lr5Var2;
        Drawable g;
        Drawable drawable;
        vl vlVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            vl vlVar2 = this.k;
            if (vlVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b2 = 0;
                this.j = false;
                if (vlVar2 == null) {
                    vl vlVar3 = new vl(this, b2);
                    this.k = vlVar3;
                    vlVar3.d = this.h;
                    vlVar3.A1 = true;
                    if (i2 == 12) {
                        vlVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.p1 = this.p;
                }
                if (i2 != 0) {
                    this.k.w1 = cq1.o(i2 == 12 ? 2 : i2, "_");
                }
                this.k.z1 = true;
                boolean z2 = (tla.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || tla.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize x2 = ze4.x(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    b = lr5.b(document2);
                    str3 = str3.concat("_g");
                    d = nr3.d(this.e.thumbs, lvb.m6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = nr3.d(this.e.thumbs, lvb.m6, 0.2f, true);
                        if (d != null && e97.L2(this.e, true)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str = str3;
                        lr5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            lr5Var2 = null;
                            g = ux3.g(e97.V(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.g0(new tm(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    vl vlVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    vlVar4.Y(null, null, lr5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        lr5 c = i2 == 16 ? lr5.c(x2, this.e) : lr5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            vl vlVar5 = this.k;
                                            lr5 c2 = lr5.c(x2, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            vlVar5.Y(null, null, c2, str5, c, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean L2 = e97.L2(this.e, true);
                                            vl vlVar6 = this.k;
                                            if (L2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                vlVar6.Z(lr5Var, concat, c, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                lr5 c3 = lr5.c(x2, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                vlVar6.Z(c3, str6, c, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        lr5 c4 = i2 == 17 ? lr5.c(x2, this.e) : lr5Var2;
                                        vl vlVar7 = this.k;
                                        lr5 c5 = lr5.c(x2, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        vlVar7.Y(lr5Var, str4, c5, str7, c4, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                v(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.m0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.m0(6656);
                                }
                                vlVar = this.k;
                                vlVar.S0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    vlVar.u0 = false;
                                    vlVar.v0 = false;
                                    vlVar.M(0);
                                } else {
                                    vlVar.v0 = true;
                                    vlVar.u0 = true;
                                    vlVar.M(1);
                                    i = 0;
                                }
                                this.k.x0 = true;
                                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? pl.M(6.0f) : i2 == 24 ? pl.M(14.0f) : i);
                                u();
                                j();
                            }
                        } else {
                            lr5Var2 = null;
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
                        vlVar = this.k;
                        vlVar.S0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        vlVar.u0 = false;
                        vlVar.v0 = false;
                        vlVar.M(0);
                        this.k.x0 = true;
                        this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? pl.M(6.0f) : i2 == 24 ? pl.M(14.0f) : i);
                        u();
                        j();
                    }
                    String str8 = (i2 != 0 ? cq1.o(i2, "_") : "") + this.f + "@" + str3;
                    if (tla.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (qq5Var = kr5.z().e) == null || !((LinkedHashMap) qq5Var.c).containsKey(str8)) {
                        pnb d2 = nr3.d(this.e.thumbs, lvb.m6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d2 != null && e97.L2(this.e, true)) {
                            d2.e = 512;
                            d2.f = 512;
                        }
                        d = d2;
                    } else {
                        d = null;
                    }
                    b = lr5.b(this.e);
                }
                lr5Var = b;
                str = str3;
                if (i2 != 20) {
                }
                lr5Var2 = null;
                g = ux3.g(e97.V(this.e, null, null));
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
                vlVar = this.k;
                vlVar.S0 = true;
                if (i2 != 12) {
                }
                i = 0;
                vlVar.u0 = false;
                vlVar.v0 = false;
                vlVar.M(0);
                this.k.x0 = true;
                this.k.q0((i2 != 5 || i2 == 6 || i2 == 27) ? pl.M(6.0f) : i2 == 24 ? pl.M(14.0f) : i);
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
                mm mmVar = (mm) this.c.get(i2);
                if (mmVar != null) {
                    mmVar.invalidate();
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
            TLRPC.InputStickerSet j1 = e97.j1(document);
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

    public final void n(mm mmVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(mmVar);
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
        vl vlVar = this.k;
        if (vlVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            vlVar.s = j;
        }
    }

    public final void q(String str) {
        vl vlVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (vlVar = this.k) == null) {
            if (vlVar == null) {
                vlVar = new vl(this, (byte) 0);
                this.k = vlVar;
                vlVar.d = this.h;
                vlVar.A1 = true;
                if (i == 12) {
                    vlVar.y = true;
                }
            }
            this.j = true;
            vlVar.g0(ux3.g(str));
            this.k.B0 = true;
        }
    }

    public final void s(long j) {
        vl vlVar = this.k;
        if (vlVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (vlVar.y() != null) {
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
        vl vlVar = this.k;
        if (vlVar != null) {
            vlVar.setAlpha(f);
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
        return a10.k(sb, document == null ? "null" : e97.V(document, null, null), "}");
    }

    public final void u() {
        ArrayList arrayList;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            boolean z = (arrayList2 != null && arrayList2.size() > 0) || ((arrayList = this.c) != null && arrayList.size() > 0) || this.m;
            if (z != this.a) {
                this.a = z;
                vl vlVar = this.k;
                if (z) {
                    vlVar.I();
                } else {
                    vlVar.K();
                }
                if (this.a) {
                    return;
                }
                sc scVar = w;
                pl.r(scVar);
                pl.f3(scVar, 5000L);
            }
        }
    }

    public final void v(vl vlVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            vlVar.N(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            vlVar.N(1);
        } else if (i == 17) {
            vlVar.N(0);
        }
    }

    public final void x() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(lvb.o2.descent()) + Math.abs(lvb.o2.ascent())) * 1.15f) / pl.p);
            return;
        }
        TextPaint[] textPaintArr = lvb.y2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(lvb.y2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / pl.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(lvb.y2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / pl.p);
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
            this.d = rt7.V1;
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

    public em(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}
