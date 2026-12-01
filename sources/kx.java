// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kx implements vf3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // vf3
    public final void a(tpb tpbVar, tpb tpbVar2, int i) {
        String.valueOf(this.a);
        y34 y34Var = i == 1 ? new y34((byte) 0) : new y34((byte) 3);
        fm6 fm6Var = (fm6) tpbVar.f;
        while (fm6Var != null && fm6Var != tpbVar2) {
            fm6 fm6Var2 = (fm6) fm6Var.f;
            y34Var.b(fm6Var);
            fm6Var = fm6Var2;
        }
        y34Var.g();
        fm6 fm6Var3 = (fm6) tpbVar.f;
        y34Var.f = fm6Var3;
        if (fm6Var3 != null) {
            fm6Var3.e = y34Var;
        }
        y34Var.e = tpbVar;
        tpbVar.f = y34Var;
        fm6 fm6Var4 = (fm6) tpbVar.b;
        y34Var.b = fm6Var4;
        if (((fm6) y34Var.f) == null) {
            fm6Var4.d = y34Var;
        }
    }

    @Override // vf3
    public final char b() {
        return this.a;
    }

    @Override // vf3
    public final int c() {
        return 1;
    }

    @Override // vf3
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        if (uf3Var.d || uf3Var2.c) {
            int i = uf3Var2.h;
            if (i % 3 != 0 && (uf3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (uf3Var.g < 2 || uf3Var2.g < 2) ? 1 : 2;
    }

    @Override // vf3
    public final char e() {
        return this.a;
    }

    public kx(char c) {
        this.a = c;
    }
}
