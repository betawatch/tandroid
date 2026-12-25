// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rj0 implements le4 {
    public static final wa g = new wa(7);
    public final hlc a;
    public final int b;
    public final int[] c;
    public final gx4[] d;
    public final long[] e;
    public int f;

    public rj0(int i, hlc hlcVar, int[] iArr) {
        gx4[] gx4VarArr;
        int i2 = 0;
        tjf.q(iArr.length > 0);
        hlcVar.getClass();
        this.a = hlcVar;
        int length = iArr.length;
        this.b = length;
        this.d = new gx4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            gx4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            gx4VarArr[i3] = hlcVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(gx4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = hlcVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // le4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // le4
    public final hlc c() {
        return this.a;
    }

    @Override // le4
    public final int e(gx4 gx4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == gx4Var) {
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
            rj0 rj0Var = (rj0) obj;
            if (this.a.equals(rj0Var.a) && Arrays.equals(this.c, rj0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // le4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // le4
    public final boolean g(long j, fm2 fm2Var, List list) {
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

    @Override // le4
    public final gx4 i(int i) {
        return this.d[i];
    }

    @Override // le4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // le4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // le4
    public final int length() {
        return this.c.length;
    }

    @Override // le4
    public final int m() {
        return this.c[d()];
    }

    @Override // le4
    public final gx4 n() {
        return this.d[d()];
    }

    @Override // le4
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
        jArr[i] = Math.max(jArr[i], swc.a(elapsedRealtime, j));
        return true;
    }

    @Override // le4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // le4
    public void enable() {
    }

    @Override // le4
    public void l() {
    }

    @Override // le4
    public final void s() {
    }

    @Override // le4
    public final void t() {
    }

    @Override // le4
    public final void h(boolean z) {
    }

    @Override // le4
    public void q(float f) {
    }
}
