// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oz implements cl3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oz(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // cl3
    public final void a(u3c u3cVar, u3c u3cVar2, int i) {
        String.valueOf(this.a);
        o94 o94Var = i == 1 ? new o94((byte) 0) : new o94((byte) 3);
        iw6 iw6Var = (iw6) u3cVar.f;
        while (iw6Var != null && iw6Var != u3cVar2) {
            iw6 iw6Var2 = (iw6) iw6Var.f;
            o94Var.b(iw6Var);
            iw6Var = iw6Var2;
        }
        o94Var.g();
        iw6 iw6Var3 = (iw6) u3cVar.f;
        o94Var.f = iw6Var3;
        if (iw6Var3 != null) {
            iw6Var3.e = o94Var;
        }
        o94Var.e = u3cVar;
        u3cVar.f = o94Var;
        iw6 iw6Var4 = (iw6) u3cVar.b;
        o94Var.b = iw6Var4;
        if (((iw6) o94Var.f) == null) {
            iw6Var4.d = o94Var;
        }
    }

    @Override // cl3
    public final char b() {
        return this.a;
    }

    @Override // cl3
    public final int c() {
        return 1;
    }

    @Override // cl3
    public final int d(bl3 bl3Var, bl3 bl3Var2) {
        if (bl3Var.d || bl3Var2.c) {
            int i = bl3Var2.h;
            if (i % 3 != 0 && (bl3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (bl3Var.g < 2 || bl3Var2.g < 2) ? 1 : 2;
    }

    @Override // cl3
    public final char e() {
        return this.a;
    }

    public oz(char c) {
        this.a = c;
    }
}
