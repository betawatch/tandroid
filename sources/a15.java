// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class a15 {
    public final /* synthetic */ j15 a;

    public a15(j15 j15Var) {
        this.a = j15Var;
    }

    public final void a() {
        int i;
        j15 j15Var = this.a;
        ArrayList arrayList = j15Var.c;
        ArrayList arrayList2 = j15Var.G;
        long j = j15Var.v;
        long j2 = j15.I;
        if (j != j2) {
            j15Var.v = j2;
            j15Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = etb.Em + cub.b;
        if (j15Var.u != j3) {
            j15Var.u = j3;
            i |= 16;
        }
        Iterator it = j15Var.n.iterator();
        while (it.hasNext()) {
            if (((ub9) it.next()).d0()) {
                j15Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (bzd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h15 h15Var = (h15) arrayList2.get(i2);
                h15Var.a.a(h15Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i15 i15Var = (i15) arrayList.get(i3);
            if (bzd.a(i, 32)) {
                y05 y05Var = i15Var.b;
                a25 a25Var = j15.H;
                if (!Objects.equals(y05Var.b, a25Var)) {
                    y05Var.b = a25Var;
                    y05Var.g(a25Var);
                }
            }
            if (bzd.a(i, 16)) {
                i15Var.b.updateColors();
            }
            i15Var.b.invalidateSelf();
            i15Var.a.invalidate();
            i15Var.h = true;
        }
        j15Var.w |= i;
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
        j15 j15Var = this.a;
        ArrayList arrayList2 = j15Var.o;
        Trace.beginSection("G.CheckPositions");
        j15Var.A = false;
        RectF rectF = j15Var.e;
        Rect rect2 = j15Var.z;
        Rect rect3 = j15Var.y;
        t15 t15Var = j15Var.D;
        ArrayList arrayList3 = j15Var.c;
        RectF rectF2 = j15Var.x;
        int width = j15Var.m.getWidth();
        int height = j15Var.m.getHeight();
        if (j15Var.B == width && j15Var.C == height) {
            z = false;
        } else {
            j15Var.B = width;
            j15Var.C = height;
            z = true;
        }
        if (j15Var.f) {
            j15Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            i15 i15Var = (i15) arrayList3.get(i2);
            View view = i15Var.a;
            RectF rectF3 = i15Var.g;
            boolean z6 = z;
            RectF rectF4 = i15Var.f;
            int i3 = size;
            RectF rectF5 = i15Var.d;
            int i4 = i2;
            RectF rectF6 = i15Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = i15Var.e;
            RectF rectF8 = rectF;
            y05 y05Var = i15Var.b;
            ArrayList arrayList5 = arrayList3;
            if (eoc.c(view, j15Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    i15Var.h = true;
                    y05Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                y05Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    i15Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    i15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-y05Var.c(), -y05Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    i15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = y05Var.a;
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
                rectF2.inset(-y05Var.c(), -y05Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = i15Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && y05Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != j15Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = i15Var.i == z4 || (z4 && !(!z4 && y05Var.e()));
                            if (z5) {
                                i15Var.i = z4;
                                i15Var.h = true;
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
                                j15Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (i15Var.i == z4) {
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
            t15Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                i15 i15Var2 = (i15) arrayList.get(i5);
                if (i15Var2.i && i15Var2.b.j()) {
                    RectF rectF10 = i15Var2.g;
                    t15Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                t15Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            v15 v15Var = j15Var.d;
            t15 t15Var2 = j15Var.E;
            v15Var.getClass();
            if (t15Var == t15Var2) {
                te6.i("positions and output must be different arrays");
                return;
            }
            t15Var2.b = 0;
            u15 u15Var = v15Var.a;
            boolean z8 = u15Var.b;
            float f6 = u15Var.a;
            if (z8) {
                f6 *= gl.p;
            }
            v15Var.c = f6;
            u15 u15Var2 = v15Var.b;
            boolean z9 = u15Var2.b;
            float f7 = u15Var2.a;
            if (z9) {
                f7 *= gl.p;
            }
            v15Var.d = f7;
            int i6 = t15Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = t15Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < t15Var2.b) {
                    RectF c2 = t15Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = v15Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = v15Var.d;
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
                            t15Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                t15Var2.a(f12, f11, f10, f13);
            }
            int i9 = t15Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = t15Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = t15Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        t15Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                t15Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = j15Var.w;
        j15Var.w = 0;
        if (z7) {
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
                    j15Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        l02 l02Var = j15Var.p;
        if (l02Var != null && (hqVar = j15Var.q) != null) {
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
            hq hqVar2 = j15Var.q;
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
                j15Var.i++;
            }
        }
        long j = j15Var.t;
        long j2 = j15Var.i;
        if (j != j2) {
            j15Var.t = j2;
            i12 |= 8;
        }
        long j3 = j15Var.s;
        long j4 = j15Var.h;
        if (j3 != j4) {
            j15Var.s = j4;
            i12 |= 2;
        }
        long j5 = j15Var.r;
        long j6 = j15Var.g;
        if (j5 != j6) {
            j15Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            f15 f15Var = j15Var.a;
            if (f15Var != null) {
                f15Var.o(i12);
            }
            Trace.endSection();
        } else if (!j15Var.A) {
            return;
        }
        boolean a = bzd.a(i12, 4);
        boolean z11 = bzd.a(i12, 1) || bzd.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            i15 i15Var3 = (i15) arrayList.get(i17);
            boolean z12 = i15Var3.i;
            y05 y05Var2 = i15Var3.b;
            if (z12 && (i15Var3.h || a || z11)) {
                i15Var3.h = false;
                if (y05Var2.j()) {
                    y05Var2.a();
                } else {
                    y05Var2.invalidateSelf();
                    i15Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
