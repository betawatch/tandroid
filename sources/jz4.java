// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jz4 {
    public final /* synthetic */ sz4 a;

    public jz4(sz4 sz4Var) {
        this.a = sz4Var;
    }

    public final void a() {
        int i;
        sz4 sz4Var = this.a;
        ArrayList arrayList = sz4Var.c;
        ArrayList arrayList2 = sz4Var.E;
        long j = sz4Var.t;
        long j2 = sz4.G;
        if (j != j2) {
            sz4Var.t = j2;
            sz4Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = pqb.Em + nrb.b;
        if (sz4Var.s != j3) {
            sz4Var.s = j3;
            i |= 16;
        }
        Iterator it = sz4Var.n.iterator();
        while (it.hasNext()) {
            if (((l99) it.next()).d0()) {
                sz4Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (svd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                qz4 qz4Var = (qz4) arrayList2.get(i2);
                qz4Var.a.a(qz4Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            rz4 rz4Var = (rz4) arrayList.get(i3);
            if (svd.a(i, 32)) {
                hz4 hz4Var = rz4Var.b;
                i05 i05Var = sz4.F;
                if (!Objects.equals(hz4Var.b, i05Var)) {
                    hz4Var.b = i05Var;
                    hz4Var.g(i05Var);
                }
            }
            if (svd.a(i, 16)) {
                rz4Var.b.updateColors();
            }
            rz4Var.b.invalidateSelf();
            rz4Var.a.invalidate();
            rz4Var.h = true;
        }
        sz4Var.u |= i;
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
        sz4 sz4Var = this.a;
        ArrayList arrayList2 = sz4Var.o;
        Trace.beginSection("G.CheckPositions");
        sz4Var.y = false;
        RectF rectF = sz4Var.e;
        Rect rect = sz4Var.x;
        Rect rect2 = sz4Var.w;
        c05 c05Var = sz4Var.B;
        ArrayList arrayList3 = sz4Var.c;
        RectF rectF2 = sz4Var.v;
        int width = sz4Var.m.getWidth();
        int height = sz4Var.m.getHeight();
        if (sz4Var.z == width && sz4Var.A == height) {
            z = false;
        } else {
            sz4Var.z = width;
            sz4Var.A = height;
            z = true;
        }
        if (sz4Var.f) {
            sz4Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            rz4 rz4Var = (rz4) arrayList3.get(i2);
            View view = rz4Var.a;
            RectF rectF3 = rz4Var.g;
            boolean z7 = z;
            RectF rectF4 = rz4Var.f;
            int i3 = size;
            RectF rectF5 = rz4Var.d;
            int i4 = i2;
            RectF rectF6 = rz4Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = rz4Var.e;
            RectF rectF8 = rectF;
            hz4 hz4Var = rz4Var.b;
            ArrayList arrayList5 = arrayList3;
            if (plc.c(view, sz4Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    rz4Var.h = true;
                    hz4Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                hz4Var.b(rect2);
                rectF2.set(rect2);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    rz4Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    rz4Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-hz4Var.c(), -hz4Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    rz4Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect3 = hz4Var.a;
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
                rectF2.inset(-hz4Var.c(), -hz4Var.d());
                if (rectF3.equals(rectF2)) {
                    z4 = false;
                } else {
                    rectF3.set(rectF2);
                    z4 = true;
                }
                View view2 = rz4Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow() && rectF7.intersects(0.0f, 0.0f, width, height) && hz4Var.c > 0) {
                    View view3 = view2;
                    while (view3 != null && view3 != sz4Var.m) {
                        if (view3.getVisibility() != 0 || view3.getAlpha() <= 0.0f) {
                            break;
                        }
                        Object parent = view3.getParent();
                        view3 = parent instanceof View ? (View) parent : null;
                    }
                    if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                        z5 = true;
                        z6 = rz4Var.i == z5 || (z5 && !(!z5 && hz4Var.e()));
                        if (z6) {
                            rz4Var.i = z5;
                            rz4Var.h = true;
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
                            sz4Var.y = true;
                        }
                    }
                }
                z5 = false;
                if (rz4Var.i == z5) {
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
            c05Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                rz4 rz4Var2 = (rz4) arrayList.get(i5);
                if (rz4Var2.i && rz4Var2.b.j()) {
                    RectF rectF10 = rz4Var2.g;
                    c05Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                c05Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            d05 d05Var = sz4Var.d;
            c05 c05Var2 = sz4Var.C;
            d05Var.getClass();
            if (c05Var == c05Var2) {
                kr5.i("positions and output must be different arrays");
                return;
            }
            c05Var2.b = 0;
            int i6 = c05Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = c05Var.c(i7);
                float f5 = c.left;
                float f6 = c.top;
                float f7 = c.right;
                float f8 = f6;
                float f9 = f5;
                float f10 = c.bottom;
                int i8 = 0;
                while (i8 < c05Var2.b) {
                    RectF c2 = c05Var2.c(i8);
                    float f11 = c2.left;
                    float f12 = c2.right;
                    if (f7 >= f11 ? f12 >= f9 || f9 - f12 <= Float.POSITIVE_INFINITY : f11 - f7 <= Float.POSITIVE_INFINITY) {
                        float f13 = c2.top;
                        float f14 = c2.bottom;
                        i = i6;
                        float f15 = d05Var.a;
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
                            c05Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                c05Var2.a(f9, f8, f7, f10);
            }
            int i9 = c05Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = c05Var2.c(i10);
                float f16 = c3.left;
                float f17 = c3.top;
                float f18 = c3.right;
                float f19 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = c05Var2.c(i11);
                    float f20 = c4.top;
                    float f21 = c4.left;
                    int compare = Float.compare(f20, f17);
                    if (compare == 0) {
                        compare = Float.compare(f21, f16);
                    }
                    if (compare > 0) {
                        c05Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                c05Var2.c(i11 + 1).set(f16, f17, f18, f19);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = sz4Var.u;
        sz4Var.u = 0;
        if (z8) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                dr3 dr3Var = (dr3) arrayList8.get(i13);
                if (dr3Var.e) {
                    dr3Var.e = false;
                    sz4Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        long j = sz4Var.r;
        long j2 = sz4Var.i;
        if (j != j2) {
            sz4Var.r = j2;
            i12 |= 8;
        }
        long j3 = sz4Var.q;
        long j4 = sz4Var.h;
        if (j3 != j4) {
            sz4Var.q = j4;
            i12 |= 2;
        }
        long j5 = sz4Var.p;
        long j6 = sz4Var.g;
        if (j5 != j6) {
            sz4Var.p = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            oz4 oz4Var = sz4Var.a;
            if (oz4Var != null) {
                oz4Var.q(i12);
            }
            Trace.endSection();
        } else if (!sz4Var.y) {
            return;
        }
        boolean a = svd.a(i12, 4);
        boolean z9 = svd.a(i12, 1) || svd.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size4 = arrayList.size();
        for (int i14 = 0; i14 < size4; i14++) {
            rz4 rz4Var3 = (rz4) arrayList.get(i14);
            boolean z10 = rz4Var3.i;
            hz4 hz4Var2 = rz4Var3.b;
            if (z10 && (rz4Var3.h || a || z9)) {
                rz4Var3.h = false;
                if (hz4Var2.j()) {
                    hz4Var2.a();
                } else {
                    hz4Var2.invalidateSelf();
                    rz4Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
