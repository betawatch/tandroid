// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class d45 {
    public final /* synthetic */ l45 a;

    public d45(l45 l45Var) {
        this.a = l45Var;
    }

    public final void a() {
        int i;
        l45 l45Var = this.a;
        ArrayList arrayList = l45Var.c;
        ArrayList arrayList2 = l45Var.G;
        long j = l45Var.v;
        long j2 = l45.I;
        if (j != j2) {
            l45Var.v = j2;
            l45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = cyb.wm + ezb.b;
        if (l45Var.u != j3) {
            l45Var.u = j3;
            i |= 16;
        }
        Iterator it = l45Var.n.iterator();
        while (it.hasNext()) {
            if (((dg9) it.next()).e0()) {
                l45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (j4e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                j45 j45Var = (j45) arrayList2.get(i2);
                j45Var.a.a(j45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            k45 k45Var = (k45) arrayList.get(i3);
            if (j4e.a(i, 32)) {
                b45 b45Var = k45Var.b;
                c55 c55Var = l45.H;
                if (!Objects.equals(b45Var.b, c55Var)) {
                    b45Var.b = c55Var;
                    b45Var.g(c55Var);
                }
            }
            if (j4e.a(i, 16)) {
                k45Var.b.updateColors();
            }
            k45Var.b.invalidateSelf();
            k45Var.a.invalidate();
            k45Var.h = true;
        }
        l45Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        ir irVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        l45 l45Var = this.a;
        ArrayList arrayList2 = l45Var.o;
        Trace.beginSection("G.CheckPositions");
        l45Var.A = false;
        RectF rectF = l45Var.e;
        Rect rect2 = l45Var.z;
        Rect rect3 = l45Var.y;
        v45 v45Var = l45Var.D;
        ArrayList arrayList3 = l45Var.c;
        RectF rectF2 = l45Var.x;
        int width = l45Var.m.getWidth();
        int height = l45Var.m.getHeight();
        if (l45Var.B == width && l45Var.C == height) {
            z = false;
        } else {
            l45Var.B = width;
            l45Var.C = height;
            z = true;
        }
        if (l45Var.f) {
            l45Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            k45 k45Var = (k45) arrayList3.get(i2);
            View view = k45Var.a;
            RectF rectF3 = k45Var.g;
            boolean z6 = z;
            RectF rectF4 = k45Var.f;
            int i3 = size;
            RectF rectF5 = k45Var.d;
            int i4 = i2;
            RectF rectF6 = k45Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = k45Var.e;
            RectF rectF8 = rectF;
            b45 b45Var = k45Var.b;
            ArrayList arrayList5 = arrayList3;
            if (gtc.c(view, l45Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    k45Var.h = true;
                    b45Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                b45Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    k45Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    k45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-b45Var.c(), -b45Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    k45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = b45Var.a;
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
                rectF2.inset(-b45Var.c(), -b45Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = k45Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && b45Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != l45Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = k45Var.i == z4 || (z4 && !(!z4 && b45Var.e()));
                            if (z5) {
                                k45Var.i = z4;
                                k45Var.h = true;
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
                                l45Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (k45Var.i == z4) {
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
            v45Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                k45 k45Var2 = (k45) arrayList.get(i5);
                if (k45Var2.i && k45Var2.b.j()) {
                    RectF rectF10 = k45Var2.g;
                    v45Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                v45Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            x45 x45Var = l45Var.d;
            v45 v45Var2 = l45Var.E;
            x45Var.getClass();
            if (v45Var == v45Var2) {
                gi6.j("positions and output must be different arrays");
                return;
            }
            v45Var2.b = 0;
            w45 w45Var = x45Var.a;
            boolean z8 = w45Var.b;
            float f6 = w45Var.a;
            if (z8) {
                f6 *= bm.p;
            }
            x45Var.c = f6;
            w45 w45Var2 = x45Var.b;
            boolean z9 = w45Var2.b;
            float f7 = w45Var2.a;
            if (z9) {
                f7 *= bm.p;
            }
            x45Var.d = f7;
            int i6 = v45Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = v45Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < v45Var2.b) {
                    RectF c2 = v45Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = x45Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = x45Var.d;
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
                            v45Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                v45Var2.a(f12, f11, f10, f13);
            }
            int i9 = v45Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = v45Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = v45Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        v45Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                v45Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = l45Var.w;
        l45Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                st3 st3Var = (st3) arrayList8.get(i13);
                if (st3Var.e) {
                    st3Var.e = false;
                    l45Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        e12 e12Var = l45Var.p;
        if (e12Var != null && (irVar = l45Var.q) != null) {
            irVar.a = 0;
            b32 b32Var = e12Var.b;
            ArrayList arrayList9 = b32Var.e4;
            if (b32Var.d != null) {
                irVar.a(b32Var.f3.a);
                int childCount = b32Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = b32Var.d.getChildAt(i14);
                    if (childAt instanceof p22) {
                        p22 p22Var = (p22) childAt;
                        irVar.a(i14);
                        irVar.c(p22Var);
                        if (p22Var.getVisibility() == 0 && p22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            p22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                irVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            p22Var.c0(irVar);
                        }
                    }
                }
            }
            ir irVar2 = l45Var.q;
            boolean z10 = irVar2.a != irVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= irVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) irVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) irVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) irVar2.d;
            float[] fArr2 = (float[]) irVar2.c;
            irVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            irVar2.c = fArr;
            irVar2.b = irVar2.a;
            if (z10) {
                l45Var.i++;
            }
        }
        long j = l45Var.t;
        long j2 = l45Var.i;
        if (j != j2) {
            l45Var.t = j2;
            i12 |= 8;
        }
        long j3 = l45Var.s;
        long j4 = l45Var.h;
        if (j3 != j4) {
            l45Var.s = j4;
            i12 |= 2;
        }
        long j5 = l45Var.r;
        long j6 = l45Var.g;
        if (j5 != j6) {
            l45Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            h45 h45Var = l45Var.a;
            if (h45Var != null) {
                h45Var.q(i12);
            }
            Trace.endSection();
        } else if (!l45Var.A) {
            return;
        }
        boolean a = j4e.a(i12, 4);
        boolean z11 = j4e.a(i12, 1) || j4e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            k45 k45Var3 = (k45) arrayList.get(i17);
            boolean z12 = k45Var3.i;
            b45 b45Var2 = k45Var3.b;
            if (z12 && (k45Var3.h || a || z11)) {
                k45Var3.h = false;
                if (b45Var2.j()) {
                    b45Var2.a();
                } else {
                    b45Var2.invalidateSelf();
                    k45Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
