// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class b15 {
    public final /* synthetic */ k15 a;

    public b15(k15 k15Var) {
        this.a = k15Var;
    }

    public final void a() {
        int i;
        k15 k15Var = this.a;
        ArrayList arrayList = k15Var.c;
        ArrayList arrayList2 = k15Var.G;
        long j = k15Var.v;
        long j2 = k15.I;
        if (j != j2) {
            k15Var.v = j2;
            k15Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ctb.Em + aub.b;
        if (k15Var.u != j3) {
            k15Var.u = j3;
            i |= 16;
        }
        Iterator it = k15Var.n.iterator();
        while (it.hasNext()) {
            if (((tb9) it.next()).d0()) {
                k15Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (azd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                i15 i15Var = (i15) arrayList2.get(i2);
                i15Var.a.a(i15Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            j15 j15Var = (j15) arrayList.get(i3);
            if (azd.a(i, 32)) {
                z05 z05Var = j15Var.b;
                b25 b25Var = k15.H;
                if (!Objects.equals(z05Var.b, b25Var)) {
                    z05Var.b = b25Var;
                    z05Var.g(b25Var);
                }
            }
            if (azd.a(i, 16)) {
                j15Var.b.updateColors();
            }
            j15Var.b.invalidateSelf();
            j15Var.a.invalidate();
            j15Var.h = true;
        }
        k15Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        hq hqVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        k15 k15Var = this.a;
        ArrayList arrayList2 = k15Var.o;
        Trace.beginSection("G.CheckPositions");
        k15Var.A = false;
        RectF rectF = k15Var.e;
        Rect rect2 = k15Var.z;
        Rect rect3 = k15Var.y;
        u15 u15Var = k15Var.D;
        ArrayList arrayList3 = k15Var.c;
        RectF rectF2 = k15Var.x;
        int width = k15Var.m.getWidth();
        int height = k15Var.m.getHeight();
        if (k15Var.B == width && k15Var.C == height) {
            z = false;
        } else {
            k15Var.B = width;
            k15Var.C = height;
            z = true;
        }
        if (k15Var.f) {
            k15Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            j15 j15Var = (j15) arrayList3.get(i2);
            View view = j15Var.a;
            RectF rectF3 = j15Var.g;
            boolean z6 = z;
            RectF rectF4 = j15Var.f;
            int i3 = size;
            RectF rectF5 = j15Var.d;
            int i4 = i2;
            RectF rectF6 = j15Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = j15Var.e;
            RectF rectF8 = rectF;
            z05 z05Var = j15Var.b;
            ArrayList arrayList5 = arrayList3;
            if (aoc.c(view, k15Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    j15Var.h = true;
                    z05Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                z05Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    j15Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    j15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-z05Var.c(), -z05Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    j15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = z05Var.a;
                rect2.set(rect4);
                if (rect4.isEmpty()) {
                    rect = rect3;
                } else {
                    float f = rect2.left;
                    float f2 = rectF6.left;
                    float f3 = rect2.top;
                    float f4 = rectF6.top;
                    rect = rect3;
                    rectF2.union(f + f2, f3 + f4, rect2.right + f2, rect2.bottom + f4);
                }
                rectF2.inset(-z05Var.c(), -z05Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = j15Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && z05Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != k15Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = j15Var.i == z4 || (z4 && !(!z4 && z05Var.e()));
                            if (z5) {
                                j15Var.i = z4;
                                j15Var.h = true;
                                z3 = true;
                                z2 = true;
                            }
                            if ((!z4 || z5) && z3) {
                                z = true;
                                i2 = i4 + 1;
                                size = i3;
                                arrayList2 = arrayList4;
                                rectF = rectF8;
                                arrayList3 = arrayList5;
                                rect3 = rect;
                            } else if (z4 && z2) {
                                k15Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (j15Var.i == z4) {
                }
                if (z5) {
                }
                if (z4) {
                }
                z = true;
                i2 = i4 + 1;
                size = i3;
                arrayList2 = arrayList4;
                rectF = rectF8;
                arrayList3 = arrayList5;
                rect3 = rect;
            } else {
                rect = rect3;
            }
            z = z6;
            i2 = i4 + 1;
            size = i3;
            arrayList2 = arrayList4;
            rectF = rectF8;
            arrayList3 = arrayList5;
            rect3 = rect;
        }
        ArrayList arrayList6 = arrayList2;
        RectF rectF9 = rectF;
        ArrayList arrayList7 = arrayList3;
        boolean z7 = z;
        if (z7) {
            u15Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                j15 j15Var2 = (j15) arrayList.get(i5);
                if (j15Var2.i && j15Var2.b.j()) {
                    RectF rectF10 = j15Var2.g;
                    u15Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                u15Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            w15 w15Var = k15Var.d;
            u15 u15Var2 = k15Var.E;
            w15Var.getClass();
            if (u15Var == u15Var2) {
                ue6.j("positions and output must be different arrays");
                return;
            }
            u15Var2.b = 0;
            v15 v15Var = w15Var.a;
            boolean z8 = v15Var.b;
            float f6 = v15Var.a;
            if (z8) {
                f6 *= gl.p;
            }
            w15Var.c = f6;
            v15 v15Var2 = w15Var.b;
            boolean z9 = v15Var2.b;
            float f7 = v15Var2.a;
            if (z9) {
                f7 *= gl.p;
            }
            w15Var.d = f7;
            int i6 = u15Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = u15Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < u15Var2.b) {
                    RectF c2 = u15Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = w15Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = w15Var.d;
                        if (f13 >= f17 ? f18 >= f11 || f11 - f18 <= f19 : f17 - f13 <= f19) {
                            if (f14 < f12) {
                                f12 = f14;
                            }
                            if (f17 < f11) {
                                f11 = f17;
                            }
                            if (f15 > f10) {
                                f10 = f15;
                            }
                            if (f18 > f13) {
                                f13 = f18;
                            }
                            u15Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                u15Var2.a(f12, f11, f10, f13);
            }
            int i9 = u15Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = u15Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = u15Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        u15Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                u15Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = k15Var.w;
        k15Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                bs3 bs3Var = (bs3) arrayList8.get(i13);
                if (bs3Var.e) {
                    bs3Var.e = false;
                    k15Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        l02 l02Var = k15Var.p;
        if (l02Var != null && (hqVar = k15Var.q) != null) {
            hqVar.a = 0;
            j22 j22Var = l02Var.b;
            ArrayList arrayList9 = j22Var.e4;
            if (j22Var.d != null) {
                hqVar.a(j22Var.f3.a);
                int childCount = j22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = j22Var.d.getChildAt(i14);
                    if (childAt instanceof x12) {
                        x12 x12Var = (x12) childAt;
                        hqVar.a(i14);
                        hqVar.c(x12Var);
                        if (x12Var.getVisibility() == 0 && x12Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            x12Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                hqVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            x12Var.b0(hqVar);
                        }
                    }
                }
            }
            hq hqVar2 = k15Var.q;
            boolean z10 = hqVar2.a != hqVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= hqVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) hqVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) hqVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) hqVar2.d;
            float[] fArr2 = (float[]) hqVar2.c;
            hqVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            hqVar2.c = fArr;
            hqVar2.b = hqVar2.a;
            if (z10) {
                k15Var.i++;
            }
        }
        long j = k15Var.t;
        long j2 = k15Var.i;
        if (j != j2) {
            k15Var.t = j2;
            i12 |= 8;
        }
        long j3 = k15Var.s;
        long j4 = k15Var.h;
        if (j3 != j4) {
            k15Var.s = j4;
            i12 |= 2;
        }
        long j5 = k15Var.r;
        long j6 = k15Var.g;
        if (j5 != j6) {
            k15Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            g15 g15Var = k15Var.a;
            if (g15Var != null) {
                g15Var.o(i12);
            }
            Trace.endSection();
        } else if (!k15Var.A) {
            return;
        }
        boolean a = azd.a(i12, 4);
        boolean z11 = azd.a(i12, 1) || azd.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            j15 j15Var3 = (j15) arrayList.get(i17);
            boolean z12 = j15Var3.i;
            z05 z05Var2 = j15Var3.b;
            if (z12 && (j15Var3.h || a || z11)) {
                j15Var3.h = false;
                if (z05Var2.j()) {
                    z05Var2.a();
                } else {
                    z05Var2.invalidateSelf();
                    j15Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
