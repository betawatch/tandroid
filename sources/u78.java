// default package

import java.io.EOFException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u78 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[j38.d4];
    public final ye8 g = new ye8(j38.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(xg3 xg3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        ye8 ye8Var = this.g;
        ye8Var.K(27);
        try {
            z2 = xg3Var.h(ye8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && ye8Var.C() == 1332176723) {
            if (ye8Var.A() == 0) {
                this.a = ye8Var.A();
                this.b = ye8Var.p();
                ye8Var.r();
                ye8Var.r();
                ye8Var.r();
                ?? A = ye8Var.A();
                this.c = A;
                this.d = A + 27;
                ye8Var.K(A);
                try {
                    z3 = xg3Var.h(ye8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = ye8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw bf8.d("unsupported bit stream revision");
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
    
        if (r9.g(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(xg3 xg3Var, long j) {
        boolean z;
        alf.f(xg3Var.d == xg3Var.m());
        ye8 ye8Var = this.g;
        ye8Var.K(4);
        while (true) {
            if (j != -1 && xg3Var.d + 4 >= j) {
                break;
            }
            try {
                z = xg3Var.h(ye8Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            ye8Var.N(0);
            if (ye8Var.C() == 1332176723) {
                xg3Var.f = 0;
                return true;
            }
            xg3Var.i(1, false);
        }
    }
}
