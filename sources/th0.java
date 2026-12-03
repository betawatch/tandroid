// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class th0 implements f94 {
    public static final ta g = new ta(7);
    public final q7c a;
    public final int b;
    public final int[] c;
    public final cr4[] d;
    public final long[] e;
    public int f;

    public th0(int i, q7c q7cVar, int[] iArr) {
        cr4[] cr4VarArr;
        int i2 = 0;
        v2f.p(iArr.length > 0);
        q7cVar.getClass();
        this.a = q7cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new cr4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            cr4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            cr4VarArr[i3] = q7cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(cr4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = q7cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // f94
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // f94
    public final q7c c() {
        return this.a;
    }

    @Override // f94
    public final int e(cr4 cr4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == cr4Var) {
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
            th0 th0Var = (th0) obj;
            if (this.a.equals(th0Var.a) && Arrays.equals(this.c, th0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // f94
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // f94
    public final boolean g(long j, gj2 gj2Var, List list) {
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

    @Override // f94
    public final cr4 i(int i) {
        return this.d[i];
    }

    @Override // f94
    public final int j(int i) {
        return this.c[i];
    }

    @Override // f94
    public int k(long j, List list) {
        return list.size();
    }

    @Override // f94
    public final int length() {
        return this.c.length;
    }

    @Override // f94
    public final int m() {
        return this.c[d()];
    }

    @Override // f94
    public final cr4 n() {
        return this.d[d()];
    }

    @Override // f94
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
        jArr[i] = Math.max(jArr[i], gic.a(elapsedRealtime, j));
        return true;
    }

    @Override // f94
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // f94
    public void enable() {
    }

    @Override // f94
    public void l() {
    }

    @Override // f94
    public final void s() {
    }

    @Override // f94
    public final void t() {
    }

    @Override // f94
    public final void h(boolean z) {
    }

    @Override // f94
    public void q(float f) {
    }
}
