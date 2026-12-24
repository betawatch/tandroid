// default package

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a3c {
    public final boolean a;
    public xh8 d;
    public xh8 f;
    public xh8 h;
    public int[] j;
    public int[] l;
    public y2c[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final /* synthetic */ k3c x;
    public int b = TLObject.FLAG_31;
    public int c = TLObject.FLAG_31;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final g3c v = new g3c(0);
    public final g3c w = new g3c(-100000);

    public a3c(k3c k3cVar, boolean z) {
        this.x = k3cVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, e3c e3cVar, g3c g3cVar, boolean z) {
        if (e3cVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((y2c) obj).a.equals(e3cVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new y2c(e3cVar, g3cVar));
        }
    }

    public static boolean m(int[] iArr, y2c y2cVar) {
        if (!y2cVar.c) {
            return false;
        }
        e3c e3cVar = y2cVar.a;
        int i = e3cVar.a;
        int i2 = e3cVar.b;
        int i3 = iArr[i] + y2cVar.b.a;
        if (i3 <= iArr[i2]) {
            return false;
        }
        iArr[i2] = i3;
        return true;
    }

    public final void a(xh8 xh8Var, boolean z) {
        for (g3c g3cVar : (g3c[]) ((Object[]) xh8Var.d)) {
            g3cVar.a = TLObject.FLAG_31;
        }
        b3c[] b3cVarArr = (b3c[]) ((Object[]) f().d);
        for (int i = 0; i < b3cVarArr.length; i++) {
            int d = b3cVarArr[i].d(z);
            g3c g3cVar2 = (g3c) ((Object[]) xh8Var.d)[((int[]) xh8Var.b)[i]];
            int i2 = g3cVar2.a;
            if (!z) {
                d = -d;
            }
            g3cVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr = z ? this.j : this.l;
        k3c k3cVar = this.x;
        int childCount = k3cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            d3c e = k3cVar.e(i);
            f3c f3cVar = e.a;
            boolean z2 = this.a;
            e3c e3cVar = (z2 ? f3cVar.b : f3cVar.a).b;
            int i2 = z ? e3cVar.a : e3cVar.b;
            iArr[i2] = Math.max(iArr[i2], k3cVar.g(e, z2, z));
        }
    }

    public final xh8 c(boolean z) {
        e3c e3cVar;
        z2c z2cVar = new z2c(e3c.class, g3c.class);
        h3c[] h3cVarArr = (h3c[]) ((Object[]) f().c);
        int length = h3cVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                e3cVar = h3cVarArr[i].b;
            } else {
                e3c e3cVar2 = h3cVarArr[i].b;
                e3cVar = new e3c(e3cVar2.b, e3cVar2.a);
            }
            g3c g3cVar = new g3c();
            g3cVar.a = TLObject.FLAG_31;
            z2cVar.add(Pair.create(e3cVar, g3cVar));
        }
        return z2cVar.c();
    }

    public final y2c[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            xh8 xh8Var = this.f;
            if (xh8Var == null) {
                xh8Var = c(true);
                this.f = xh8Var;
            }
            if (!this.g) {
                a(xh8Var, true);
                this.g = true;
            }
            xh8 xh8Var2 = this.f;
            int i = 0;
            while (true) {
                e3c[] e3cVarArr = (e3c[]) ((Object[]) xh8Var2.c);
                if (i >= e3cVarArr.length) {
                    break;
                }
                j(arrayList, e3cVarArr[i], ((g3c[]) ((Object[]) xh8Var2.d))[i], false);
                i++;
            }
            xh8 xh8Var3 = this.h;
            if (xh8Var3 == null) {
                xh8Var3 = c(false);
                this.h = xh8Var3;
            }
            if (!this.i) {
                a(xh8Var3, false);
                this.i = true;
            }
            xh8 xh8Var4 = this.h;
            int i2 = 0;
            while (true) {
                e3c[] e3cVarArr2 = (e3c[]) ((Object[]) xh8Var4.c);
                if (i2 >= e3cVarArr2.length) {
                    break;
                }
                j(arrayList2, e3cVarArr2[i2], ((g3c[]) ((Object[]) xh8Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new e3c(i3, i4), new g3c(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new e3c(0, e), this.v, false);
            j(arrayList2, new e3c(e, 0), this.w, false);
            y2c[] q = q(arrayList);
            y2c[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(y2c[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (y2c[]) objArr;
        }
        if (!this.o) {
            xh8 xh8Var5 = this.f;
            if (xh8Var5 == null) {
                xh8Var5 = c(true);
                this.f = xh8Var5;
            }
            if (!this.g) {
                a(xh8Var5, true);
                this.g = true;
            }
            xh8 xh8Var6 = this.h;
            if (xh8Var6 == null) {
                xh8Var6 = c(false);
                this.h = xh8Var6;
            }
            if (!this.i) {
                a(xh8Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        k3c.h("Table grid count out of bounds");
        throw null;
    }

    public final xh8 f() {
        h3c h3cVar;
        int i;
        Object x2cVar;
        xh8 xh8Var = this.d;
        boolean z = this.a;
        k3c k3cVar = this.x;
        if (xh8Var == null) {
            z2c z2cVar = new z2c(h3c.class, b3c.class);
            int childCount = k3cVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                f3c f3cVar = k3cVar.e(i2).a;
                h3c h3cVar2 = z ? f3cVar.b : f3cVar.a;
                h3c h3cVar3 = h3c.e;
                switch (h3cVar2.a(z).a) {
                    case 3:
                        x2cVar = new x2c();
                        break;
                    default:
                        x2cVar = new b3c();
                        break;
                }
                z2cVar.add(Pair.create(h3cVar2, x2cVar));
            }
            xh8Var = z2cVar.c();
            this.d = xh8Var;
        }
        if (!this.e) {
            for (b3c b3cVar : (b3c[]) ((Object[]) xh8Var.d)) {
                b3cVar.c();
            }
            int childCount2 = k3cVar.getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                d3c e = k3cVar.e(i3);
                f3c f3cVar2 = e.a;
                if (z) {
                    h3cVar = f3cVar2.b;
                    i = e.k;
                } else {
                    h3cVar = f3cVar2.a;
                    i = e.l;
                }
                int f = k3cVar.f(e, z, false) + k3cVar.f(e, z, true) + i;
                float f2 = h3cVar.d;
                int i4 = f + (f2 == 0.0f ? 0 : this.t[i3]);
                xh8 xh8Var2 = this.d;
                b3c b3cVar2 = (b3c) ((Object[]) xh8Var2.d)[((int[]) xh8Var2.b)[i3]];
                b3cVar2.c &= (h3cVar.c == k3c.a0 && f2 == 0.0f) ? 0 : 2;
                int a = h3cVar.a(z).a(e, i4);
                b3cVar2.b(a, i4 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        boolean z;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            k3c k3cVar = this.x;
            if (!z2) {
                int childCount = k3cVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        z = false;
                        break;
                    }
                    f3c f3cVar = k3cVar.e(i).a;
                    if ((z3 ? f3cVar.b : f3cVar.a).d != 0.0f) {
                        z = true;
                        break;
                    }
                    i++;
                }
                this.r = z;
                this.s = true;
            }
            if (this.r) {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[k3cVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (k3cVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = k3cVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        f3c f3cVar2 = k3cVar.e(i2).a;
                        f += (z3 ? f3cVar2.b : f3cVar2.a).d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            } else {
                p(d(), iArr, true);
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        int i = this.c;
        int i2 = TLObject.FLAG_31;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        k3c k3cVar = this.x;
        int childCount = k3cVar.getChildCount();
        int i3 = -1;
        for (int i4 = 0; i4 < childCount; i4++) {
            f3c f3cVar = k3cVar.e(i4).a;
            e3c e3cVar = (this.a ? f3cVar.b : f3cVar.a).b;
            i3 = Math.max(Math.max(Math.max(i3, e3cVar.a), e3cVar.b), e3cVar.a());
        }
        if (i3 != -1) {
            i2 = i3;
        }
        int max = Math.max(0, i2);
        this.c = max;
        return max;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        g3c g3cVar = this.w;
        g3c g3cVar2 = this.v;
        if (mode == Integer.MIN_VALUE) {
            g3cVar2.a = 0;
            g3cVar.a = -size;
            this.q = false;
            return g()[e()];
        }
        if (mode == 0) {
            g3cVar2.a = 0;
            g3cVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        if (mode != 1073741824) {
            return 0;
        }
        g3cVar2.a = size;
        g3cVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = TLObject.FLAG_31;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        if (i == Integer.MIN_VALUE || i >= h()) {
            this.b = i;
        } else {
            k3c.h((this.a ? "column" : "row").concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
    }

    public final void o(float f, int i) {
        Arrays.fill(this.t, 0);
        k3c k3cVar = this.x;
        int childCount = k3cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            f3c f3cVar = k3cVar.e(i2).a;
            float f2 = (this.a ? f3cVar.b : f3cVar.a).d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(y2c[] y2cVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < y2cVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (y2c y2cVar : y2cVarArr) {
                    z2 |= m(iArr, y2cVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[y2cVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = y2cVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, y2cVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= y2cVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    y2c y2cVar2 = y2cVarArr[i5];
                    e3c e3cVar = y2cVar2.a;
                    if (e3cVar.a >= e3cVar.b) {
                        y2cVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final y2c[] q(ArrayList arrayList) {
        dy6 dy6Var = new dy6(this, (y2c[]) arrayList.toArray(new y2c[0]));
        int length = ((y2c[][]) dy6Var.d).length;
        for (int i = 0; i < length; i++) {
            dy6Var.B(i);
        }
        return (y2c[]) dy6Var.c;
    }
}
