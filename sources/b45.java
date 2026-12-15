// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class b45 {
    public final /* synthetic */ j45 a;

    public b45(j45 j45Var) {
        this.a = j45Var;
    }

    public final void a() {
        int i;
        j45 j45Var = this.a;
        ArrayList arrayList = j45Var.c;
        ArrayList arrayList2 = j45Var.G;
        long j = j45Var.v;
        long j2 = j45.I;
        if (j != j2) {
            j45Var.v = j2;
            j45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = vxb.wm + xyb.b;
        if (j45Var.u != j3) {
            j45Var.u = j3;
            i |= 16;
        }
        Iterator it = j45Var.n.iterator();
        while (it.hasNext()) {
            if (((ag9) it.next()).e0()) {
                j45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (z3e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h45 h45Var = (h45) arrayList2.get(i2);
                h45Var.a.a(h45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i45 i45Var = (i45) arrayList.get(i3);
            if (z3e.a(i, 32)) {
                z35 z35Var = i45Var.b;
                a55 a55Var = j45.H;
                if (!Objects.equals(z35Var.b, a55Var)) {
                    z35Var.b = a55Var;
                    z35Var.g(a55Var);
                }
            }
            if (z3e.a(i, 16)) {
                i45Var.b.updateColors();
            }
            i45Var.b.invalidateSelf();
            i45Var.a.invalidate();
            i45Var.h = true;
        }
        j45Var.w |= i;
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
        j45 j45Var = this.a;
        ArrayList arrayList2 = j45Var.o;
        Trace.beginSection("G.CheckPositions");
        j45Var.A = false;
        RectF rectF = j45Var.e;
        Rect rect2 = j45Var.z;
        Rect rect3 = j45Var.y;
        t45 t45Var = j45Var.D;
        ArrayList arrayList3 = j45Var.c;
        RectF rectF2 = j45Var.x;
        int width = j45Var.m.getWidth();
        int height = j45Var.m.getHeight();
        if (j45Var.B == width && j45Var.C == height) {
            z = false;
        } else {
            j45Var.B = width;
            j45Var.C = height;
            z = true;
        }
        if (j45Var.f) {
            j45Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            i45 i45Var = (i45) arrayList3.get(i2);
            View view = i45Var.a;
            RectF rectF3 = i45Var.g;
            boolean z6 = z;
            RectF rectF4 = i45Var.f;
            int i3 = size;
            RectF rectF5 = i45Var.d;
            int i4 = i2;
            RectF rectF6 = i45Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = i45Var.e;
            RectF rectF8 = rectF;
            z35 z35Var = i45Var.b;
            ArrayList arrayList5 = arrayList3;
            if (ysc.c(view, j45Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    i45Var.h = true;
                    z35Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                z35Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    i45Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    i45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-z35Var.c(), -z35Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    i45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = z35Var.a;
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
                rectF2.inset(-z35Var.c(), -z35Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = i45Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && z35Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != j45Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = i45Var.i == z4 || (z4 && !(!z4 && z35Var.e()));
                            if (z5) {
                                i45Var.i = z4;
                                i45Var.h = true;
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
                                j45Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (i45Var.i == z4) {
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
            t45Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                i45 i45Var2 = (i45) arrayList.get(i5);
                if (i45Var2.i && i45Var2.b.j()) {
                    RectF rectF10 = i45Var2.g;
                    t45Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                t45Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            v45 v45Var = j45Var.d;
            t45 t45Var2 = j45Var.E;
            v45Var.getClass();
            if (t45Var == t45Var2) {
                ei6.j("positions and output must be different arrays");
                return;
            }
            t45Var2.b = 0;
            u45 u45Var = v45Var.a;
            boolean z8 = u45Var.b;
            float f6 = u45Var.a;
            if (z8) {
                f6 *= bm.p;
            }
            v45Var.c = f6;
            u45 u45Var2 = v45Var.b;
            boolean z9 = u45Var2.b;
            float f7 = u45Var2.a;
            if (z9) {
                f7 *= bm.p;
            }
            v45Var.d = f7;
            int i6 = t45Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = t45Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < t45Var2.b) {
                    RectF c2 = t45Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = v45Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = v45Var.d;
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
                            t45Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                t45Var2.a(f12, f11, f10, f13);
            }
            int i9 = t45Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = t45Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = t45Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        t45Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                t45Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = j45Var.w;
        j45Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                qt3 qt3Var = (qt3) arrayList8.get(i13);
                if (qt3Var.e) {
                    qt3Var.e = false;
                    j45Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        e12 e12Var = j45Var.p;
        if (e12Var != null && (irVar = j45Var.q) != null) {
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
            ir irVar2 = j45Var.q;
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
                j45Var.i++;
            }
        }
        long j = j45Var.t;
        long j2 = j45Var.i;
        if (j != j2) {
            j45Var.t = j2;
            i12 |= 8;
        }
        long j3 = j45Var.s;
        long j4 = j45Var.h;
        if (j3 != j4) {
            j45Var.s = j4;
            i12 |= 2;
        }
        long j5 = j45Var.r;
        long j6 = j45Var.g;
        if (j5 != j6) {
            j45Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            f45 f45Var = j45Var.a;
            if (f45Var != null) {
                f45Var.q(i12);
            }
            Trace.endSection();
        } else if (!j45Var.A) {
            return;
        }
        boolean a = z3e.a(i12, 4);
        boolean z11 = z3e.a(i12, 1) || z3e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            i45 i45Var3 = (i45) arrayList.get(i17);
            boolean z12 = i45Var3.i;
            z35 z35Var2 = i45Var3.b;
            if (z12 && (i45Var3.h || a || z11)) {
                i45Var3.h = false;
                if (z35Var2.j()) {
                    z35Var2.a();
                } else {
                    z35Var2.invalidateSelf();
                    i45Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
