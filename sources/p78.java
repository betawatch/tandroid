// default package

import java.io.EOFException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p78 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[e38.d4];
    public final te8 g = new te8(e38.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(pg3 pg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        te8 te8Var = this.g;
        te8Var.K(27);
        try {
            z2 = pg3Var.e(te8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && te8Var.C() == 1332176723) {
            if (te8Var.A() == 0) {
                this.a = te8Var.A();
                this.b = te8Var.p();
                te8Var.r();
                te8Var.r();
                te8Var.r();
                ?? A = te8Var.A();
                this.c = A;
                this.d = A + 27;
                te8Var.K(A);
                try {
                    z3 = pg3Var.e(te8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = te8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw we8.d("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r9.d >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r9.i(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(pg3 pg3Var, long j) {
        boolean z;
        i4h.f(pg3Var.d == pg3Var.h());
        te8 te8Var = this.g;
        te8Var.K(4);
        while (true) {
            if (j != -1 && pg3Var.d + 4 >= j) {
                break;
            }
            try {
                z = pg3Var.e(te8Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            te8Var.N(0);
            if (te8Var.C() == 1332176723) {
                pg3Var.f = 0;
                return true;
            }
            pg3Var.j(1, false);
        }
    }
}
