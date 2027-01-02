// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class oi0 implements z64 {
    public static final wa g = new wa(7);
    public final l8f a;
    public final int b;
    public final int[] c;
    public final wo4[] d;
    public final long[] e;
    public int f;

    public oi0(int i, l8f l8fVar, int[] iArr) {
        wo4[] wo4VarArr;
        int i2 = 0;
        d7i.q(iArr.length > 0);
        l8fVar.getClass();
        this.a = l8fVar;
        int length = iArr.length;
        this.b = length;
        this.d = new wo4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            wo4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            wo4VarArr[i3] = l8fVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(wo4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = l8fVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // z64
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // z64
    public final l8f c() {
        return this.a;
    }

    @Override // z64
    public final int e(wo4 wo4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == wo4Var) {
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
            oi0 oi0Var = (oi0) obj;
            if (this.a.equals(oi0Var.a) && Arrays.equals(this.c, oi0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // z64
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // z64
    public final boolean g(long j, eh2 eh2Var, List list) {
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

    @Override // z64
    public final wo4 i(int i) {
        return this.d[i];
    }

    @Override // z64
    public final int j(int i) {
        return this.c[i];
    }

    @Override // z64
    public int k(long j, List list) {
        return list.size();
    }

    @Override // z64
    public final int length() {
        return this.c.length;
    }

    @Override // z64
    public final int m() {
        return this.c[d()];
    }

    @Override // z64
    public final wo4 n() {
        return this.d[d()];
    }

    @Override // z64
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
        jArr[i] = Math.max(jArr[i], ojf.a(elapsedRealtime, j));
        return true;
    }

    @Override // z64
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // z64
    public void enable() {
    }

    @Override // z64
    public void l() {
    }

    @Override // z64
    public final void s() {
    }

    @Override // z64
    public final void t() {
    }

    @Override // z64
    public final void h(boolean z) {
    }

    @Override // z64
    public void q(float f) {
    }
}
