// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class fi0 implements da4 {
    public static final wa g = new wa(7);
    public final dcc a;
    public final int b;
    public final int[] c;
    public final is4[] d;
    public final long[] e;
    public int f;

    public fi0(int i, dcc dccVar, int[] iArr) {
        is4[] is4VarArr;
        int i2 = 0;
        o7f.p(iArr.length > 0);
        dccVar.getClass();
        this.a = dccVar;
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
            is4VarArr[i3] = dccVar.d[iArr[i3]];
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
                this.c[i2] = dccVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // da4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // da4
    public final dcc c() {
        return this.a;
    }

    @Override // da4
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

    @Override // da4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // da4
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

    @Override // da4
    public final is4 i(int i) {
        return this.d[i];
    }

    @Override // da4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // da4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // da4
    public final int length() {
        return this.c.length;
    }

    @Override // da4
    public final int m() {
        return this.c[d()];
    }

    @Override // da4
    public final is4 n() {
        return this.d[d()];
    }

    @Override // da4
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
        jArr[i] = Math.max(jArr[i], smc.a(elapsedRealtime, j));
        return true;
    }

    @Override // da4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // da4
    public void enable() {
    }

    @Override // da4
    public void l() {
    }

    @Override // da4
    public final void s() {
    }

    @Override // da4
    public final void t() {
    }

    @Override // da4
    public final void h(boolean z) {
    }

    @Override // da4
    public void q(float f) {
    }
}
