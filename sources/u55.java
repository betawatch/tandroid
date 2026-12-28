// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class u55 {
    public final /* synthetic */ c65 a;

    public u55(c65 c65Var) {
        this.a = c65Var;
    }

    public final void a() {
        int i;
        c65 c65Var = this.a;
        ArrayList arrayList = c65Var.c;
        ArrayList arrayList2 = c65Var.G;
        long j = c65Var.v;
        long j2 = c65.I;
        if (j != j2) {
            c65Var.v = j2;
            c65Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = aje.wm + cke.b;
        if (c65Var.u != j3) {
            c65Var.u = j3;
            i |= 16;
        }
        Iterator it = c65Var.n.iterator();
        while (it.hasNext()) {
            if (((kf9) it.next()).f0()) {
                c65Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (esg.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                a65 a65Var = (a65) arrayList2.get(i2);
                a65Var.a.a(a65Var.b.k());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            b65 b65Var = (b65) arrayList.get(i3);
            if (esg.a(i, 32)) {
                s55 s55Var = b65Var.b;
                t65 t65Var = c65.H;
                if (!Objects.equals(s55Var.b, t65Var)) {
                    s55Var.b = t65Var;
                    s55Var.g(t65Var);
                }
            }
            if (esg.a(i, 16)) {
                b65Var.b.updateColors();
            }
            b65Var.b.invalidateSelf();
            b65Var.a.invalidate();
            b65Var.h = true;
        }
        c65Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        ur urVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        c65 c65Var = this.a;
        ArrayList arrayList2 = c65Var.o;
        Trace.beginSection("G.CheckPositions");
        c65Var.A = false;
        RectF rectF = c65Var.e;
        Rect rect2 = c65Var.z;
        Rect rect3 = c65Var.y;
        m65 m65Var = c65Var.D;
        ArrayList arrayList3 = c65Var.c;
        RectF rectF2 = c65Var.x;
        int width = c65Var.m.getWidth();
        int height = c65Var.m.getHeight();
        if (c65Var.B == width && c65Var.C == height) {
            z = false;
        } else {
            c65Var.B = width;
            c65Var.C = height;
            z = true;
        }
        if (c65Var.f) {
            c65Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            b65 b65Var = (b65) arrayList3.get(i2);
            View view = b65Var.a;
            RectF rectF3 = b65Var.g;
            boolean z6 = z;
            RectF rectF4 = b65Var.f;
            int i3 = size;
            RectF rectF5 = b65Var.d;
            int i4 = i2;
            RectF rectF6 = b65Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = b65Var.e;
            RectF rectF8 = rectF;
            s55 s55Var = b65Var.b;
            ArrayList arrayList5 = arrayList3;
            if (wff.c(view, c65Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    b65Var.h = true;
                    s55Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                s55Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    b65Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    b65Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-s55Var.c(), -s55Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    b65Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = s55Var.a;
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
                rectF2.inset(-s55Var.c(), -s55Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = b65Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && s55Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != c65Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = b65Var.i == z4 || (z4 && !(!z4 && s55Var.e()));
                            if (z5) {
                                b65Var.i = z4;
                                b65Var.h = true;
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
                                c65Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (b65Var.i == z4) {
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
            m65Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                b65 b65Var2 = (b65) arrayList.get(i5);
                if (b65Var2.i && b65Var2.b.j()) {
                    RectF rectF10 = b65Var2.g;
                    m65Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                m65Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            o65 o65Var = c65Var.d;
            m65 m65Var2 = c65Var.E;
            o65Var.getClass();
            if (m65Var == m65Var2) {
                ji6.l("positions and output must be different arrays");
                return;
            }
            m65Var2.b = 0;
            n65 n65Var = o65Var.a;
            boolean z8 = n65Var.b;
            float f6 = n65Var.a;
            if (z8) {
                f6 *= nm.p;
            }
            o65Var.c = f6;
            n65 n65Var2 = o65Var.b;
            boolean z9 = n65Var2.b;
            float f7 = n65Var2.a;
            if (z9) {
                f7 *= nm.p;
            }
            o65Var.d = f7;
            int i6 = m65Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = m65Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < m65Var2.b) {
                    RectF c2 = m65Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = o65Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = o65Var.d;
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
                            m65Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                m65Var2.a(f12, f11, f10, f13);
            }
            int i9 = m65Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = m65Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = m65Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        m65Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                m65Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = c65Var.w;
        c65Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                iu3 iu3Var = (iu3) arrayList8.get(i13);
                if (iu3Var.e) {
                    iu3Var.e = false;
                    c65Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        b12 b12Var = c65Var.p;
        if (b12Var != null && (urVar = c65Var.q) != null) {
            urVar.a = 0;
            v22 v22Var = b12Var.b;
            ArrayList arrayList9 = v22Var.h4;
            if (v22Var.d != null) {
                urVar.a(v22Var.i3.a);
                int childCount = v22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = v22Var.d.getChildAt(i14);
                    if (childAt instanceof j22) {
                        j22 j22Var = (j22) childAt;
                        urVar.a(i14);
                        urVar.c(j22Var);
                        if (j22Var.getVisibility() == 0 && j22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            j22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                urVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            j22Var.c0(urVar);
                        }
                    }
                }
            }
            ur urVar2 = c65Var.q;
            boolean z10 = urVar2.a != urVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= urVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) urVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) urVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) urVar2.d;
            float[] fArr2 = (float[]) urVar2.c;
            urVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            urVar2.c = fArr;
            urVar2.b = urVar2.a;
            if (z10) {
                c65Var.i++;
            }
        }
        long j = c65Var.t;
        long j2 = c65Var.i;
        if (j != j2) {
            c65Var.t = j2;
            i12 |= 8;
        }
        long j3 = c65Var.s;
        long j4 = c65Var.h;
        if (j3 != j4) {
            c65Var.s = j4;
            i12 |= 2;
        }
        long j5 = c65Var.r;
        long j6 = c65Var.g;
        if (j5 != j6) {
            c65Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            y55 y55Var = c65Var.a;
            if (y55Var != null) {
                y55Var.q(i12);
            }
            Trace.endSection();
        } else if (!c65Var.A) {
            return;
        }
        boolean a = esg.a(i12, 4);
        boolean z11 = esg.a(i12, 1) || esg.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            b65 b65Var3 = (b65) arrayList.get(i17);
            boolean z12 = b65Var3.i;
            s55 s55Var2 = b65Var3.b;
            if (z12 && (b65Var3.h || a || z11)) {
                b65Var3.h = false;
                if (s55Var2.j()) {
                    s55Var2.a();
                } else {
                    s55Var2.invalidateSelf();
                    b65Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
