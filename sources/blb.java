// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class blb implements ai3 {
    @Override // ai3
    public final void a(rfe rfeVar, rfe rfeVar2, int i) {
        alb albVar = new alb();
        wp6 wp6Var = (wp6) rfeVar.f;
        while (wp6Var != null && wp6Var != rfeVar2) {
            wp6 wp6Var2 = (wp6) wp6Var.f;
            albVar.b(wp6Var);
            wp6Var = wp6Var2;
        }
        albVar.g();
        wp6 wp6Var3 = (wp6) rfeVar.f;
        albVar.f = wp6Var3;
        if (wp6Var3 != null) {
            wp6Var3.e = albVar;
        }
        albVar.e = rfeVar;
        rfeVar.f = albVar;
        wp6 wp6Var4 = (wp6) rfeVar.b;
        albVar.b = wp6Var4;
        if (((wp6) albVar.f) == null) {
            wp6Var4.d = albVar;
        }
    }

    @Override // ai3
    public final char b() {
        return '~';
    }

    @Override // ai3
    public final int c() {
        return 2;
    }

    @Override // ai3
    public final int d(zh3 zh3Var, zh3 zh3Var2) {
        return (zh3Var.g < 2 || zh3Var2.g < 2) ? 0 : 2;
    }

    @Override // ai3
    public final char e() {
        return '~';
    }
}
