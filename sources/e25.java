// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class e25 {
    public final /* synthetic */ n25 a;

    public e25(n25 n25Var) {
        this.a = n25Var;
    }

    public final void a() {
        int i;
        n25 n25Var = this.a;
        ArrayList arrayList = n25Var.c;
        ArrayList arrayList2 = n25Var.G;
        long j = n25Var.v;
        long j2 = n25.I;
        if (j != j2) {
            n25Var.v = j2;
            n25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = lvb.Em + jwb.b;
        if (n25Var.u != j3) {
            n25Var.u = j3;
            i |= 16;
        }
        Iterator it = n25Var.n.iterator();
        while (it.hasNext()) {
            if (((td9) it.next()).d0()) {
                n25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (q1e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                l25 l25Var = (l25) arrayList2.get(i2);
                l25Var.a.a(l25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            m25 m25Var = (m25) arrayList.get(i3);
            if (q1e.a(i, 32)) {
                c25 c25Var = m25Var.b;
                e35 e35Var = n25.H;
                if (!Objects.equals(c25Var.b, e35Var)) {
                    c25Var.b = e35Var;
                    c25Var.g(e35Var);
                }
            }
            if (q1e.a(i, 16)) {
                m25Var.b.updateColors();
            }
            m25Var.b.invalidateSelf();
            m25Var.a.invalidate();
            m25Var.h = true;
        }
        n25Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        vq vqVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        n25 n25Var = this.a;
        ArrayList arrayList2 = n25Var.o;
        Trace.beginSection("G.CheckPositions");
        n25Var.A = false;
        RectF rectF = n25Var.e;
        Rect rect2 = n25Var.z;
        Rect rect3 = n25Var.y;
        x25 x25Var = n25Var.D;
        ArrayList arrayList3 = n25Var.c;
        RectF rectF2 = n25Var.x;
        int width = n25Var.m.getWidth();
        int height = n25Var.m.getHeight();
        if (n25Var.B == width && n25Var.C == height) {
            z = false;
        } else {
            n25Var.B = width;
            n25Var.C = height;
            z = true;
        }
        if (n25Var.f) {
            n25Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            m25 m25Var = (m25) arrayList3.get(i2);
            View view = m25Var.a;
            RectF rectF3 = m25Var.g;
            boolean z6 = z;
            RectF rectF4 = m25Var.f;
            int i3 = size;
            RectF rectF5 = m25Var.d;
            int i4 = i2;
            RectF rectF6 = m25Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = m25Var.e;
            RectF rectF8 = rectF;
            c25 c25Var = m25Var.b;
            ArrayList arrayList5 = arrayList3;
            if (pqc.c(view, n25Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    m25Var.h = true;
                    c25Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                c25Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    m25Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    m25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-c25Var.c(), -c25Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    m25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = c25Var.a;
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
                rectF2.inset(-c25Var.c(), -c25Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = m25Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && c25Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != n25Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = m25Var.i == z4 || (z4 && !(!z4 && c25Var.e()));
                            if (z5) {
                                m25Var.i = z4;
                                m25Var.h = true;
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
                                n25Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (m25Var.i == z4) {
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
            x25Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                m25 m25Var2 = (m25) arrayList.get(i5);
                if (m25Var2.i && m25Var2.b.j()) {
                    RectF rectF10 = m25Var2.g;
                    x25Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                x25Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            z25 z25Var = n25Var.d;
            x25 x25Var2 = n25Var.E;
            z25Var.getClass();
            if (x25Var == x25Var2) {
                zf6.i("positions and output must be different arrays");
                return;
            }
            x25Var2.b = 0;
            y25 y25Var = z25Var.a;
            boolean z8 = y25Var.b;
            float f6 = y25Var.a;
            if (z8) {
                f6 *= pl.p;
            }
            z25Var.c = f6;
            y25 y25Var2 = z25Var.b;
            boolean z9 = y25Var2.b;
            float f7 = y25Var2.a;
            if (z9) {
                f7 *= pl.p;
            }
            z25Var.d = f7;
            int i6 = x25Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = x25Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < x25Var2.b) {
                    RectF c2 = x25Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = z25Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = z25Var.d;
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
                            x25Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                x25Var2.a(f12, f11, f10, f13);
            }
            int i9 = x25Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = x25Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = x25Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        x25Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                x25Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = n25Var.w;
        n25Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                ws3 ws3Var = (ws3) arrayList8.get(i13);
                if (ws3Var.e) {
                    ws3Var.e = false;
                    n25Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        y02 y02Var = n25Var.p;
        if (y02Var != null && (vqVar = n25Var.q) != null) {
            vqVar.a = 0;
            w22 w22Var = y02Var.b;
            ArrayList arrayList9 = w22Var.e4;
            if (w22Var.d != null) {
                vqVar.a(w22Var.f3.a);
                int childCount = w22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = w22Var.d.getChildAt(i14);
                    if (childAt instanceof k22) {
                        k22 k22Var = (k22) childAt;
                        vqVar.a(i14);
                        vqVar.c(k22Var);
                        if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            k22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                vqVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            k22Var.b0(vqVar);
                        }
                    }
                }
            }
            vq vqVar2 = n25Var.q;
            boolean z10 = vqVar2.a != vqVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= vqVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) vqVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) vqVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) vqVar2.d;
            float[] fArr2 = (float[]) vqVar2.c;
            vqVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            vqVar2.c = fArr;
            vqVar2.b = vqVar2.a;
            if (z10) {
                n25Var.i++;
            }
        }
        long j = n25Var.t;
        long j2 = n25Var.i;
        if (j != j2) {
            n25Var.t = j2;
            i12 |= 8;
        }
        long j3 = n25Var.s;
        long j4 = n25Var.h;
        if (j3 != j4) {
            n25Var.s = j4;
            i12 |= 2;
        }
        long j5 = n25Var.r;
        long j6 = n25Var.g;
        if (j5 != j6) {
            n25Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            j25 j25Var = n25Var.a;
            if (j25Var != null) {
                j25Var.o(i12);
            }
            Trace.endSection();
        } else if (!n25Var.A) {
            return;
        }
        boolean a = q1e.a(i12, 4);
        boolean z11 = q1e.a(i12, 1) || q1e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            m25 m25Var3 = (m25) arrayList.get(i17);
            boolean z12 = m25Var3.i;
            c25 c25Var2 = m25Var3.b;
            if (z12 && (m25Var3.h || a || z11)) {
                m25Var3.h = false;
                if (c25Var2.j()) {
                    c25Var2.a();
                } else {
                    c25Var2.invalidateSelf();
                    m25Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
