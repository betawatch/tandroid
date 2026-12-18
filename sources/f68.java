// default package

import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f68 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[v18.d4];
    public final jd8 g = new jd8(v18.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(tf3 tf3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        jd8 jd8Var = this.g;
        jd8Var.K(27);
        try {
            z2 = tf3Var.l(jd8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && jd8Var.C() == 1332176723) {
            if (jd8Var.A() == 0) {
                this.a = jd8Var.A();
                this.b = jd8Var.p();
                jd8Var.r();
                jd8Var.r();
                jd8Var.r();
                ?? A = jd8Var.A();
                this.c = A;
                this.d = A + 27;
                jd8Var.K(A);
                try {
                    z3 = tf3Var.l(jd8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = jd8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw md8.d("unsupported bit stream revision");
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
    public final boolean b(tf3 tf3Var, long j) {
        boolean z;
        nif.f(tf3Var.d == tf3Var.m());
        jd8 jd8Var = this.g;
        jd8Var.K(4);
        while (true) {
            if (j != -1 && tf3Var.d + 4 >= j) {
                break;
            }
            try {
                z = tf3Var.l(jd8Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            jd8Var.N(0);
            if (jd8Var.C() == 1332176723) {
                tf3Var.f = 0;
                return true;
            }
            tf3Var.h(1, false);
        }
    }
}
