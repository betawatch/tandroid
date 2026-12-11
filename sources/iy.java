// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class iy implements yg3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public iy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // yg3
    public final void a(zsb zsbVar, zsb zsbVar2, int i) {
        String.valueOf(this.a);
        z44 z44Var = i == 1 ? new z44((byte) 0) : new z44((byte) 3);
        uo6 uo6Var = (uo6) zsbVar.f;
        while (uo6Var != null && uo6Var != zsbVar2) {
            uo6 uo6Var2 = (uo6) uo6Var.f;
            z44Var.b(uo6Var);
            uo6Var = uo6Var2;
        }
        z44Var.g();
        uo6 uo6Var3 = (uo6) zsbVar.f;
        z44Var.f = uo6Var3;
        if (uo6Var3 != null) {
            uo6Var3.e = z44Var;
        }
        z44Var.e = zsbVar;
        zsbVar.f = z44Var;
        uo6 uo6Var4 = (uo6) zsbVar.b;
        z44Var.b = uo6Var4;
        if (((uo6) z44Var.f) == null) {
            uo6Var4.d = z44Var;
        }
    }

    @Override // yg3
    public final char b() {
        return this.a;
    }

    @Override // yg3
    public final int c() {
        return 1;
    }

    @Override // yg3
    public final int d(xg3 xg3Var, xg3 xg3Var2) {
        if (xg3Var.d || xg3Var2.c) {
            int i = xg3Var2.h;
            if (i % 3 != 0 && (xg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (xg3Var.g < 2 || xg3Var2.g < 2) ? 1 : 2;
    }

    @Override // yg3
    public final char e() {
        return this.a;
    }

    public iy(char c) {
        this.a = c;
    }
}
