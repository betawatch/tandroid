// default package

import java.io.EOFException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q18 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[ex7.d4];
    public final r88 g = new r88(ex7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(td3 td3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        r88 r88Var = this.g;
        r88Var.K(27);
        try {
            z2 = td3Var.i(r88Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && r88Var.C() == 1332176723) {
            if (r88Var.A() == 0) {
                this.a = r88Var.A();
                this.b = r88Var.p();
                r88Var.r();
                r88Var.r();
                r88Var.r();
                ?? A = r88Var.A();
                this.c = A;
                this.d = A + 27;
                r88Var.K(A);
                try {
                    z3 = td3Var.i(r88Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = r88Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw u88.d("unsupported bit stream revision");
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
    
        if (r9.f(1) != (-1)) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(td3 td3Var, long j) {
        boolean z;
        wyh.f(td3Var.d == td3Var.l());
        r88 r88Var = this.g;
        r88Var.K(4);
        while (true) {
            if (j != -1 && td3Var.d + 4 >= j) {
                break;
            }
            try {
                z = td3Var.i(r88Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            r88Var.N(0);
            if (r88Var.C() == 1332176723) {
                td3Var.f = 0;
                return true;
            }
            td3Var.h(1, false);
        }
    }
}
