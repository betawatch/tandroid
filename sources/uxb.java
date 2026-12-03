// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uxb extends wxb {
    public final te9 e;
    public final te9 f;
    public final int[] g;
    public final int[] h;
    public final os5 i;

    public uxb(te9 te9Var, te9 te9Var2, int[] iArr) {
        int i;
        int i2;
        te9 te9Var3 = te9Var;
        int i3 = te9Var3.d;
        int i4 = te9Var3.d;
        int i5 = 1;
        v2f.f(i3 == iArr.length);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        hs5 p = ks5.p();
        int i7 = 0;
        while (i7 < i4) {
            vxb vxbVar = (vxb) te9Var3.get(i7);
            if (i4 <= i5 || !Objects.equals(vxbVar.a, vxb.p)) {
                i = i7;
                i2 = i4;
            } else {
                vxb vxbVar2 = new vxb();
                i = i7;
                i2 = i4;
                vxbVar2.b(new Object(), vxbVar.b, vxbVar.c, vxbVar.d, vxbVar.e, vxbVar.f, vxbVar.g, vxbVar.h, vxbVar.i, vxbVar.k, vxbVar.l, vxbVar.m, vxbVar.n, vxbVar.o);
                vxbVar2.j = vxbVar.j;
                vxbVar = vxbVar2;
            }
            p.c(vxbVar);
            i7 = i + 1;
            te9Var3 = te9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        hs5 p2 = ks5.p();
        HashMap hashMap = new HashMap(tze.a(te9Var2.d));
        for (int i8 = 0; i8 < te9Var2.d; i8++) {
            txb txbVar = (txb) te9Var2.get(i8);
            if (txbVar.b == null) {
                txb txbVar2 = new txb();
                Object obj = txbVar.a;
                Object obj2 = new Object();
                int i9 = txbVar.c;
                long j = txbVar.d;
                long j2 = txbVar.e;
                ea eaVar = ea.c;
                txbVar2.h(obj, obj2, i9, j, j2, txbVar.f);
                txbVar = txbVar2;
            }
            p2.c(txbVar);
            Object obj3 = txbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = os5.b(hashMap);
    }

    @Override // wxb
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // wxb
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // wxb
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        te9 te9Var = this.e;
        if (!z) {
            return te9Var.d - 1;
        }
        return this.g[te9Var.d - 1];
    }

    @Override // wxb
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.g[this.h[i] + 1];
    }

    @Override // wxb
    public final txb f(int i, txb txbVar, boolean z) {
        txb txbVar2 = (txb) this.f.get(i);
        Object obj = txbVar2.a;
        Object obj2 = txbVar2.b;
        int i2 = txbVar2.c;
        long j = txbVar2.d;
        long j2 = txbVar2.e;
        ea eaVar = ea.c;
        txbVar.h(obj, obj2, i2, j, j2, txbVar2.f);
        return txbVar;
    }

    @Override // wxb
    public final int h() {
        return this.f.d;
    }

    @Override // wxb
    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.g[this.h[i] - 1];
    }

    @Override // wxb
    public final Object l(int i) {
        Object obj = ((txb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override // wxb
    public final vxb m(int i, vxb vxbVar, long j) {
        vxb vxbVar2 = (vxb) this.e.get(i);
        vxbVar.b(vxbVar2.a, vxbVar2.b, vxbVar2.c, vxbVar2.d, vxbVar2.e, vxbVar2.f, vxbVar2.g, vxbVar2.h, vxbVar2.i, vxbVar2.k, vxbVar2.l, vxbVar2.m, vxbVar2.n, vxbVar2.o);
        vxbVar.j = vxbVar2.j;
        return vxbVar;
    }

    @Override // wxb
    public final int o() {
        return this.e.d;
    }
}
