// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ei0 implements n94 {
    public static final wa g = new wa(7);
    public final fac a;
    public final int b;
    public final int[] c;
    public final ur4[] d;
    public final long[] e;
    public int f;

    public ei0(int i, fac facVar, int[] iArr) {
        ur4[] ur4VarArr;
        int i2 = 0;
        p5f.p(iArr.length > 0);
        facVar.getClass();
        this.a = facVar;
        int length = iArr.length;
        this.b = length;
        this.d = new ur4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            ur4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            ur4VarArr[i3] = facVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(ur4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = facVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // n94
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // n94
    public final fac c() {
        return this.a;
    }

    @Override // n94
    public final int e(ur4 ur4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == ur4Var) {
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
            ei0 ei0Var = (ei0) obj;
            if (this.a.equals(ei0Var.a) && Arrays.equals(this.c, ei0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // n94
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // n94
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

    @Override // n94
    public final ur4 i(int i) {
        return this.d[i];
    }

    @Override // n94
    public final int j(int i) {
        return this.c[i];
    }

    @Override // n94
    public int k(long j, List list) {
        return list.size();
    }

    @Override // n94
    public final int length() {
        return this.c.length;
    }

    @Override // n94
    public final int m() {
        return this.c[d()];
    }

    @Override // n94
    public final ur4 n() {
        return this.d[d()];
    }

    @Override // n94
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
        jArr[i] = Math.max(jArr[i], wkc.a(elapsedRealtime, j));
        return true;
    }

    @Override // n94
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // n94
    public void enable() {
    }

    @Override // n94
    public void l() {
    }

    @Override // n94
    public final void s() {
    }

    @Override // n94
    public final void t() {
    }

    @Override // n94
    public final void h(boolean z) {
    }

    @Override // n94
    public void q(float f) {
    }
}
