// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class gh0 implements k84 {
    public static final sa g = new sa(7);
    public final y6c a;
    public final int b;
    public final int[] c;
    public final jq4[] d;
    public final long[] e;
    public int f;

    public gh0(int i, y6c y6cVar, int[] iArr) {
        jq4[] jq4VarArr;
        int i2 = 0;
        y1f.p(iArr.length > 0);
        y6cVar.getClass();
        this.a = y6cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new jq4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            jq4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            jq4VarArr[i3] = y6cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(jq4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = y6cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // k84
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // k84
    public final y6c c() {
        return this.a;
    }

    @Override // k84
    public final int e(jq4 jq4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == jq4Var) {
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
            gh0 gh0Var = (gh0) obj;
            if (this.a.equals(gh0Var.a) && Arrays.equals(this.c, gh0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // k84
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // k84
    public final boolean g(long j, ti2 ti2Var, List list) {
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

    @Override // k84
    public final jq4 i(int i) {
        return this.d[i];
    }

    @Override // k84
    public final int j(int i) {
        return this.c[i];
    }

    @Override // k84
    public int k(long j, List list) {
        return list.size();
    }

    @Override // k84
    public final int length() {
        return this.c.length;
    }

    @Override // k84
    public final int m() {
        return this.c[d()];
    }

    @Override // k84
    public final jq4 n() {
        return this.d[d()];
    }

    @Override // k84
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
        jArr[i] = Math.max(jArr[i], mhc.a(elapsedRealtime, j));
        return true;
    }

    @Override // k84
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // k84
    public void enable() {
    }

    @Override // k84
    public void l() {
    }

    @Override // k84
    public final void s() {
    }

    @Override // k84
    public final void t() {
    }

    @Override // k84
    public final void h(boolean z) {
    }

    @Override // k84
    public void q(float f) {
    }
}
