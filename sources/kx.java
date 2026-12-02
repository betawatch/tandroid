// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
    public final void a(vpb vpbVar, vpb vpbVar2, int i) {
        String.valueOf(this.a);
        x34 x34Var = i == 1 ? new x34((byte) 0) : new x34((byte) 3);
        em6 em6Var = (em6) vpbVar.f;
        while (em6Var != null && em6Var != vpbVar2) {
            em6 em6Var2 = (em6) em6Var.f;
            x34Var.b(em6Var);
            em6Var = em6Var2;
        }
        x34Var.g();
        em6 em6Var3 = (em6) vpbVar.f;
        x34Var.f = em6Var3;
        if (em6Var3 != null) {
            em6Var3.e = x34Var;
        }
        x34Var.e = vpbVar;
        vpbVar.f = x34Var;
        em6 em6Var4 = (em6) vpbVar.b;
        x34Var.b = em6Var4;
        if (((em6) x34Var.f) == null) {
            em6Var4.d = x34Var;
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
