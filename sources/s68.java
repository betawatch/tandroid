// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s68 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[q28.d4];
    public final td8 g = new td8(q28.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(og3 og3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        td8 td8Var = this.g;
        td8Var.K(27);
        try {
            z2 = og3Var.e(td8Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && td8Var.C() == 1332176723) {
            if (td8Var.A() == 0) {
                this.a = td8Var.A();
                this.b = td8Var.p();
                td8Var.r();
                td8Var.r();
                td8Var.r();
                ?? A = td8Var.A();
                this.c = A;
                this.d = A + 27;
                td8Var.K(A);
                try {
                    z3 = og3Var.e(td8Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = td8Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw wd8.d("unsupported bit stream revision");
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
    
        if (r9.i(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(og3 og3Var, long j) {
        boolean z;
        v2h.f(og3Var.d == og3Var.h());
        td8 td8Var = this.g;
        td8Var.K(4);
        while (true) {
            if (j != -1 && og3Var.d + 4 >= j) {
                break;
            }
            try {
                z = og3Var.e(td8Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            td8Var.N(0);
            if (td8Var.C() == 1332176723) {
                og3Var.f = 0;
                return true;
            }
            og3Var.j(1, false);
        }
    }
}
