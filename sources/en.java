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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class en extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final ud w = new ud(2);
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
    public vm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public en(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        w();
        this.f = j;
        g(i2).b(j, new um(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        return oia.o() == 0 ? 0 : 2;
    }

    public static an g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        an anVar = (an) hashMap.get(Integer.valueOf(i));
        if (anVar != null) {
            return anVar;
        }
        HashMap hashMap2 = s;
        Integer valueOf = Integer.valueOf(i);
        an anVar2 = new an(i);
        hashMap2.put(valueOf, anVar2);
        return anVar2;
    }

    public static en l(int i, int i2, TLRPC.Document document) {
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
        en enVar = (en) longSparseArray.get(document.id);
        if (enVar != null) {
            return enVar;
        }
        long j = document.id;
        en enVar2 = new en(i2, i, document);
        longSparseArray.put(j, enVar2);
        return enVar2;
    }

    public static en m(int i, long j, String str, int i2) {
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
        en enVar = (en) longSparseArray.get(j);
        if (enVar != null) {
            return enVar;
        }
        en enVar2 = new en();
        enVar2.l = 1.0f;
        enVar2.n = null;
        enVar2.o = null;
        enVar2.h = i;
        enVar2.g = i2;
        enVar2.w();
        enVar2.f = j;
        enVar2.i = str;
        g(i).b(j, new um(enVar2, b));
        longSparseArray.put(j, enVar2);
        return enVar2;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        vm vmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r == null || (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) == null) {
                return;
            }
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                en enVar = (en) longSparseArray.valueAt(i2);
                if (enVar != null && (vmVar = enVar.k) != null) {
                    if (z) {
                        vmVar.y0 = true;
                        vmVar.x0 = true;
                        vmVar.L(1);
                        tn l = vmVar.l();
                        if (l != null) {
                            boolean z3 = vmVar.z0;
                            if (!l.r0) {
                                l.x0 = z3;
                            }
                            l.start();
                        } else {
                            a79 x2 = vmVar.x();
                            if (x2 != null) {
                                x2.start();
                            }
                        }
                    } else {
                        vmVar.x0 = false;
                        vmVar.y0 = false;
                        vmVar.L(0);
                        vmVar.v0();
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
                    en enVar = (en) longSparseArray.get(keyAt);
                    if (enVar == null || !enVar.a) {
                        longSparseArray.remove(keyAt);
                    } else {
                        enVar.i(true);
                    }
                }
            }
        }
    }

    public static void v() {
        t = a3i.e(16388);
        u = a3i.e(8200);
    }

    public final void a(mn mnVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(mnVar)) {
            this.c.add(mnVar);
        }
        t();
    }

    public final void b(View view) {
        if (view instanceof s4a) {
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
        if (!k() && !z77.P4(this.e)) {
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
        vm vmVar = this.k;
        if (vmVar == null) {
            return;
        }
        vmVar.h0(getBounds());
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
        return pm.M(this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return pm.M(this.d);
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
        ijb d;
        String str;
        tq5 tq5Var;
        tq5 c;
        zp5 zp5Var;
        tq5 tq5Var2;
        Drawable g;
        Drawable drawable;
        vm vmVar;
        int i;
        String str2 = this.i;
        int i2 = this.g;
        TLRPC.Document document = this.e;
        if (document != null) {
            vm vmVar2 = this.k;
            if (vmVar2 == null || this.j || z) {
                if ((i2 == 20 || i2 == 21) && (document instanceof TLRPC.TL_documentEmpty)) {
                    return;
                }
                byte b = 0;
                this.j = false;
                if (vmVar2 == null) {
                    vm vmVar3 = new vm(this, b);
                    this.k = vmVar3;
                    vmVar3.d = this.h;
                    vmVar3.C1 = true;
                    if (i2 == 12) {
                        vmVar3.y = true;
                    }
                }
                if (this.p != null && c()) {
                    this.k.r1 = this.p;
                }
                if (i2 != 0) {
                    this.k.y1 = vp1.o(i2 == 12 ? 2 : i2, "_");
                }
                this.k.B1 = true;
                boolean z2 = (oia.o() == 0 && i2 == 5) || ((i2 == 2 || i2 == 25) && !t) || (i2 == 3 && !u);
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
                if (i2 != 17 && i2 != 15 && i2 != 14 && i2 != 8 && ((i2 != 1 || oia.o() < 2) && i2 != 12)) {
                    str3 = str3.concat("_pcache");
                }
                if (i2 != 17 && i2 != 0 && i2 != 26 && i2 != 1 && i2 != 14 && i2 != 15 && i2 != 19 && i2 != 20 && i2 != 21) {
                    str3 = str3.concat("_compress");
                }
                if (i2 == 8) {
                    str3 = str3.concat("firstframe");
                }
                TLRPC.PhotoSize y = le4.y(this.e.thumbs, 90, false, null, false);
                boolean equals = "video/webm".equals(this.e.mime_type);
                TLRPC.Document document2 = this.e;
                if (equals) {
                    c = tq5.c(document2);
                    str3 = str3.concat("_g");
                    d = lr3.d(this.e.thumbs, ave.g6, 0.2f, true);
                } else {
                    if (!"application/x-tgsticker".equals(document2.mime_type)) {
                        d = lr3.d(this.e.thumbs, ave.g6, 0.2f, true);
                        if (d != null && z77.W2(this.e, true)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str = str3;
                        tq5Var = null;
                        if (i2 != 20 || i2 == 21) {
                            tq5Var2 = null;
                            g = wx3.g(z77.W(this.e, null, null));
                            if (g != null) {
                                drawable = g;
                                if (str2 != null) {
                                    this.k.e0(new tn(new File(str2), true, 0L, 0, null, null, null, 0L, this.h, true, 512, 512, null, 0, true));
                                } else if (i2 == 8) {
                                    vm vmVar4 = this.k;
                                    TLRPC.Document document3 = this.e;
                                    vmVar4.W(null, null, tq5Var, str, null, null, drawable, document3.size, null, document3, 1);
                                } else {
                                    String str4 = str;
                                    if (z2 || !(t || i2 == 14)) {
                                        tq5 d2 = i2 == 16 ? tq5.d(y, this.e) : tq5Var2;
                                        if ("video/webm".equals(this.e.mime_type)) {
                                            vm vmVar5 = this.k;
                                            tq5 d3 = tq5.d(y, this.e);
                                            String str5 = this.d + "_" + this.d;
                                            TLRPC.Document document4 = this.e;
                                            vmVar5.W(null, null, d3, str5, d2, null, drawable, document4.size, null, document4, 1);
                                        } else {
                                            boolean W2 = z77.W2(this.e, true);
                                            vm vmVar6 = this.k;
                                            if (W2) {
                                                String concat = str4.concat("_firstframe");
                                                TLRPC.Document document5 = this.e;
                                                vmVar6.X(tq5Var, concat, d2, null, drawable, document5.size, null, document5, 1);
                                            } else {
                                                tq5 d4 = tq5.d(y, this.e);
                                                String str6 = this.d + "_" + this.d;
                                                TLRPC.Document document6 = this.e;
                                                vmVar6.X(d4, str6, d2, null, drawable, document6.size, null, document6, 1);
                                            }
                                        }
                                    } else {
                                        tq5 d5 = i2 == 17 ? tq5.d(y, this.e) : tq5Var2;
                                        vm vmVar7 = this.k;
                                        tq5 d6 = tq5.d(y, this.e);
                                        String str7 = this.d + "_" + this.d;
                                        TLRPC.Document document7 = this.e;
                                        vmVar7.W(tq5Var, str4, d6, str7, d5, null, drawable, document7.size, null, document7, 1);
                                    }
                                }
                                u(this.k);
                                if (i2 != 13 || i2 == 16 || i2 == 3 || i2 == 5 || i2 == 4 || i2 == 24) {
                                    this.k.k0(7);
                                }
                                if (i2 != 9 || i2 == 21 || i2 == 27) {
                                    this.k.k0(6656);
                                }
                                vmVar = this.k;
                                vmVar.V0 = true;
                                if (i2 != 12 || i2 == 26 || i2 == 18 || i2 == 8 || i2 == 6 || i2 == 5 || (i2 == 25 && v)) {
                                    i = 0;
                                    vmVar.x0 = false;
                                    vmVar.y0 = false;
                                    vmVar.L(0);
                                } else {
                                    vmVar.y0 = true;
                                    vmVar.x0 = true;
                                    vmVar.L(1);
                                    i = 0;
                                }
                                this.k.A0 = true;
                                this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? pm.M(6.0f) : i2 == 24 ? pm.M(14.0f) : i);
                                t();
                                j();
                            }
                        } else {
                            tq5Var2 = null;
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
                        vmVar = this.k;
                        vmVar.V0 = true;
                        if (i2 != 12) {
                        }
                        i = 0;
                        vmVar.x0 = false;
                        vmVar.y0 = false;
                        vmVar.L(0);
                        this.k.A0 = true;
                        this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? pm.M(6.0f) : i2 == 24 ? pm.M(14.0f) : i);
                        t();
                        j();
                    }
                    String str8 = (i2 != 0 ? vp1.o(i2, "_") : "") + this.f + "@" + str3;
                    if (oia.o() != 0 || i2 == 2 || i2 == 25 || i2 == 22 || (zp5Var = sq5.z().e) == null || !((LinkedHashMap) zp5Var.c).containsKey(str8)) {
                        ijb d7 = lr3.d(this.e.thumbs, ave.g6, i2 == 22 ? 0.8f : 0.2f, false);
                        if (d7 != null && z77.W2(this.e, true)) {
                            d7.d = 512;
                            d7.e = 512;
                        }
                        d = d7;
                    } else {
                        d = null;
                    }
                    c = tq5.c(this.e);
                }
                tq5Var = c;
                str = str3;
                if (i2 != 20) {
                }
                tq5Var2 = null;
                g = wx3.g(z77.W(this.e, null, null));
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
                vmVar = this.k;
                vmVar.V0 = true;
                if (i2 != 12) {
                }
                i = 0;
                vmVar.x0 = false;
                vmVar.y0 = false;
                vmVar.L(0);
                this.k.A0 = true;
                this.k.o0((i2 != 5 || i2 == 6 || i2 == 27) ? pm.M(6.0f) : i2 == 24 ? pm.M(14.0f) : i);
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
                mn mnVar = (mn) this.c.get(i2);
                if (mnVar != null) {
                    mnVar.invalidate();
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
            q6c o1 = z77.o1(document);
            if (!(o1 instanceof w6c)) {
                if (o1 instanceof a7c) {
                    long j = o1.id;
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

    public final void n(mn mnVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(mnVar);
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
        vm vmVar = this.k;
        if (vmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            vmVar.s = j;
        }
    }

    public final void q(String str) {
        vm vmVar;
        int i = this.g;
        if ((i == 20 || i == 21) && !TextUtils.isEmpty(str) && (vmVar = this.k) == null) {
            if (vmVar == null) {
                vmVar = new vm(this, (byte) 0);
                this.k = vmVar;
                vmVar.d = this.h;
                vmVar.C1 = true;
                if (i == 12) {
                    vmVar.y = true;
                }
            }
            this.j = true;
            vmVar.e0(wx3.g(str));
            this.k.E0 = true;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        vm vmVar = this.k;
        if (vmVar != null) {
            vmVar.setAlpha(f);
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
                vm vmVar = this.k;
                if (z) {
                    vmVar.H();
                } else {
                    vmVar.J();
                }
                if (this.a) {
                    return;
                }
                ud udVar = w;
                pm.r(udVar);
                pm.i3(udVar, 5000L);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        return c50.k(sb, document == null ? "null" : z77.W(document, null, null), "}");
    }

    public final void u(vm vmVar) {
        int i = this.g;
        if (i == 7 || i == 9 || i == 10) {
            vmVar.M(2);
            return;
        }
        if (i == 11 || i == 18 || i == 14 || i == 6 || i == 5 || i == 22) {
            vmVar.M(1);
        } else if (i == 17) {
            vmVar.M(0);
        }
    }

    public final void w() {
        int i = this.g;
        if (i == 0 || i == 26) {
            this.d = (int) (((Math.abs(ave.i2.descent()) + Math.abs(ave.i2.ascent())) * 1.15f) / pm.p);
            return;
        }
        TextPaint[] textPaintArr = ave.s2;
        if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
            this.d = (int) (((Math.abs(ave.s2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / pm.p);
            return;
        }
        if (textPaintArr != null && i == 8) {
            this.d = (int) (((Math.abs(ave.s2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / pm.p);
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
            this.d = ws7.V1;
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

    public en(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        w();
        v();
        i(false);
    }
}
