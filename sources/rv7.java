// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rv7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[nr7.d4];
    public final m28 g = new m28(nr7.d4);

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
        m28 m28Var = this.g;
        m28Var.K(27);
        try {
            z2 = ic3Var.d(m28Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && m28Var.C() == 1332176723) {
            if (m28Var.A() == 0) {
                this.a = m28Var.A();
                this.b = m28Var.p();
                m28Var.r();
                m28Var.r();
                m28Var.r();
                ?? A = m28Var.A();
                this.c = A;
                this.d = A + 27;
                m28Var.K(A);
                try {
                    z3 = ic3Var.d(m28Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = m28Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw p28.d("unsupported bit stream revision");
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
        x1f.f(ic3Var.d == ic3Var.e());
        m28 m28Var = this.g;
        m28Var.K(4);
        while (true) {
            if (j != -1 && ic3Var.d + 4 >= j) {
                break;
            }
            try {
                z = ic3Var.d(m28Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            m28Var.N(0);
            if (m28Var.C() == 1332176723) {
                ic3Var.f = 0;
                return true;
            }
            ic3Var.l(1, false);
        }
    }
}
