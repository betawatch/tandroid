// default package

import java.io.EOFException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sv7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[or7.d4];
    public final n28 g = new n28(or7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(ic3 ic3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        n28 n28Var = this.g;
        n28Var.K(27);
        try {
            z2 = ic3Var.d(n28Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && n28Var.C() == 1332176723) {
            if (n28Var.A() == 0) {
                this.a = n28Var.A();
                this.b = n28Var.p();
                n28Var.r();
                n28Var.r();
                n28Var.r();
                ?? A = n28Var.A();
                this.c = A;
                this.d = A + 27;
                n28Var.K(A);
                try {
                    z3 = ic3Var.d(n28Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = n28Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw q28.d("unsupported bit stream revision");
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
    
        if (r9.j(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ic3 ic3Var, long j) {
        boolean z;
        y1f.f(ic3Var.d == ic3Var.e());
        n28 n28Var = this.g;
        n28Var.K(4);
        while (true) {
            if (j != -1 && ic3Var.d + 4 >= j) {
                break;
            }
            try {
                z = ic3Var.d(n28Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            n28Var.N(0);
            if (n28Var.C() == 1332176723) {
                ic3Var.f = 0;
                return true;
            }
            ic3Var.l(1, false);
        }
    }
}
