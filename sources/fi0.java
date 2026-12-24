// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class fi0 implements aa4 {
    public static final wa g = new wa(7);
    public final sec a;
    public final int b;
    public final int[] c;
    public final is4[] d;
    public final long[] e;
    public int f;

    public fi0(int i, sec secVar, int[] iArr) {
        is4[] is4VarArr;
        int i2 = 0;
        vaf.p(iArr.length > 0);
        secVar.getClass();
        this.a = secVar;
        int length = iArr.length;
        this.b = length;
        this.d = new is4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            is4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            is4VarArr[i3] = secVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(is4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = secVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // aa4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // aa4
    public final sec c() {
        return this.a;
    }

    @Override // aa4
    public final int e(is4 is4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == is4Var) {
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

    @Override // aa4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // aa4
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

    @Override // aa4
    public final is4 i(int i) {
        return this.d[i];
    }

    @Override // aa4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // aa4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // aa4
    public final int length() {
        return this.c.length;
    }

    @Override // aa4
    public final int m() {
        return this.c[d()];
    }

    @Override // aa4
    public final is4 n() {
        return this.d[d()];
    }

    @Override // aa4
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
        jArr[i] = Math.max(jArr[i], spc.a(elapsedRealtime, j));
        return true;
    }

    @Override // aa4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // aa4
    public void enable() {
    }

    @Override // aa4
    public void l() {
    }

    @Override // aa4
    public final void s() {
    }

    @Override // aa4
    public final void t() {
    }

    @Override // aa4
    public final void h(boolean z) {
    }

    @Override // aa4
    public void q(float f) {
    }
}
