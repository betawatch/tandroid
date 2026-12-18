// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ri0 implements id4 {
    public static final wa g = new wa(7);
    public final nkc a;
    public final int b;
    public final int[] c;
    public final ew4[] d;
    public final long[] e;
    public int f;

    public ri0(int i, nkc nkcVar, int[] iArr) {
        ew4[] ew4VarArr;
        int i2 = 0;
        nif.q(iArr.length > 0);
        nkcVar.getClass();
        this.a = nkcVar;
        int length = iArr.length;
        this.b = length;
        this.d = new ew4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            ew4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            ew4VarArr[i3] = nkcVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(ew4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = nkcVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // id4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // id4
    public final nkc c() {
        return this.a;
    }

    @Override // id4
    public final int e(ew4 ew4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == ew4Var) {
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
            ri0 ri0Var = (ri0) obj;
            if (this.a.equals(ri0Var.a) && Arrays.equals(this.c, ri0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // id4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // id4
    public final boolean g(long j, el2 el2Var, List list) {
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

    @Override // id4
    public final ew4 i(int i) {
        return this.d[i];
    }

    @Override // id4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // id4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // id4
    public final int length() {
        return this.c.length;
    }

    @Override // id4
    public final int m() {
        return this.c[d()];
    }

    @Override // id4
    public final ew4 n() {
        return this.d[d()];
    }

    @Override // id4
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
        jArr[i] = Math.max(jArr[i], ovc.a(elapsedRealtime, j));
        return true;
    }

    @Override // id4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // id4
    public void enable() {
    }

    @Override // id4
    public void l() {
    }

    @Override // id4
    public final void s() {
    }

    @Override // id4
    public final void t() {
    }

    @Override // id4
    public final void h(boolean z) {
    }

    @Override // id4
    public void q(float f) {
    }
}
