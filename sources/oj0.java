// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class oj0 implements fe4 {
    public static final wa g = new wa(7);
    public final i4e a;
    public final int b;
    public final int[] c;
    public final bx4[] d;
    public final long[] e;
    public int f;

    public oj0(int i, i4e i4eVar, int[] iArr) {
        bx4[] bx4VarArr;
        int i2 = 0;
        v2h.q(iArr.length > 0);
        i4eVar.getClass();
        this.a = i4eVar;
        int length = iArr.length;
        this.b = length;
        this.d = new bx4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            bx4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            bx4VarArr[i3] = i4eVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(bx4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = i4eVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // fe4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // fe4
    public final i4e c() {
        return this.a;
    }

    @Override // fe4
    public final int e(bx4 bx4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == bx4Var) {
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

    @Override // fe4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // fe4
    public final boolean g(long j, xl2 xl2Var, List list) {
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

    @Override // fe4
    public final bx4 i(int i) {
        return this.d[i];
    }

    @Override // fe4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // fe4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // fe4
    public final int length() {
        return this.c.length;
    }

    @Override // fe4
    public final int m() {
        return this.c[d()];
    }

    @Override // fe4
    public final bx4 n() {
        return this.d[d()];
    }

    @Override // fe4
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
        jArr[i] = Math.max(jArr[i], ufe.a(elapsedRealtime, j));
        return true;
    }

    @Override // fe4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // fe4
    public void enable() {
    }

    @Override // fe4
    public void l() {
    }

    @Override // fe4
    public final void s() {
    }

    @Override // fe4
    public final void t() {
    }

    @Override // fe4
    public final void h(boolean z) {
    }

    @Override // fe4
    public void q(float f) {
    }
}
