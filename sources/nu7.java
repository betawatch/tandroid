// default package

import java.io.EOFException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nu7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[lq7.d4];
    public final i18 g = new i18(lq7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(ob3 ob3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        i18 i18Var = this.g;
        i18Var.K(27);
        try {
            z2 = ob3Var.d(i18Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && i18Var.C() == 1332176723) {
            if (i18Var.A() == 0) {
                this.a = i18Var.A();
                this.b = i18Var.p();
                i18Var.r();
                i18Var.r();
                i18Var.r();
                ?? A = i18Var.A();
                this.c = A;
                this.d = A + 27;
                i18Var.K(A);
                try {
                    z3 = ob3Var.d(i18Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = i18Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw l18.d("unsupported bit stream revision");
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
    public final boolean b(ob3 ob3Var, long j) {
        boolean z;
        u0f.f(ob3Var.d == ob3Var.e());
        i18 i18Var = this.g;
        i18Var.K(4);
        while (true) {
            if (j != -1 && ob3Var.d + 4 >= j) {
                break;
            }
            try {
                z = ob3Var.d(i18Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            i18Var.N(0);
            if (i18Var.C() == 1332176723) {
                ob3Var.f = 0;
                return true;
            }
            ob3Var.m(1, false);
        }
    }
}
