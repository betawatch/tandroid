// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mcf {
    public static final gga a(gga ggaVar, psf psfVar) {
        ggaVar.getClass();
        psfVar.getClass();
        if (!fx5.a(ggaVar.e(), iga.b)) {
            return ggaVar.isInline() ? a(ggaVar.i(0), psfVar) : ggaVar;
        }
        fde.a(ggaVar);
        return ggaVar;
    }

    public static final icd b(e26 e26Var, gga ggaVar) {
        ggaVar.getClass();
        s7f e = ggaVar.e();
        if (e instanceof nq8) {
            return icd.f;
        }
        if (fx5.a(e, cmb.c)) {
            return icd.d;
        }
        if (!fx5.a(e, cmb.d)) {
            return icd.c;
        }
        gga a = a(ggaVar.i(0), e26Var.b);
        s7f e2 = a.e();
        if ((e2 instanceof hu8) || fx5.a(e2, iga.c)) {
            return icd.e;
        }
        throw new k26("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
