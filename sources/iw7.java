// default package

import java.io.EOFException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class iw7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[es7.d4];
    public final d38 g = new d38(es7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(cd3 cd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        d38 d38Var = this.g;
        d38Var.K(27);
        try {
            z2 = cd3Var.d(d38Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && d38Var.C() == 1332176723) {
            if (d38Var.A() == 0) {
                this.a = d38Var.A();
                this.b = d38Var.p();
                d38Var.r();
                d38Var.r();
                d38Var.r();
                ?? A = d38Var.A();
                this.c = A;
                this.d = A + 27;
                d38Var.K(A);
                try {
                    z3 = cd3Var.d(d38Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = d38Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw g38.d("unsupported bit stream revision");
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
    public final boolean b(cd3 cd3Var, long j) {
        boolean z;
        v2f.f(cd3Var.d == cd3Var.e());
        d38 d38Var = this.g;
        d38Var.K(4);
        while (true) {
            if (j != -1 && cd3Var.d + 4 >= j) {
                break;
            }
            try {
                z = cd3Var.d(d38Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            d38Var.N(0);
            if (d38Var.C() == 1332176723) {
                cd3Var.f = 0;
                return true;
            }
            cd3Var.l(1, false);
        }
    }
}
