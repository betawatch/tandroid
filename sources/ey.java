// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ey implements ug3 {
    public final char a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ey(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // ug3
    public final void a(isb isbVar, isb isbVar2, int i) {
        String.valueOf(this.a);
        x44 x44Var = i == 1 ? new x44((byte) 0) : new x44((byte) 3);
        pn6 pn6Var = (pn6) isbVar.f;
        while (pn6Var != null && pn6Var != isbVar2) {
            pn6 pn6Var2 = (pn6) pn6Var.f;
            x44Var.b(pn6Var);
            pn6Var = pn6Var2;
        }
        x44Var.g();
        pn6 pn6Var3 = (pn6) isbVar.f;
        x44Var.f = pn6Var3;
        if (pn6Var3 != null) {
            pn6Var3.e = x44Var;
        }
        x44Var.e = isbVar;
        isbVar.f = x44Var;
        pn6 pn6Var4 = (pn6) isbVar.b;
        x44Var.b = pn6Var4;
        if (((pn6) x44Var.f) == null) {
            pn6Var4.d = x44Var;
        }
    }

    @Override // ug3
    public final char b() {
        return this.a;
    }

    @Override // ug3
    public final int c() {
        return 1;
    }

    @Override // ug3
    public final int d(tg3 tg3Var, tg3 tg3Var2) {
        if (tg3Var.d || tg3Var2.c) {
            int i = tg3Var2.h;
            if (i % 3 != 0 && (tg3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        return (tg3Var.g < 2 || tg3Var2.g < 2) ? 1 : 2;
    }

    @Override // ug3
    public final char e() {
        return this.a;
    }

    public ey(char c) {
        this.a = c;
    }
}
