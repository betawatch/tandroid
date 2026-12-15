// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class fi0 implements ca4 {
    public static final wa g = new wa(7);
    public final zbc a;
    public final int b;
    public final int[] c;
    public final hs4[] d;
    public final long[] e;
    public int f;

    public fi0(int i, zbc zbcVar, int[] iArr) {
        hs4[] hs4VarArr;
        int i2 = 0;
        k7f.p(iArr.length > 0);
        zbcVar.getClass();
        this.a = zbcVar;
        int length = iArr.length;
        this.b = length;
        this.d = new hs4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            hs4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            hs4VarArr[i3] = zbcVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(hs4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = zbcVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // ca4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // ca4
    public final zbc c() {
        return this.a;
    }

    @Override // ca4
    public final int e(hs4 hs4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == hs4Var) {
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
            fi0 fi0Var = (fi0) obj;
            if (this.a.equals(fi0Var.a) && Arrays.equals(this.c, fi0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ca4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // ca4
    public final boolean g(long j, bk2 bk2Var, List list) {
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

    @Override // ca4
    public final hs4 i(int i) {
        return this.d[i];
    }

    @Override // ca4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // ca4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // ca4
    public final int length() {
        return this.c.length;
    }

    @Override // ca4
    public final int m() {
        return this.c[d()];
    }

    @Override // ca4
    public final hs4 n() {
        return this.d[d()];
    }

    @Override // ca4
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
        jArr[i] = Math.max(jArr[i], nmc.a(elapsedRealtime, j));
        return true;
    }

    @Override // ca4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // ca4
    public void enable() {
    }

    @Override // ca4
    public void l() {
    }

    @Override // ca4
    public final void s() {
    }

    @Override // ca4
    public final void t() {
    }

    @Override // ca4
    public final void h(boolean z) {
    }

    @Override // ca4
    public void q(float f) {
    }
}
