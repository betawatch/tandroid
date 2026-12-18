// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ppf {
    public static final opa a(opa opaVar, e4g e4gVar) {
        opaVar.getClass();
        e4gVar.getClass();
        if (!j36.a(opaVar.e(), qpa.b)) {
            return opaVar.isInline() ? a(opaVar.i(0), e4gVar) : opaVar;
        }
        sze.a(opaVar);
        return opaVar;
    }

    public static final zod b(j86 j86Var, opa opaVar) {
        opaVar.getClass();
        skf e = opaVar.e();
        if (e instanceof ky8) {
            return zod.f;
        }
        if (j36.a(e, svb.c)) {
            return zod.d;
        }
        if (!j36.a(e, svb.d)) {
            return zod.c;
        }
        opa a = a(opaVar.i(0), j86Var.b);
        skf e2 = a.e();
        if ((e2 instanceof g29) || j36.a(e2, qpa.c)) {
            return zod.e;
        }
        throw new p86("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
