// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class gh0 implements l84 {
    public static final sa g = new sa(7);
    public final w6c a;
    public final int b;
    public final int[] c;
    public final kq4[] d;
    public final long[] e;
    public int f;

    public gh0(int i, w6c w6cVar, int[] iArr) {
        kq4[] kq4VarArr;
        int i2 = 0;
        x1f.p(iArr.length > 0);
        w6cVar.getClass();
        this.a = w6cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new kq4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            kq4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            kq4VarArr[i3] = w6cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(kq4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = w6cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // l84
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // l84
    public final w6c c() {
        return this.a;
    }

    @Override // l84
    public final int e(kq4 kq4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == kq4Var) {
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

    @Override // l84
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // l84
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

    @Override // l84
    public final kq4 i(int i) {
        return this.d[i];
    }

    @Override // l84
    public final int j(int i) {
        return this.c[i];
    }

    @Override // l84
    public int k(long j, List list) {
        return list.size();
    }

    @Override // l84
    public final int length() {
        return this.c.length;
    }

    @Override // l84
    public final int m() {
        return this.c[d()];
    }

    @Override // l84
    public final kq4 n() {
        return this.d[d()];
    }

    @Override // l84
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
        jArr[i] = Math.max(jArr[i], jhc.a(elapsedRealtime, j));
        return true;
    }

    @Override // l84
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // l84
    public void enable() {
    }

    @Override // l84
    public void l() {
    }

    @Override // l84
    public final void s() {
    }

    @Override // l84
    public final void t() {
    }

    @Override // l84
    public final void h(boolean z) {
    }

    @Override // l84
    public void q(float f) {
    }
}
