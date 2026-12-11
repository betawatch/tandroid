// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class p35 {
    public final /* synthetic */ y35 a;

    public p35(y35 y35Var) {
        this.a = y35Var;
    }

    public final void a() {
        int i;
        y35 y35Var = this.a;
        ArrayList arrayList = y35Var.c;
        ArrayList arrayList2 = y35Var.G;
        long j = y35Var.v;
        long j2 = y35.I;
        if (j != j2) {
            y35Var.v = j2;
            y35Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = jwb.Cm + hxb.b;
        if (y35Var.u != j3) {
            y35Var.u = j3;
            i |= 16;
        }
        Iterator it = y35Var.n.iterator();
        while (it.hasNext()) {
            if (((ye9) it.next()).d0()) {
                y35Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (h2e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                w35 w35Var = (w35) arrayList2.get(i2);
                w35Var.a.a(w35Var.b.f());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            x35 x35Var = (x35) arrayList.get(i3);
            if (h2e.a(i, 32)) {
                n35 n35Var = x35Var.b;
                p45 p45Var = y35.H;
                if (!Objects.equals(n35Var.b, p45Var)) {
                    n35Var.b = p45Var;
                    n35Var.g(p45Var);
                }
            }
            if (h2e.a(i, 16)) {
                x35Var.b.updateColors();
            }
            x35Var.b.invalidateSelf();
            x35Var.a.invalidate();
            x35Var.h = true;
        }
        y35Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        hr hrVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        y35 y35Var = this.a;
        ArrayList arrayList2 = y35Var.o;
        Trace.beginSection("G.CheckPositions");
        y35Var.A = false;
        RectF rectF = y35Var.e;
        Rect rect2 = y35Var.z;
        Rect rect3 = y35Var.y;
        i45 i45Var = y35Var.D;
        ArrayList arrayList3 = y35Var.c;
        RectF rectF2 = y35Var.x;
        int width = y35Var.m.getWidth();
        int height = y35Var.m.getHeight();
        if (y35Var.B == width && y35Var.C == height) {
            z = false;
        } else {
            y35Var.B = width;
            y35Var.C = height;
            z = true;
        }
        if (y35Var.f) {
            y35Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            x35 x35Var = (x35) arrayList3.get(i2);
            View view = x35Var.a;
            RectF rectF3 = x35Var.g;
            boolean z6 = z;
            RectF rectF4 = x35Var.f;
            int i3 = size;
            RectF rectF5 = x35Var.d;
            int i4 = i2;
            RectF rectF6 = x35Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = x35Var.e;
            RectF rectF8 = rectF;
            n35 n35Var = x35Var.b;
            ArrayList arrayList5 = arrayList3;
            if (frc.c(view, y35Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    x35Var.h = true;
                    n35Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                n35Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    x35Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    x35Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-n35Var.c(), -n35Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    x35Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = n35Var.a;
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
                rectF2.inset(-n35Var.c(), -n35Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = x35Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && n35Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != y35Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = x35Var.i == z4 || (z4 && !(!z4 && n35Var.e()));
                            if (z5) {
                                x35Var.i = z4;
                                x35Var.h = true;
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
                                y35Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (x35Var.i == z4) {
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
            i45Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                x35 x35Var2 = (x35) arrayList.get(i5);
                if (x35Var2.i && x35Var2.b.j()) {
                    RectF rectF10 = x35Var2.g;
                    i45Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                i45Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            k45 k45Var = y35Var.d;
            i45 i45Var2 = y35Var.E;
            k45Var.getClass();
            if (i45Var == i45Var2) {
                ih6.i("positions and output must be different arrays");
                return;
            }
            i45Var2.b = 0;
            j45 j45Var = k45Var.a;
            boolean z8 = j45Var.b;
            float f6 = j45Var.a;
            if (z8) {
                f6 *= am.p;
            }
            k45Var.c = f6;
            j45 j45Var2 = k45Var.b;
            boolean z9 = j45Var2.b;
            float f7 = j45Var2.a;
            if (z9) {
                f7 *= am.p;
            }
            k45Var.d = f7;
            int i6 = i45Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = i45Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < i45Var2.b) {
                    RectF c2 = i45Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = k45Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = k45Var.d;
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
                            i45Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                i45Var2.a(f12, f11, f10, f13);
            }
            int i9 = i45Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = i45Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = i45Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        i45Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                i45Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = y35Var.w;
        y35Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                ct3 ct3Var = (ct3) arrayList8.get(i13);
                if (ct3Var.e) {
                    ct3Var.e = false;
                    y35Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        e12 e12Var = y35Var.p;
        if (e12Var != null && (hrVar = y35Var.q) != null) {
            hrVar.a = 0;
            b32 b32Var = e12Var.b;
            ArrayList arrayList9 = b32Var.e4;
            if (b32Var.d != null) {
                hrVar.a(b32Var.f3.a);
                int childCount = b32Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = b32Var.d.getChildAt(i14);
                    if (childAt instanceof p22) {
                        p22 p22Var = (p22) childAt;
                        hrVar.a(i14);
                        hrVar.c(p22Var);
                        if (p22Var.getVisibility() == 0 && p22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            p22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                hrVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            p22Var.b0(hrVar);
                        }
                    }
                }
            }
            hr hrVar2 = y35Var.q;
            boolean z10 = hrVar2.a != hrVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= hrVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) hrVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) hrVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) hrVar2.d;
            float[] fArr2 = (float[]) hrVar2.c;
            hrVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            hrVar2.c = fArr;
            hrVar2.b = hrVar2.a;
            if (z10) {
                y35Var.i++;
            }
        }
        long j = y35Var.t;
        long j2 = y35Var.i;
        if (j != j2) {
            y35Var.t = j2;
            i12 |= 8;
        }
        long j3 = y35Var.s;
        long j4 = y35Var.h;
        if (j3 != j4) {
            y35Var.s = j4;
            i12 |= 2;
        }
        long j5 = y35Var.r;
        long j6 = y35Var.g;
        if (j5 != j6) {
            y35Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            u35 u35Var = y35Var.a;
            if (u35Var != null) {
                u35Var.o(i12);
            }
            Trace.endSection();
        } else if (!y35Var.A) {
            return;
        }
        boolean a = h2e.a(i12, 4);
        boolean z11 = h2e.a(i12, 1) || h2e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            x35 x35Var3 = (x35) arrayList.get(i17);
            boolean z12 = x35Var3.i;
            n35 n35Var2 = x35Var3.b;
            if (z12 && (x35Var3.h || a || z11)) {
                x35Var3.h = false;
                if (n35Var2.j()) {
                    n35Var2.a();
                } else {
                    n35Var2.invalidateSelf();
                    x35Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
