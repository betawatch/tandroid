// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class so8 extends o0c {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final vsa f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final o0c[] k;
    public final Object[] l;
    public final HashMap m;

    public so8(o0c[] o0cVarArr, Object[] objArr, vsa vsaVar) {
        this.f = vsaVar;
        this.e = vsaVar.c();
        int length = o0cVarArr.length;
        this.k = o0cVarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = o0cVarArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            o0c o0cVar = o0cVarArr[i];
            this.k[i4] = o0cVar;
            this.j[i4] = i2;
            this.i[i4] = i3;
            i2 += o0cVar.o();
            i3 += this.k[i4].h();
            this.m.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.g = i2;
        this.h = i3;
    }

    @Override // o0c
    public final int a(boolean z) {
        if (this.e != 0) {
            int i = 0;
            if (z) {
                int[] iArr = this.f.b;
                i = iArr.length > 0 ? iArr[0] : -1;
            }
            while (x(i).p()) {
                i = w(i, z);
                if (i == -1) {
                }
            }
            return x(i).a(z) + v(i);
        }
        return -1;
    }

    @Override // o0c
    public final int b(Object obj) {
        int b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        if (q == -1 || (b = x(q).b(obj3)) == -1) {
            return -1;
        }
        return u(q) + b;
    }

    @Override // o0c
    public final int c(boolean z) {
        int i;
        int i2 = this.e;
        if (i2 != 0) {
            vsa vsaVar = this.f;
            if (z) {
                int[] iArr = vsaVar.b;
                i = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            while (x(i).p()) {
                i = z ? vsaVar.d(i) : i > 0 ? i - 1 : -1;
                if (i == -1) {
                }
            }
            return x(i).c(z) + v(i);
        }
        return -1;
    }

    @Override // o0c
    public final int e(int i, int i2, boolean z) {
        int s = s(i);
        int v = v(s);
        int e = x(s).e(i - v, i2 == 2 ? 0 : i2, z);
        if (e != -1) {
            return v + e;
        }
        int w = w(s, z);
        while (w != -1) {
            if (!x(w).p()) {
                return x(w).a(z) + v(w);
            }
            w = w(w, z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        int r = r(i);
        int v = v(r);
        x(r).f(i - u(r), l0cVar, z);
        l0cVar.c += v;
        if (z) {
            Object t = t(r);
            Object obj = l0cVar.b;
            obj.getClass();
            l0cVar.b = Pair.create(t, obj);
        }
        return l0cVar;
    }

    @Override // o0c
    public final l0c g(Object obj, l0c l0cVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        int v = v(q);
        x(q).g(obj3, l0cVar);
        l0cVar.c += v;
        l0cVar.b = obj;
        return l0cVar;
    }

    @Override // o0c
    public final int h() {
        return this.h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0025, code lost:
    
        if (r0 > 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0028, code lost:
    
        r0 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0028, code lost:
    
        r0 = -1;
     */
    @Override // o0c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int k(int i, int i2, boolean z) {
        int i3;
        int s = s(i);
        int v = v(s);
        int k = x(s).k(i - v, i2 == 2 ? 0 : i2, z);
        if (k != -1) {
            return v + k;
        }
        vsa vsaVar = this.f;
        if (z) {
            i3 = vsaVar.d(s);
        }
        while (i3 != -1) {
            if (!x(i3).p()) {
                return x(i3).c(z) + v(i3);
            }
            i3 = z ? vsaVar.d(i3) : i3 > 0 ? i3 - 1 : -1;
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // o0c
    public final Object l(int i) {
        int r = r(i);
        return Pair.create(t(r), x(r).l(i - u(r)));
    }

    @Override // o0c
    public final n0c m(int i, n0c n0cVar, long j) {
        int s = s(i);
        int v = v(s);
        int u = u(s);
        x(s).m(i - v, n0cVar, j);
        Object t = t(s);
        Object obj = n0c.p;
        Object obj2 = n0cVar.a;
        if (obj != obj2) {
            t = Pair.create(t, obj2);
        }
        n0cVar.a = t;
        n0cVar.m += u;
        n0cVar.n += u;
        return n0cVar;
    }

    @Override // o0c
    public final int o() {
        return this.g;
    }

    public final int q(Object obj) {
        Integer num = (Integer) this.m.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int r(int i) {
        return wkc.e(this.i, i + 1, false, false);
    }

    public final int s(int i) {
        return wkc.e(this.j, i + 1, false, false);
    }

    public final Object t(int i) {
        return this.l[i];
    }

    public final int u(int i) {
        return this.i[i];
    }

    public final int v(int i) {
        return this.j[i];
    }

    public final int w(int i, boolean z) {
        if (!z) {
            if (i < this.e - 1) {
                return i + 1;
            }
            return -1;
        }
        vsa vsaVar = this.f;
        int i2 = vsaVar.c[i] + 1;
        int[] iArr = vsaVar.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final o0c x(int i) {
        return this.k[i];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public so8(ArrayList arrayList, vsa vsaVar) {
        this(r0, r1, vsaVar);
        o0c[] o0cVarArr = new o0c[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            o0cVarArr[i2] = ((s57) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((s57) obj2).a();
            i++;
        }
    }
}
