// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mz implements wk3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mz(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // wk3
    public final void a(fod fodVar, fod fodVar2, int i) {
        String.valueOf(this.a);
        k94 k94Var = i == 1 ? new k94((byte) 0) : new k94((byte) 3);
        ew6 ew6Var = (ew6) fodVar.f;
        while (ew6Var != null && ew6Var != fodVar2) {
            ew6 ew6Var2 = (ew6) ew6Var.f;
            k94Var.b(ew6Var);
            ew6Var = ew6Var2;
        }
        k94Var.g();
        ew6 ew6Var3 = (ew6) fodVar.f;
        k94Var.f = ew6Var3;
        if (ew6Var3 != null) {
            ew6Var3.e = k94Var;
        }
        k94Var.e = fodVar;
        fodVar.f = k94Var;
        ew6 ew6Var4 = (ew6) fodVar.b;
        k94Var.b = ew6Var4;
        if (((ew6) k94Var.f) == null) {
            ew6Var4.d = k94Var;
        }
    }

    @Override // wk3
    public final char b() {
        return this.a;
    }

    @Override // wk3
    public final int c() {
        return 1;
    }

    @Override // wk3
    public final int d(vk3 vk3Var, vk3 vk3Var2) {
        if (vk3Var.d || vk3Var2.c) {
            int i = vk3Var2.h;
            if (i % 3 != 0 && (vk3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (vk3Var.g < 2 || vk3Var2.g < 2) ? 1 : 2;
    }

    @Override // wk3
    public final char e() {
        return this.a;
    }

    public mz(char c) {
        this.a = c;
    }
}
