// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dnb implements kh3 {
    @Override // kh3
    public final void a(yub yubVar, yub yubVar2, int i) {
        cnb cnbVar = new cnb();
        up6 up6Var = (up6) yubVar.f;
        while (up6Var != null && up6Var != yubVar2) {
            up6 up6Var2 = (up6) up6Var.f;
            cnbVar.b(up6Var);
            up6Var = up6Var2;
        }
        cnbVar.g();
        up6 up6Var3 = (up6) yubVar.f;
        cnbVar.f = up6Var3;
        if (up6Var3 != null) {
            up6Var3.e = cnbVar;
        }
        cnbVar.e = yubVar;
        yubVar.f = cnbVar;
        up6 up6Var4 = (up6) yubVar.b;
        cnbVar.b = up6Var4;
        if (((up6) cnbVar.f) == null) {
            up6Var4.d = cnbVar;
        }
    }

    @Override // kh3
    public final char b() {
        return '~';
    }

    @Override // kh3
    public final int c() {
        return 2;
    }

    @Override // kh3
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        return (jh3Var.g < 2 || jh3Var2.g < 2) ? 0 : 2;
    }

    @Override // kh3
    public final char e() {
        return '~';
    }
}
