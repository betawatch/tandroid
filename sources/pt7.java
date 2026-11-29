// default package

import java.io.EOFException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pt7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[op7.d4];
    public final n08 g = new n08(op7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(kc3 kc3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        n08 n08Var = this.g;
        n08Var.K(27);
        try {
            z2 = kc3Var.d(n08Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && n08Var.C() == 1332176723) {
            if (n08Var.A() == 0) {
                this.a = n08Var.A();
                this.b = n08Var.p();
                n08Var.r();
                n08Var.r();
                n08Var.r();
                ?? A = n08Var.A();
                this.c = A;
                this.d = A + 27;
                n08Var.K(A);
                try {
                    z3 = kc3Var.d(n08Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = n08Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw q08.d("unsupported bit stream revision");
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
    
        if (r9.l(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(kc3 kc3Var, long j) {
        boolean z;
        kze.f(kc3Var.d == kc3Var.e());
        n08 n08Var = this.g;
        n08Var.K(4);
        while (true) {
            if (j != -1 && kc3Var.d + 4 >= j) {
                break;
            }
            try {
                z = kc3Var.d(n08Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            n08Var.N(0);
            if (n08Var.C() == 1332176723) {
                kc3Var.f = 0;
                return true;
            }
            kc3Var.m(1, false);
        }
    }
}
