// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fi0 implements m94 {
    public static final va g = new va(7);
    public final z9c a;
    public final int b;
    public final int[] c;
    public final sr4[] d;
    public final long[] e;
    public int f;

    public fi0(int i, z9c z9cVar, int[] iArr) {
        sr4[] sr4VarArr;
        int i2 = 0;
        g5f.p(iArr.length > 0);
        z9cVar.getClass();
        this.a = z9cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new sr4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            sr4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            sr4VarArr[i3] = z9cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(sr4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = z9cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // m94
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // m94
    public final z9c c() {
        return this.a;
    }

    @Override // m94
    public final int e(sr4 sr4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == sr4Var) {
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

    @Override // m94
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // m94
    public final boolean g(long j, pj2 pj2Var, List list) {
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

    @Override // m94
    public final sr4 i(int i) {
        return this.d[i];
    }

    @Override // m94
    public final int j(int i) {
        return this.c[i];
    }

    @Override // m94
    public int k(long j, List list) {
        return list.size();
    }

    @Override // m94
    public final int length() {
        return this.c.length;
    }

    @Override // m94
    public final int m() {
        return this.c[d()];
    }

    @Override // m94
    public final sr4 n() {
        return this.d[d()];
    }

    @Override // m94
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
        jArr[i] = Math.max(jArr[i], nkc.a(elapsedRealtime, j));
        return true;
    }

    @Override // m94
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // m94
    public void enable() {
    }

    @Override // m94
    public void l() {
    }

    @Override // m94
    public final void s() {
    }

    @Override // m94
    public final void t() {
    }

    @Override // m94
    public final void h(boolean z) {
    }

    @Override // m94
    public void q(float f) {
    }
}
