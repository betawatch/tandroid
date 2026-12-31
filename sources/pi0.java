// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pi0 implements r84 {
    public static final wa g = new wa(7);
    public final i8f a;
    public final int b;
    public final int[] c;
    public final qq4[] d;
    public final long[] e;
    public int f;

    public pi0(int i, i8f i8fVar, int[] iArr) {
        qq4[] qq4VarArr;
        int i2 = 0;
        a7i.q(iArr.length > 0);
        i8fVar.getClass();
        this.a = i8fVar;
        int length = iArr.length;
        this.b = length;
        this.d = new qq4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            qq4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            qq4VarArr[i3] = i8fVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(qq4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = i8fVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // r84
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // r84
    public final i8f c() {
        return this.a;
    }

    @Override // r84
    public final int e(qq4 qq4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == qq4Var) {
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
            pi0 pi0Var = (pi0) obj;
            if (this.a.equals(pi0Var.a) && Arrays.equals(this.c, pi0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // r84
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // r84
    public final boolean g(long j, ai2 ai2Var, List list) {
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

    @Override // r84
    public final qq4 i(int i) {
        return this.d[i];
    }

    @Override // r84
    public final int j(int i) {
        return this.c[i];
    }

    @Override // r84
    public int k(long j, List list) {
        return list.size();
    }

    @Override // r84
    public final int length() {
        return this.c.length;
    }

    @Override // r84
    public final int m() {
        return this.c[d()];
    }

    @Override // r84
    public final qq4 n() {
        return this.d[d()];
    }

    @Override // r84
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
        jArr[i] = Math.max(jArr[i], pjf.a(elapsedRealtime, j));
        return true;
    }

    @Override // r84
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // r84
    public void enable() {
    }

    @Override // r84
    public void l() {
    }

    @Override // r84
    public final void s() {
    }

    @Override // r84
    public final void t() {
    }

    @Override // r84
    public final void h(boolean z) {
    }

    @Override // r84
    public void q(float f) {
    }
}
