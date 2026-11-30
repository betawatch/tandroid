// default package

import java.io.EOFException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ft7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[ep7.d4];
    public final b08 g = new b08(ep7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(lb3 lb3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        b08 b08Var = this.g;
        b08Var.K(27);
        try {
            z2 = lb3Var.d(b08Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && b08Var.C() == 1332176723) {
            if (b08Var.A() == 0) {
                this.a = b08Var.A();
                this.b = b08Var.p();
                b08Var.r();
                b08Var.r();
                b08Var.r();
                ?? A = b08Var.A();
                this.c = A;
                this.d = A + 27;
                b08Var.K(A);
                try {
                    z3 = lb3Var.d(b08Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = b08Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw e08.d("unsupported bit stream revision");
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
    public final boolean b(lb3 lb3Var, long j) {
        boolean z;
        yye.f(lb3Var.d == lb3Var.e());
        b08 b08Var = this.g;
        b08Var.K(4);
        while (true) {
            if (j != -1 && lb3Var.d + 4 >= j) {
                break;
            }
            try {
                z = lb3Var.d(b08Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            b08Var.N(0);
            if (b08Var.C() == 1332176723) {
                lb3Var.f = 0;
                return true;
            }
            lb3Var.m(1, false);
        }
    }
}
