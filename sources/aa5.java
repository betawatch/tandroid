// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class aa5 {
    public final /* synthetic */ ia5 a;

    public aa5(ia5 ia5Var) {
        this.a = ia5Var;
    }

    public final void a() {
        int i;
        ia5 ia5Var = this.a;
        ArrayList arrayList = ia5Var.c;
        ArrayList arrayList2 = ia5Var.G;
        long j = ia5Var.v;
        long j2 = ia5.I;
        if (j != j2) {
            ia5Var.v = j2;
            ia5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = d7c.wm + f8c.b;
        if (ia5Var.u != j3) {
            ia5Var.u = j3;
            i |= 16;
        }
        Iterator it = ia5Var.n.iterator();
        while (it.hasNext()) {
            if (((un9) it.next()).f0()) {
                ia5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (pge.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ga5 ga5Var = (ga5) arrayList2.get(i2);
                ga5Var.a.a(ga5Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ha5 ha5Var = (ha5) arrayList.get(i3);
            if (pge.a(i, 32)) {
                y95 y95Var = ha5Var.b;
                za5 za5Var = ia5.H;
                if (!Objects.equals(y95Var.b, za5Var)) {
                    y95Var.b = za5Var;
                    y95Var.g(za5Var);
                }
            }
            if (pge.a(i, 16)) {
                ha5Var.b.updateColors();
            }
            ha5Var.b.invalidateSelf();
            ha5Var.a.invalidate();
            ha5Var.h = true;
        }
        ia5Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        js jsVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        ia5 ia5Var = this.a;
        ArrayList arrayList2 = ia5Var.o;
        Trace.beginSection("G.CheckPositions");
        ia5Var.A = false;
        RectF rectF = ia5Var.e;
        Rect rect2 = ia5Var.z;
        Rect rect3 = ia5Var.y;
        sa5 sa5Var = ia5Var.D;
        ArrayList arrayList3 = ia5Var.c;
        RectF rectF2 = ia5Var.x;
        int width = ia5Var.m.getWidth();
        int height = ia5Var.m.getHeight();
        if (ia5Var.B == width && ia5Var.C == height) {
            z = false;
        } else {
            ia5Var.B = width;
            ia5Var.C = height;
            z = true;
        }
        if (ia5Var.f) {
            ia5Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            ha5 ha5Var = (ha5) arrayList3.get(i2);
            View view = ha5Var.a;
            RectF rectF3 = ha5Var.g;
            boolean z6 = z;
            RectF rectF4 = ha5Var.f;
            int i3 = size;
            RectF rectF5 = ha5Var.d;
            int i4 = i2;
            RectF rectF6 = ha5Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = ha5Var.e;
            RectF rectF8 = rectF;
            y95 y95Var = ha5Var.b;
            ArrayList arrayList5 = arrayList3;
            if (r4d.c(view, ia5Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    ha5Var.h = true;
                    y95Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                y95Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    ha5Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    ha5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-y95Var.c(), -y95Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    ha5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = y95Var.a;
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
                rectF2.inset(-y95Var.c(), -y95Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = ha5Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && y95Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != ia5Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = ha5Var.i == z4 || (z4 && !(!z4 && y95Var.e()));
                            if (z5) {
                                ha5Var.i = z4;
                                ha5Var.h = true;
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
                                ia5Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (ha5Var.i == z4) {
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
            sa5Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                ha5 ha5Var2 = (ha5) arrayList.get(i5);
                if (ha5Var2.i && ha5Var2.b.j()) {
                    RectF rectF10 = ha5Var2.g;
                    sa5Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                sa5Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            ua5 ua5Var = ia5Var.d;
            sa5 sa5Var2 = ia5Var.E;
            ua5Var.getClass();
            if (sa5Var == sa5Var2) {
                to6.k("positions and output must be different arrays");
                return;
            }
            sa5Var2.b = 0;
            ta5 ta5Var = ua5Var.a;
            boolean z8 = ta5Var.b;
            float f6 = ta5Var.a;
            if (z8) {
                f6 *= cn.p;
            }
            ua5Var.c = f6;
            ta5 ta5Var2 = ua5Var.b;
            boolean z9 = ta5Var2.b;
            float f7 = ta5Var2.a;
            if (z9) {
                f7 *= cn.p;
            }
            ua5Var.d = f7;
            int i6 = sa5Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = sa5Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < sa5Var2.b) {
                    RectF c2 = sa5Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = ua5Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = ua5Var.d;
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
                            sa5Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                sa5Var2.a(f12, f11, f10, f13);
            }
            int i9 = sa5Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = sa5Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = sa5Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        sa5Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                sa5Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = ia5Var.w;
        ia5Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                ox3 ox3Var = (ox3) arrayList8.get(i13);
                if (ox3Var.e) {
                    ox3Var.e = false;
                    ia5Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        b32 b32Var = ia5Var.p;
        if (b32Var != null && (jsVar = ia5Var.q) != null) {
            jsVar.a = 0;
            y42 y42Var = b32Var.b;
            ArrayList arrayList9 = y42Var.h4;
            if (y42Var.d != null) {
                jsVar.a(y42Var.i3.a);
                int childCount = y42Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = y42Var.d.getChildAt(i14);
                    if (childAt instanceof m42) {
                        m42 m42Var = (m42) childAt;
                        jsVar.a(i14);
                        jsVar.c(m42Var);
                        if (m42Var.getVisibility() == 0 && m42Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            m42Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                jsVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            m42Var.b0(jsVar);
                        }
                    }
                }
            }
            js jsVar2 = ia5Var.q;
            boolean z10 = jsVar2.a != jsVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= jsVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) jsVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) jsVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) jsVar2.d;
            float[] fArr2 = (float[]) jsVar2.c;
            jsVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            jsVar2.c = fArr;
            jsVar2.b = jsVar2.a;
            if (z10) {
                ia5Var.i++;
            }
        }
        long j = ia5Var.t;
        long j2 = ia5Var.i;
        if (j != j2) {
            ia5Var.t = j2;
            i12 |= 8;
        }
        long j3 = ia5Var.s;
        long j4 = ia5Var.h;
        if (j3 != j4) {
            ia5Var.s = j4;
            i12 |= 2;
        }
        long j5 = ia5Var.r;
        long j6 = ia5Var.g;
        if (j5 != j6) {
            ia5Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            ea5 ea5Var = ia5Var.a;
            if (ea5Var != null) {
                ea5Var.l(i12);
            }
            Trace.endSection();
        } else if (!ia5Var.A) {
            return;
        }
        boolean a = pge.a(i12, 4);
        boolean z11 = pge.a(i12, 1) || pge.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            ha5 ha5Var3 = (ha5) arrayList.get(i17);
            boolean z12 = ha5Var3.i;
            y95 y95Var2 = ha5Var3.b;
            if (z12 && (ha5Var3.h || a || z11)) {
                ha5Var3.h = false;
                if (y95Var2.j()) {
                    y95Var2.a();
                } else {
                    y95Var2.invalidateSelf();
                    ha5Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
