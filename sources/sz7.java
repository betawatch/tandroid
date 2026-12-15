// default package

import java.io.EOFException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sz7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[rv7.d4];
    public final s68 g = new s68(rv7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(yd3 yd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        s68 s68Var = this.g;
        s68Var.K(27);
        try {
            z2 = yd3Var.f(s68Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && s68Var.C() == 1332176723) {
            if (s68Var.A() == 0) {
                this.a = s68Var.A();
                this.b = s68Var.p();
                s68Var.r();
                s68Var.r();
                s68Var.r();
                ?? A = s68Var.A();
                this.c = A;
                this.d = A + 27;
                s68Var.K(A);
                try {
                    z3 = yd3Var.f(s68Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = s68Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw v68.d("unsupported bit stream revision");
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
    public final boolean b(yd3 yd3Var, long j) {
        boolean z;
        k7f.f(yd3Var.d == yd3Var.g());
        s68 s68Var = this.g;
        s68Var.K(4);
        while (true) {
            if (j != -1 && yd3Var.d + 4 >= j) {
                break;
            }
            try {
                z = yd3Var.f(s68Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            s68Var.N(0);
            if (s68Var.C() == 1332176723) {
                yd3Var.f = 0;
                return true;
            }
            yd3Var.l(1, false);
        }
    }
}
