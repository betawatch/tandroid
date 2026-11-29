// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class f05 {
    public final /* synthetic */ o05 a;

    public f05(o05 o05Var) {
        this.a = o05Var;
    }

    public final void a() {
        int i;
        o05 o05Var = this.a;
        ArrayList arrayList = o05Var.c;
        ArrayList arrayList2 = o05Var.E;
        long j = o05Var.t;
        long j2 = o05.G;
        if (j != j2) {
            o05Var.t = j2;
            o05Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = brb.Em + asb.b;
        if (o05Var.s != j3) {
            o05Var.s = j3;
            i |= 16;
        }
        Iterator it = o05Var.n.iterator();
        while (it.hasNext()) {
            if (((u99) it.next()).d0()) {
                o05Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (nwd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                m05 m05Var = (m05) arrayList2.get(i2);
                m05Var.a.a(m05Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            n05 n05Var = (n05) arrayList.get(i3);
            if (nwd.a(i, 32)) {
                d05 d05Var = n05Var.b;
                e15 e15Var = o05.F;
                if (!Objects.equals(d05Var.b, e15Var)) {
                    d05Var.b = e15Var;
                    d05Var.g(e15Var);
                }
            }
            if (nwd.a(i, 16)) {
                n05Var.b.updateColors();
            }
            n05Var.b.invalidateSelf();
            n05Var.a.invalidate();
            n05Var.h = true;
        }
        o05Var.u |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        o05 o05Var = this.a;
        ArrayList arrayList2 = o05Var.o;
        Trace.beginSection("G.CheckPositions");
        o05Var.y = false;
        RectF rectF = o05Var.e;
        Rect rect = o05Var.x;
        Rect rect2 = o05Var.w;
        y05 y05Var = o05Var.B;
        ArrayList arrayList3 = o05Var.c;
        RectF rectF2 = o05Var.v;
        int width = o05Var.m.getWidth();
        int height = o05Var.m.getHeight();
        if (o05Var.z == width && o05Var.A == height) {
            z = false;
        } else {
            o05Var.z = width;
            o05Var.A = height;
            z = true;
        }
        if (o05Var.f) {
            o05Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            n05 n05Var = (n05) arrayList3.get(i2);
            View view = n05Var.a;
            RectF rectF3 = n05Var.g;
            boolean z7 = z;
            RectF rectF4 = n05Var.f;
            int i3 = size;
            RectF rectF5 = n05Var.d;
            int i4 = i2;
            RectF rectF6 = n05Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = n05Var.e;
            RectF rectF8 = rectF;
            d05 d05Var = n05Var.b;
            ArrayList arrayList5 = arrayList3;
            if (amc.c(view, o05Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    n05Var.h = true;
                    d05Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                d05Var.b(rect2);
                rectF2.set(rect2);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    n05Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    n05Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-d05Var.c(), -d05Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    n05Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect3 = d05Var.a;
                rect.set(rect3);
                if (rect3.isEmpty()) {
                    z3 = z2;
                } else {
                    float f = rect.left;
                    float f2 = rectF6.left;
                    float f3 = rect.top;
                    float f4 = rectF6.top;
                    z3 = z2;
                    rectF2.union(f + f2, f3 + f4, rect.right + f2, rect.bottom + f4);
                }
                rectF2.inset(-d05Var.c(), -d05Var.d());
                if (rectF3.equals(rectF2)) {
                    z4 = false;
                } else {
                    rectF3.set(rectF2);
                    z4 = true;
                }
                View view2 = n05Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow() && rectF7.intersects(0.0f, 0.0f, width, height) && d05Var.c > 0) {
                    View view3 = view2;
                    while (view3 != null && view3 != o05Var.m) {
                        if (view3.getVisibility() != 0 || view3.getAlpha() <= 0.0f) {
                            break;
                        }
                        Object parent = view3.getParent();
                        view3 = parent instanceof View ? (View) parent : null;
                    }
                    if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                        z5 = true;
                        z6 = n05Var.i == z5 || (z5 && !(!z5 && d05Var.e()));
                        if (z6) {
                            n05Var.i = z5;
                            n05Var.h = true;
                            z4 = true;
                            z3 = true;
                        }
                        if ((!z5 || z6) && z4) {
                            z = true;
                            i2 = i4 + 1;
                            size = i3;
                            arrayList2 = arrayList4;
                            rectF = rectF8;
                            arrayList3 = arrayList5;
                        } else if (z5 && z3) {
                            o05Var.y = true;
                        }
                    }
                }
                z5 = false;
                if (n05Var.i == z5) {
                }
                if (z6) {
                }
                if (z5) {
                }
                z = true;
                i2 = i4 + 1;
                size = i3;
                arrayList2 = arrayList4;
                rectF = rectF8;
                arrayList3 = arrayList5;
            }
            z = z7;
            i2 = i4 + 1;
            size = i3;
            arrayList2 = arrayList4;
            rectF = rectF8;
            arrayList3 = arrayList5;
        }
        ArrayList arrayList6 = arrayList2;
        RectF rectF9 = rectF;
        ArrayList arrayList7 = arrayList3;
        boolean z8 = z;
        if (z8) {
            y05Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                n05 n05Var2 = (n05) arrayList.get(i5);
                if (n05Var2.i && n05Var2.b.j()) {
                    RectF rectF10 = n05Var2.g;
                    y05Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                y05Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            z05 z05Var = o05Var.d;
            y05 y05Var2 = o05Var.C;
            z05Var.getClass();
            if (y05Var == y05Var2) {
                no5.i("positions and output must be different arrays");
                return;
            }
            y05Var2.b = 0;
            int i6 = y05Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = y05Var.c(i7);
                float f5 = c.left;
                float f6 = c.top;
                float f7 = c.right;
                float f8 = f6;
                float f9 = f5;
                float f10 = c.bottom;
                int i8 = 0;
                while (i8 < y05Var2.b) {
                    RectF c2 = y05Var2.c(i8);
                    float f11 = c2.left;
                    float f12 = c2.right;
                    if (f7 >= f11 ? f12 >= f9 || f9 - f12 <= Float.POSITIVE_INFINITY : f11 - f7 <= Float.POSITIVE_INFINITY) {
                        float f13 = c2.top;
                        float f14 = c2.bottom;
                        i = i6;
                        float f15 = z05Var.a;
                        if (f10 >= f13 ? f14 >= f8 || f8 - f14 <= f15 : f13 - f10 <= f15) {
                            if (f11 < f9) {
                                f9 = f11;
                            }
                            if (f13 < f8) {
                                f8 = f13;
                            }
                            if (f12 > f7) {
                                f7 = f12;
                            }
                            if (f14 > f10) {
                                f10 = f14;
                            }
                            y05Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                y05Var2.a(f9, f8, f7, f10);
            }
            int i9 = y05Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = y05Var2.c(i10);
                float f16 = c3.left;
                float f17 = c3.top;
                float f18 = c3.right;
                float f19 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = y05Var2.c(i11);
                    float f20 = c4.top;
                    float f21 = c4.left;
                    int compare = Float.compare(f20, f17);
                    if (compare == 0) {
                        compare = Float.compare(f21, f16);
                    }
                    if (compare > 0) {
                        y05Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                y05Var2.c(i11 + 1).set(f16, f17, f18, f19);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = o05Var.u;
        o05Var.u = 0;
        if (z8) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                as3 as3Var = (as3) arrayList8.get(i13);
                if (as3Var.e) {
                    as3Var.e = false;
                    o05Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        long j = o05Var.r;
        long j2 = o05Var.i;
        if (j != j2) {
            o05Var.r = j2;
            i12 |= 8;
        }
        long j3 = o05Var.q;
        long j4 = o05Var.h;
        if (j3 != j4) {
            o05Var.q = j4;
            i12 |= 2;
        }
        long j5 = o05Var.p;
        long j6 = o05Var.g;
        if (j5 != j6) {
            o05Var.p = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            k05 k05Var = o05Var.a;
            if (k05Var != null) {
                k05Var.p(i12);
            }
            Trace.endSection();
        } else if (!o05Var.y) {
            return;
        }
        boolean a = nwd.a(i12, 4);
        boolean z9 = nwd.a(i12, 1) || nwd.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size4 = arrayList.size();
        for (int i14 = 0; i14 < size4; i14++) {
            n05 n05Var3 = (n05) arrayList.get(i14);
            boolean z10 = n05Var3.i;
            d05 d05Var2 = n05Var3.b;
            if (z10 && (n05Var3.h || a || z9)) {
                n05Var3.h = false;
                if (d05Var2.j()) {
                    d05Var2.a();
                } else {
                    d05Var2.invalidateSelf();
                    n05Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
