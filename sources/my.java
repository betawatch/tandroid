// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class my implements yf3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public my(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // yf3
    public final void a(rnb rnbVar, rnb rnbVar2, int i) {
        String.valueOf(this.a);
        u34 u34Var = i == 1 ? new u34((byte) 0) : new u34((byte) 3);
        yk6 yk6Var = (yk6) rnbVar.f;
        while (yk6Var != null && yk6Var != rnbVar2) {
            yk6 yk6Var2 = (yk6) yk6Var.f;
            u34Var.b(yk6Var);
            yk6Var = yk6Var2;
        }
        u34Var.g();
        yk6 yk6Var3 = (yk6) rnbVar.f;
        u34Var.f = yk6Var3;
        if (yk6Var3 != null) {
            yk6Var3.e = u34Var;
        }
        u34Var.e = rnbVar;
        rnbVar.f = u34Var;
        yk6 yk6Var4 = (yk6) rnbVar.b;
        u34Var.b = yk6Var4;
        if (((yk6) u34Var.f) == null) {
            yk6Var4.d = u34Var;
        }
    }

    @Override // yf3
    public final char b() {
        return this.a;
    }

    @Override // yf3
    public final int c() {
        return 1;
    }

    @Override // yf3
    public final int d(xf3 xf3Var, xf3 xf3Var2) {
        if (xf3Var.d || xf3Var2.c) {
            int i = xf3Var2.h;
            if (i % 3 != 0 && (xf3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (xf3Var.g < 2 || xf3Var2.g < 2) ? 1 : 2;
    }

    @Override // yf3
    public final char e() {
        return this.a;
    }

    public my(char c) {
        this.a = c;
    }
}
