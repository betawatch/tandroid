// default package

import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class su7 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[jq7.d4];
    public final r18 g = new r18(jq7.d4);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(ab3 ab3Var, boolean z) {
        boolean z2;
        boolean z3;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        r18 r18Var = this.g;
        r18Var.K(27);
        try {
            z2 = ab3Var.j(r18Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && r18Var.C() == 1332176723) {
            if (r18Var.A() == 0) {
                this.a = r18Var.A();
                this.b = r18Var.p();
                r18Var.r();
                r18Var.r();
                r18Var.r();
                ?? A = r18Var.A();
                this.c = A;
                this.d = A + 27;
                r18Var.K(A);
                try {
                    z3 = ab3Var.j(r18Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.c; i++) {
                        int A2 = r18Var.A();
                        this.f[i] = A2;
                        this.e += A2;
                    }
                    return true;
                }
            } else if (!z) {
                throw u18.d("unsupported bit stream revision");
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
    public final boolean b(ab3 ab3Var, long j) {
        boolean z;
        d7i.f(ab3Var.d == ab3Var.k());
        r18 r18Var = this.g;
        r18Var.K(4);
        while (true) {
            if (j != -1 && ab3Var.d + 4 >= j) {
                break;
            }
            try {
                z = ab3Var.j(r18Var.a, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            r18Var.N(0);
            if (r18Var.C() == 1332176723) {
                ab3Var.f = 0;
                return true;
            }
            ab3Var.h(1, false);
        }
    }
}
