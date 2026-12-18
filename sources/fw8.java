// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fw8 extends uac {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final w1b f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final uac[] k;
    public final Object[] l;
    public final HashMap m;

    public fw8(uac[] uacVarArr, Object[] objArr, w1b w1bVar) {
        this.f = w1bVar;
        this.e = w1bVar.c();
        int length = uacVarArr.length;
        this.k = uacVarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = uacVarArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            uac uacVar = uacVarArr[i];
            this.k[i4] = uacVar;
            this.j[i4] = i2;
            this.i[i4] = i3;
            i2 += uacVar.o();
            i3 += this.k[i4].h();
            this.m.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.g = i2;
        this.h = i3;
    }

    @Override // uac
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

    @Override // uac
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

    @Override // uac
    public final int c(boolean z) {
        int i;
        int i2 = this.e;
        if (i2 != 0) {
            w1b w1bVar = this.f;
            if (z) {
                int[] iArr = w1bVar.b;
                i = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            while (x(i).p()) {
                i = z ? w1bVar.d(i) : i > 0 ? i - 1 : -1;
                if (i == -1) {
                }
            }
            return x(i).c(z) + v(i);
        }
        return -1;
    }

    @Override // uac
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

    @Override // uac
    public final rac f(int i, rac racVar, boolean z) {
        int r = r(i);
        int v = v(r);
        x(r).f(i - u(r), racVar, z);
        racVar.c += v;
        if (z) {
            Object t = t(r);
            Object obj = racVar.b;
            obj.getClass();
            racVar.b = Pair.create(t, obj);
        }
        return racVar;
    }

    @Override // uac
    public final rac g(Object obj, rac racVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        int v = v(q);
        x(q).g(obj3, racVar);
        racVar.c += v;
        racVar.b = obj;
        return racVar;
    }

    @Override // uac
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
    @Override // uac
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
        w1b w1bVar = this.f;
        if (z) {
            i3 = w1bVar.d(s);
        }
        while (i3 != -1) {
            if (!x(i3).p()) {
                return x(i3).c(z) + v(i3);
            }
            i3 = z ? w1bVar.d(i3) : i3 > 0 ? i3 - 1 : -1;
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // uac
    public final Object l(int i) {
        int r = r(i);
        return Pair.create(t(r), x(r).l(i - u(r)));
    }

    @Override // uac
    public final tac m(int i, tac tacVar, long j) {
        int s = s(i);
        int v = v(s);
        int u = u(s);
        x(s).m(i - v, tacVar, j);
        Object t = t(s);
        Object obj = tac.p;
        Object obj2 = tacVar.a;
        if (obj != obj2) {
            t = Pair.create(t, obj2);
        }
        tacVar.a = t;
        tacVar.m += u;
        tacVar.n += u;
        return tacVar;
    }

    @Override // uac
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
        return ovc.e(this.i, i + 1, false, false);
    }

    public final int s(int i) {
        return ovc.e(this.j, i + 1, false, false);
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
        w1b w1bVar = this.f;
        int i2 = w1bVar.c[i] + 1;
        int[] iArr = w1bVar.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final uac x(int i) {
        return this.k[i];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fw8(ArrayList arrayList, w1b w1bVar) {
        this(r0, r1, w1bVar);
        uac[] uacVarArr = new uac[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            uacVarArr[i2] = ((xb7) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((xb7) obj2).a();
            i++;
        }
    }
}
