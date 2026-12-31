// default package

import java.io.EOFException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ix7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[ws7.d4];
    public final h48 g = new h48(ws7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(ec3 ec3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        h48 h48Var = this.g;
        h48Var.K(27);
        try {
            z2 = ec3Var.f(h48Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && h48Var.C() == 1332176723) {
            if (h48Var.A() == 0) {
                this.a = h48Var.A();
                this.b = h48Var.p();
                h48Var.r();
                h48Var.r();
                h48Var.r();
                ?? A = h48Var.A();
                this.c = A;
                this.d = A + 27;
                h48Var.K(A);
                try {
                    z3 = ec3Var.f(h48Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = h48Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw k48.d("unsupported bit stream revision");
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
    
        if (r9.h(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(ec3 ec3Var, long j) {
        boolean z;
        a7i.f(ec3Var.d == ec3Var.i());
        h48 h48Var = this.g;
        h48Var.K(4);
        while (true) {
            if (j != -1 && ec3Var.d + 4 >= j) {
                break;
            }
            try {
                z = ec3Var.f(h48Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            h48Var.N(0);
            if (h48Var.C() == 1332176723) {
                ec3Var.f = 0;
                return true;
            }
            ec3Var.j(1, false);
        }
    }
}
