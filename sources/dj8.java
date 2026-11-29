// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dj8 extends cvb {
    public static final /* synthetic */ int n = 0;
    public final int e;
    public final kna f;
    public final int g;
    public final int h;
    public final int[] i;
    public final int[] j;
    public final cvb[] k;
    public final Object[] l;
    public final HashMap m;

    public dj8(cvb[] cvbVarArr, Object[] objArr, kna knaVar) {
        this.f = knaVar;
        this.e = knaVar.c();
        int length = cvbVarArr.length;
        this.k = cvbVarArr;
        this.i = new int[length];
        this.j = new int[length];
        this.l = objArr;
        this.m = new HashMap();
        int length2 = cvbVarArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            cvb cvbVar = cvbVarArr[i];
            this.k[i4] = cvbVar;
            this.j[i4] = i2;
            this.i[i4] = i3;
            i2 += cvbVar.o();
            i3 += this.k[i4].h();
            this.m.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.g = i2;
        this.h = i3;
    }

    @Override // cvb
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

    @Override // cvb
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

    @Override // cvb
    public final int c(boolean z) {
        int i;
        int i2 = this.e;
        if (i2 != 0) {
            kna knaVar = this.f;
            if (z) {
                int[] iArr = knaVar.b;
                i = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            while (x(i).p()) {
                i = z ? knaVar.d(i) : i > 0 ? i - 1 : -1;
                if (i == -1) {
                }
            }
            return x(i).c(z) + v(i);
        }
        return -1;
    }

    @Override // cvb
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

    @Override // cvb
    public final zub f(int i, zub zubVar, boolean z) {
        int r = r(i);
        int v = v(r);
        x(r).f(i - u(r), zubVar, z);
        zubVar.c += v;
        if (z) {
            Object t = t(r);
            Object obj = zubVar.b;
            obj.getClass();
            zubVar.b = Pair.create(t, obj);
        }
        return zubVar;
    }

    @Override // cvb
    public final zub g(Object obj, zub zubVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int q = q(obj2);
        int v = v(q);
        x(q).g(obj3, zubVar);
        zubVar.c += v;
        zubVar.b = obj;
        return zubVar;
    }

    @Override // cvb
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
    @Override // cvb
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
        kna knaVar = this.f;
        if (z) {
            i3 = knaVar.d(s);
        }
        while (i3 != -1) {
            if (!x(i3).p()) {
                return x(i3).c(z) + v(i3);
            }
            i3 = z ? knaVar.d(i3) : i3 > 0 ? i3 - 1 : -1;
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // cvb
    public final Object l(int i) {
        int r = r(i);
        return Pair.create(t(r), x(r).l(i - u(r)));
    }

    @Override // cvb
    public final bvb m(int i, bvb bvbVar, long j) {
        int s = s(i);
        int v = v(s);
        int u = u(s);
        x(s).m(i - v, bvbVar, j);
        Object t = t(s);
        Object obj = bvb.p;
        Object obj2 = bvbVar.a;
        if (obj != obj2) {
            t = Pair.create(t, obj2);
        }
        bvbVar.a = t;
        bvbVar.m += u;
        bvbVar.n += u;
        return bvbVar;
    }

    @Override // cvb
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
        return ifc.e(this.i, i + 1, false, false);
    }

    public final int s(int i) {
        return ifc.e(this.j, i + 1, false, false);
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
        kna knaVar = this.f;
        int i2 = knaVar.c[i] + 1;
        int[] iArr = knaVar.b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final cvb x(int i) {
        return this.k[i];
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dj8(ArrayList arrayList, kna knaVar) {
        this(r0, r1, knaVar);
        cvb[] cvbVarArr = new cvb[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            cvbVarArr[i2] = ((x17) obj).b();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            objArr[i] = ((x17) obj2).a();
            i++;
        }
    }
}
