// default package

import java.io.EOFException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qy7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[ru7.d4];
    public final o58 g = new o58(ru7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(kd3 kd3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        o58 o58Var = this.g;
        o58Var.K(27);
        try {
            z2 = kd3Var.d(o58Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && o58Var.C() == 1332176723) {
            if (o58Var.A() == 0) {
                this.a = o58Var.A();
                this.b = o58Var.p();
                o58Var.r();
                o58Var.r();
                o58Var.r();
                ?? A = o58Var.A();
                this.c = A;
                this.d = A + 27;
                o58Var.K(A);
                try {
                    z3 = kd3Var.d(o58Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = o58Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw r58.d("unsupported bit stream revision");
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
    public final boolean b(kd3 kd3Var, long j) {
        boolean z;
        g5f.f(kd3Var.d == kd3Var.f());
        o58 o58Var = this.g;
        o58Var.K(4);
        while (true) {
            if (j != -1 && kd3Var.d + 4 >= j) {
                break;
            }
            try {
                z = kd3Var.d(o58Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            o58Var.N(0);
            if (o58Var.C() == 1332176723) {
                kd3Var.f = 0;
                return true;
            }
            kd3Var.l(1, false);
        }
    }
}
