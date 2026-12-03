// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class uh0 implements g94 {
    public static final ta g = new ta(7);
    public final r7c a;
    public final int b;
    public final int[] c;
    public final er4[] d;
    public final long[] e;
    public int f;

    public uh0(int i, r7c r7cVar, int[] iArr) {
        er4[] er4VarArr;
        int i2 = 0;
        v2f.p(iArr.length > 0);
        r7cVar.getClass();
        this.a = r7cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new er4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            er4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            er4VarArr[i3] = r7cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(er4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = r7cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // g94
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // g94
    public final r7c c() {
        return this.a;
    }

    @Override // g94
    public final int e(er4 er4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == er4Var) {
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
            uh0 uh0Var = (uh0) obj;
            if (this.a.equals(uh0Var.a) && Arrays.equals(this.c, uh0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // g94
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // g94
    public final boolean g(long j, hj2 hj2Var, List list) {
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

    @Override // g94
    public final er4 i(int i) {
        return this.d[i];
    }

    @Override // g94
    public final int j(int i) {
        return this.c[i];
    }

    @Override // g94
    public int k(long j, List list) {
        return list.size();
    }

    @Override // g94
    public final int length() {
        return this.c.length;
    }

    @Override // g94
    public final int m() {
        return this.c[d()];
    }

    @Override // g94
    public final er4 n() {
        return this.d[d()];
    }

    @Override // g94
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
        jArr[i] = Math.max(jArr[i], hic.a(elapsedRealtime, j));
        return true;
    }

    @Override // g94
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // g94
    public void enable() {
    }

    @Override // g94
    public void l() {
    }

    @Override // g94
    public final void s() {
    }

    @Override // g94
    public final void t() {
    }

    @Override // g94
    public final void h(boolean z) {
    }

    @Override // g94
    public void q(float f) {
    }
}
