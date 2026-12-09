// default package

import java.io.EOFException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[dv7.d4];
    public final z58 g = new z58(dv7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(md3 md3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        z58 z58Var = this.g;
        z58Var.K(27);
        try {
            z2 = md3Var.d(z58Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && z58Var.C() == 1332176723) {
            if (z58Var.A() == 0) {
                this.a = z58Var.A();
                this.b = z58Var.p();
                z58Var.r();
                z58Var.r();
                z58Var.r();
                ?? A = z58Var.A();
                this.c = A;
                this.d = A + 27;
                z58Var.K(A);
                try {
                    z3 = md3Var.d(z58Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = z58Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw c68.d("unsupported bit stream revision");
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
    
        if (r9.k(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(md3 md3Var, long j) {
        boolean z;
        p5f.f(md3Var.d == md3Var.f());
        z58 z58Var = this.g;
        z58Var.K(4);
        while (true) {
            if (j != -1 && md3Var.d + 4 >= j) {
                break;
            }
            try {
                z = md3Var.d(z58Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            z58Var.N(0);
            if (z58Var.C() == 1332176723) {
                md3Var.f = 0;
                return true;
            }
            md3Var.l(1, false);
        }
    }
}
