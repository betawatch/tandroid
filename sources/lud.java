// default package

import j$.util.Objects;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lud extends nud {
    public final up9 e;
    public final up9 f;
    public final int[] g;
    public final int[] h;
    public final v06 i;

    public lud(up9 up9Var, up9 up9Var2, int[] iArr) {
        int i;
        int i2;
        up9 up9Var3 = up9Var;
        int i3 = up9Var3.d;
        int i4 = up9Var3.d;
        int i5 = 1;
        v2h.f(i3 == iArr.length);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        p06 p = r06.p();
        int i7 = 0;
        while (i7 < i4) {
            mud mudVar = (mud) up9Var3.get(i7);
            if (i4 <= i5 || !Objects.equals(mudVar.a, mud.p)) {
                i = i7;
                i2 = i4;
            } else {
                mud mudVar2 = new mud();
                i = i7;
                i2 = i4;
                mudVar2.b(new Object(), mudVar.b, mudVar.c, mudVar.d, mudVar.e, mudVar.f, mudVar.g, mudVar.h, mudVar.i, mudVar.k, mudVar.l, mudVar.m, mudVar.n, mudVar.o);
                mudVar2.j = mudVar.j;
                mudVar = mudVar2;
            }
            p.c(mudVar);
            i7 = i + 1;
            up9Var3 = up9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        p06 p2 = r06.p();
        HashMap hashMap = new HashMap(dzg.a(up9Var2.d));
        for (int i8 = 0; i8 < up9Var2.d; i8++) {
            kud kudVar = (kud) up9Var2.get(i8);
            if (kudVar.b == null) {
                kud kudVar2 = new kud();
                Object obj = kudVar.a;
                Object obj2 = new Object();
                int i9 = kudVar.c;
                long j = kudVar.d;
                long j2 = kudVar.e;
                ha haVar = ha.c;
                kudVar2.h(obj, obj2, i9, j, j2, kudVar.f);
                kudVar = kudVar2;
            }
            p2.c(kudVar);
            Object obj3 = kudVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = v06.b(hashMap);
    }

    @Override // nud
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // nud
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // nud
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        up9 up9Var = this.e;
        if (!z) {
            return up9Var.d - 1;
        }
        return this.g[up9Var.d - 1];
    }

    @Override // nud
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

    @Override // nud
    public final kud f(int i, kud kudVar, boolean z) {
        kud kudVar2 = (kud) this.f.get(i);
        Object obj = kudVar2.a;
        Object obj2 = kudVar2.b;
        int i2 = kudVar2.c;
        long j = kudVar2.d;
        long j2 = kudVar2.e;
        ha haVar = ha.c;
        kudVar.h(obj, obj2, i2, j, j2, kudVar2.f);
        return kudVar;
    }

    @Override // nud
    public final int h() {
        return this.f.d;
    }

    @Override // nud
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

    @Override // nud
    public final Object l(int i) {
        Object obj = ((kud) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override // nud
    public final mud m(int i, mud mudVar, long j) {
        mud mudVar2 = (mud) this.e.get(i);
        mudVar.b(mudVar2.a, mudVar2.b, mudVar2.c, mudVar2.d, mudVar2.e, mudVar2.f, mudVar2.g, mudVar2.h, mudVar2.i, mudVar2.k, mudVar2.l, mudVar2.m, mudVar2.n, mudVar2.o);
        mudVar.j = mudVar2.j;
        return mudVar;
    }

    @Override // nud
    public final int o() {
        return this.e.d;
    }
}
