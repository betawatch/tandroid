// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lx implements bf3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // bf3
    public final void a(nob nobVar, nob nobVar2, int i) {
        String.valueOf(this.a);
        b34 b34Var = i == 1 ? new b34((byte) 0) : new b34((byte) 3);
        hl6 hl6Var = (hl6) nobVar.f;
        while (hl6Var != null && hl6Var != nobVar2) {
            hl6 hl6Var2 = (hl6) hl6Var.f;
            b34Var.b(hl6Var);
            hl6Var = hl6Var2;
        }
        b34Var.g();
        hl6 hl6Var3 = (hl6) nobVar.f;
        b34Var.f = hl6Var3;
        if (hl6Var3 != null) {
            hl6Var3.e = b34Var;
        }
        b34Var.e = nobVar;
        nobVar.f = b34Var;
        hl6 hl6Var4 = (hl6) nobVar.b;
        b34Var.b = hl6Var4;
        if (((hl6) b34Var.f) == null) {
            hl6Var4.d = b34Var;
        }
    }

    @Override // bf3
    public final char b() {
        return this.a;
    }

    @Override // bf3
    public final int c() {
        return 1;
    }

    @Override // bf3
    public final int d(af3 af3Var, af3 af3Var2) {
        if (af3Var.d || af3Var2.c) {
            int i = af3Var2.h;
            if (i % 3 != 0 && (af3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (af3Var.g < 2 || af3Var2.g < 2) ? 1 : 2;
    }

    @Override // bf3
    public final char e() {
        return this.a;
    }

    public lx(char c) {
        this.a = c;
    }
}
