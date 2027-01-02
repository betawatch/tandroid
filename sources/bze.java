// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bze extends dze {
    public final da9 e;
    public final da9 f;
    public final int[] g;
    public final int[] h;
    public final bq5 i;

    public bze(da9 da9Var, da9 da9Var2, int[] iArr) {
        int i;
        int i2;
        da9 da9Var3 = da9Var;
        int i3 = da9Var3.d;
        int i4 = da9Var3.d;
        int i5 = 1;
        d7i.f(i3 == iArr.length);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        vp5 p = xp5.p();
        int i7 = 0;
        while (i7 < i4) {
            cze czeVar = (cze) da9Var3.get(i7);
            if (i4 <= i5 || !Objects.equals(czeVar.a, cze.p)) {
                i = i7;
                i2 = i4;
            } else {
                cze czeVar2 = new cze();
                i = i7;
                i2 = i4;
                czeVar2.b(new Object(), czeVar.b, czeVar.c, czeVar.d, czeVar.e, czeVar.f, czeVar.g, czeVar.h, czeVar.i, czeVar.k, czeVar.l, czeVar.m, czeVar.n, czeVar.o);
                czeVar2.j = czeVar.j;
                czeVar = czeVar2;
            }
            p.c(czeVar);
            i7 = i + 1;
            da9Var3 = da9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        vp5 p2 = xp5.p();
        HashMap hashMap = new HashMap(i3i.a(da9Var2.d));
        for (int i8 = 0; i8 < da9Var2.d; i8++) {
            aze azeVar = (aze) da9Var2.get(i8);
            if (azeVar.b == null) {
                aze azeVar2 = new aze();
                Object obj = azeVar.a;
                Object obj2 = new Object();
                int i9 = azeVar.c;
                long j = azeVar.d;
                long j2 = azeVar.e;
                ha haVar = ha.c;
                azeVar2.h(obj, obj2, i9, j, j2, azeVar.f);
                azeVar = azeVar2;
            }
            p2.c(azeVar);
            Object obj3 = azeVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = bq5.b(hashMap);
    }

    @Override // dze
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // dze
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // dze
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        da9 da9Var = this.e;
        if (!z) {
            return da9Var.d - 1;
        }
        return this.g[da9Var.d - 1];
    }

    @Override // dze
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

    @Override // dze
    public final aze f(int i, aze azeVar, boolean z) {
        aze azeVar2 = (aze) this.f.get(i);
        Object obj = azeVar2.a;
        Object obj2 = azeVar2.b;
        int i2 = azeVar2.c;
        long j = azeVar2.d;
        long j2 = azeVar2.e;
        ha haVar = ha.c;
        azeVar.h(obj, obj2, i2, j, j2, azeVar2.f);
        return azeVar;
    }

    @Override // dze
    public final int h() {
        return this.f.d;
    }

    @Override // dze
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

    @Override // dze
    public final Object l(int i) {
        Object obj = ((aze) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override // dze
    public final cze m(int i, cze czeVar, long j) {
        cze czeVar2 = (cze) this.e.get(i);
        czeVar.b(czeVar2.a, czeVar2.b, czeVar2.c, czeVar2.d, czeVar2.e, czeVar2.f, czeVar2.g, czeVar2.h, czeVar2.i, czeVar2.k, czeVar2.l, czeVar2.m, czeVar2.n, czeVar2.o);
        czeVar.j = czeVar2.j;
        return czeVar;
    }

    @Override // dze
    public final int o() {
        return this.e.d;
    }
}
