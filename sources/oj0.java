// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class oj0 implements ge4 {
    public static final wa g = new wa(7);
    public final v5e a;
    public final int b;
    public final int[] c;
    public final cx4[] d;
    public final long[] e;
    public int f;

    public oj0(int i, v5e v5eVar, int[] iArr) {
        cx4[] cx4VarArr;
        int i2 = 0;
        i4h.q(iArr.length > 0);
        v5eVar.getClass();
        this.a = v5eVar;
        int length = iArr.length;
        this.b = length;
        this.d = new cx4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            cx4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            cx4VarArr[i3] = v5eVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(cx4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = v5eVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // ge4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // ge4
    public final v5e c() {
        return this.a;
    }

    @Override // ge4
    public final int e(cx4 cx4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == cx4Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            oj0 oj0Var = (oj0) obj;
            if (this.a.equals(oj0Var.a) && Arrays.equals(this.c, oj0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ge4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // ge4
    public final boolean g(long j, yl2 yl2Var, List list) {
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = hashCode;
        return hashCode;
    }

    @Override // ge4
    public final cx4 i(int i) {
        return this.d[i];
    }

    @Override // ge4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // ge4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // ge4
    public final int length() {
        return this.c.length;
    }

    @Override // ge4
    public final int m() {
        return this.c[d()];
    }

    @Override // ge4
    public final cx4 n() {
        return this.d[d()];
    }

    @Override // ge4
    public final boolean p(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean a = a(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !a) {
            a = (i2 == i || a(i2, elapsedRealtime)) ? false : true;
            i2++;
        }
        if (!a) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], ghe.a(elapsedRealtime, j));
        return true;
    }

    @Override // ge4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // ge4
    public void enable() {
    }

    @Override // ge4
    public void l() {
    }

    @Override // ge4
    public final void s() {
    }

    @Override // ge4
    public final void t() {
    }

    @Override // ge4
    public final void h(boolean z) {
    }

    @Override // ge4
    public void q(float f) {
    }
}
