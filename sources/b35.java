// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class b35 {
    public final /* synthetic */ j35 a;

    public b35(j35 j35Var) {
        this.a = j35Var;
    }

    public final void a() {
        int i;
        j35 j35Var = this.a;
        ArrayList arrayList = j35Var.c;
        ArrayList arrayList2 = j35Var.G;
        long j = j35Var.v;
        long j2 = j35.I;
        if (j != j2) {
            j35Var.v = j2;
            j35Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ave.wm + bwe.b;
        if (j35Var.u != j3) {
            j35Var.u = j3;
            i |= 16;
        }
        Iterator it = j35Var.n.iterator();
        while (it.hasNext()) {
            if (((rb9) it.next()).f0()) {
                j35Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (o3h.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h35 h35Var = (h35) arrayList2.get(i2);
                h35Var.a.a(h35Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i35 i35Var = (i35) arrayList.get(i3);
            if (o3h.a(i, 32)) {
                z25 z25Var = i35Var.b;
                a45 a45Var = j35.H;
                if (!Objects.equals(z25Var.b, a45Var)) {
                    z25Var.b = a45Var;
                    z25Var.g(a45Var);
                }
            }
            if (o3h.a(i, 16)) {
                i35Var.b.updateColors();
            }
            i35Var.b.invalidateSelf();
            i35Var.a.invalidate();
            i35Var.h = true;
        }
        j35Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        wr wrVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        j35 j35Var = this.a;
        ArrayList arrayList2 = j35Var.o;
        Trace.beginSection("G.CheckPositions");
        j35Var.A = false;
        RectF rectF = j35Var.e;
        Rect rect2 = j35Var.z;
        Rect rect3 = j35Var.y;
        t35 t35Var = j35Var.D;
        ArrayList arrayList3 = j35Var.c;
        RectF rectF2 = j35Var.x;
        int width = j35Var.m.getWidth();
        int height = j35Var.m.getHeight();
        if (j35Var.B == width && j35Var.C == height) {
            z = false;
        } else {
            j35Var.B = width;
            j35Var.C = height;
            z = true;
        }
        if (j35Var.f) {
            j35Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            i35 i35Var = (i35) arrayList3.get(i2);
            View view = i35Var.a;
            RectF rectF3 = i35Var.g;
            boolean z6 = z;
            RectF rectF4 = i35Var.f;
            int i3 = size;
            RectF rectF5 = i35Var.d;
            int i4 = i2;
            RectF rectF6 = i35Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = i35Var.e;
            RectF rectF8 = rectF;
            z25 z25Var = i35Var.b;
            ArrayList arrayList5 = arrayList3;
            if (xrf.c(view, j35Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    i35Var.h = true;
                    z25Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                z25Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    i35Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    i35Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-z25Var.c(), -z25Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    i35Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = z25Var.a;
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
                rectF2.inset(-z25Var.c(), -z25Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = i35Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && z25Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != j35Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = i35Var.i == z4 || (z4 && !(!z4 && z25Var.e()));
                            if (z5) {
                                i35Var.i = z4;
                                i35Var.h = true;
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
                                j35Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (i35Var.i == z4) {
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
            t35Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                i35 i35Var2 = (i35) arrayList.get(i5);
                if (i35Var2.i && i35Var2.b.j()) {
                    RectF rectF10 = i35Var2.g;
                    t35Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                t35Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            v35 v35Var = j35Var.d;
            t35 t35Var2 = j35Var.E;
            v35Var.getClass();
            if (t35Var == t35Var2) {
                qf6.j("positions and output must be different arrays");
                return;
            }
            t35Var2.b = 0;
            u35 u35Var = v35Var.a;
            boolean z8 = u35Var.b;
            float f6 = u35Var.a;
            if (z8) {
                f6 *= pm.p;
            }
            v35Var.c = f6;
            u35 u35Var2 = v35Var.b;
            boolean z9 = u35Var2.b;
            float f7 = u35Var2.a;
            if (z9) {
                f7 *= pm.p;
            }
            v35Var.d = f7;
            int i6 = t35Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = t35Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < t35Var2.b) {
                    RectF c2 = t35Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = v35Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = v35Var.d;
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
                            t35Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                t35Var2.a(f12, f11, f10, f13);
            }
            int i9 = t35Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = t35Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = t35Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        t35Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                t35Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = j35Var.w;
        j35Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                ts3 ts3Var = (ts3) arrayList8.get(i13);
                if (ts3Var.e) {
                    ts3Var.e = false;
                    j35Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        yz1 yz1Var = j35Var.p;
        if (yz1Var != null && (wrVar = j35Var.q) != null) {
            wrVar.a = 0;
            s12 s12Var = yz1Var.b;
            ArrayList arrayList9 = s12Var.h4;
            if (s12Var.d != null) {
                wrVar.a(s12Var.i3.a);
                int childCount = s12Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = s12Var.d.getChildAt(i14);
                    if (childAt instanceof g12) {
                        g12 g12Var = (g12) childAt;
                        wrVar.a(i14);
                        wrVar.c(g12Var);
                        if (g12Var.getVisibility() == 0 && g12Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            g12Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                wrVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            g12Var.b0(wrVar);
                        }
                    }
                }
            }
            wr wrVar2 = j35Var.q;
            boolean z10 = wrVar2.a != wrVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= wrVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) wrVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) wrVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) wrVar2.d;
            float[] fArr2 = (float[]) wrVar2.c;
            wrVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            wrVar2.c = fArr;
            wrVar2.b = wrVar2.a;
            if (z10) {
                j35Var.i++;
            }
        }
        long j = j35Var.t;
        long j2 = j35Var.i;
        if (j != j2) {
            j35Var.t = j2;
            i12 |= 8;
        }
        long j3 = j35Var.s;
        long j4 = j35Var.h;
        if (j3 != j4) {
            j35Var.s = j4;
            i12 |= 2;
        }
        long j5 = j35Var.r;
        long j6 = j35Var.g;
        if (j5 != j6) {
            j35Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            f35 f35Var = j35Var.a;
            if (f35Var != null) {
                f35Var.r(i12);
            }
            Trace.endSection();
        } else if (!j35Var.A) {
            return;
        }
        boolean a = o3h.a(i12, 4);
        boolean z11 = o3h.a(i12, 1) || o3h.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            i35 i35Var3 = (i35) arrayList.get(i17);
            boolean z12 = i35Var3.i;
            z25 z25Var2 = i35Var3.b;
            if (z12 && (i35Var3.h || a || z11)) {
                i35Var3.h = false;
                if (z25Var2.j()) {
                    z25Var2.a();
                } else {
                    z25Var2.invalidateSelf();
                    i35Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
