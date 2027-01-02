// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sy implements gf3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sy(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // gf3
    public final void a(ure ureVar, ure ureVar2, int i) {
        String.valueOf(this.a);
        e24 e24Var = i == 1 ? new e24((byte) 0) : new e24((byte) 3);
        wk6 wk6Var = (wk6) ureVar.f;
        while (wk6Var != null && wk6Var != ureVar2) {
            wk6 wk6Var2 = (wk6) wk6Var.f;
            e24Var.b(wk6Var);
            wk6Var = wk6Var2;
        }
        e24Var.g();
        wk6 wk6Var3 = (wk6) ureVar.f;
        e24Var.f = wk6Var3;
        if (wk6Var3 != null) {
            wk6Var3.e = e24Var;
        }
        e24Var.e = ureVar;
        ureVar.f = e24Var;
        wk6 wk6Var4 = (wk6) ureVar.b;
        e24Var.b = wk6Var4;
        if (((wk6) e24Var.f) == null) {
            wk6Var4.d = e24Var;
        }
    }

    @Override // gf3
    public final char b() {
        return this.a;
    }

    @Override // gf3
    public final int c() {
        return 1;
    }

    @Override // gf3
    public final int d(ff3 ff3Var, ff3 ff3Var2) {
        if (ff3Var.d || ff3Var2.c) {
            int i = ff3Var2.h;
            if (i % 3 != 0 && (ff3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (ff3Var.g < 2 || ff3Var2.g < 2) ? 1 : 2;
    }

    @Override // gf3
    public final char e() {
        return this.a;
    }

    public sy(char c) {
        this.a = c;
    }
}
