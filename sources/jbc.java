// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jbc extends lbc {
    public final zp9 e;
    public final zp9 f;
    public final int[] g;
    public final int[] h;
    public final b16 i;

    public jbc(zp9 zp9Var, zp9 zp9Var2, int[] iArr) {
        int i;
        int i2;
        zp9 zp9Var3 = zp9Var;
        int i3 = zp9Var3.d;
        int i4 = zp9Var3.d;
        int i5 = 1;
        tjf.f(i3 == iArr.length);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        v06 p = x06.p();
        int i7 = 0;
        while (i7 < i4) {
            kbc kbcVar = (kbc) zp9Var3.get(i7);
            if (i4 <= i5 || !Objects.equals(kbcVar.a, kbc.p)) {
                i = i7;
                i2 = i4;
            } else {
                kbc kbcVar2 = new kbc();
                i = i7;
                i2 = i4;
                kbcVar2.b(new Object(), kbcVar.b, kbcVar.c, kbcVar.d, kbcVar.e, kbcVar.f, kbcVar.g, kbcVar.h, kbcVar.i, kbcVar.k, kbcVar.l, kbcVar.m, kbcVar.n, kbcVar.o);
                kbcVar2.j = kbcVar.j;
                kbcVar = kbcVar2;
            }
            p.c(kbcVar);
            i7 = i + 1;
            zp9Var3 = zp9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        v06 p2 = x06.p();
        HashMap hashMap = new HashMap(cgf.a(zp9Var2.d));
        for (int i8 = 0; i8 < zp9Var2.d; i8++) {
            ibc ibcVar = (ibc) zp9Var2.get(i8);
            if (ibcVar.b == null) {
                ibc ibcVar2 = new ibc();
                Object obj = ibcVar.a;
                Object obj2 = new Object();
                int i9 = ibcVar.c;
                long j = ibcVar.d;
                long j2 = ibcVar.e;
                ha haVar = ha.c;
                ibcVar2.h(obj, obj2, i9, j, j2, ibcVar.f);
                ibcVar = ibcVar2;
            }
            p2.c(ibcVar);
            Object obj3 = ibcVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = b16.b(hashMap);
    }

    @Override // lbc
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // lbc
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // lbc
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        zp9 zp9Var = this.e;
        if (!z) {
            return zp9Var.d - 1;
        }
        return this.g[zp9Var.d - 1];
    }

    @Override // lbc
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

    @Override // lbc
    public final ibc f(int i, ibc ibcVar, boolean z) {
        ibc ibcVar2 = (ibc) this.f.get(i);
        Object obj = ibcVar2.a;
        Object obj2 = ibcVar2.b;
        int i2 = ibcVar2.c;
        long j = ibcVar2.d;
        long j2 = ibcVar2.e;
        ha haVar = ha.c;
        ibcVar.h(obj, obj2, i2, j, j2, ibcVar2.f);
        return ibcVar;
    }

    @Override // lbc
    public final int h() {
        return this.f.d;
    }

    @Override // lbc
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

    @Override // lbc
    public final Object l(int i) {
        Object obj = ((ibc) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override // lbc
    public final kbc m(int i, kbc kbcVar, long j) {
        kbc kbcVar2 = (kbc) this.e.get(i);
        kbcVar.b(kbcVar2.a, kbcVar2.b, kbcVar2.c, kbcVar2.d, kbcVar2.e, kbcVar2.f, kbcVar2.g, kbcVar2.h, kbcVar2.i, kbcVar2.k, kbcVar2.l, kbcVar2.m, kbcVar2.n, kbcVar2.o);
        kbcVar.j = kbcVar2.j;
        return kbcVar;
    }

    @Override // lbc
    public final int o() {
        return this.e.d;
    }
}
