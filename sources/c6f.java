// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class c6f {
    public static final bba a(bba bbaVar, pmf pmfVar) {
        bbaVar.getClass();
        pmfVar.getClass();
        if (!us5.a(bbaVar.e(), dba.b)) {
            return bbaVar.isInline() ? a(bbaVar.i(0), pmfVar) : bbaVar;
        }
        k1e.a(bbaVar);
        return bbaVar;
    }

    public static final h6d b(rx5 rx5Var, bba bbaVar) {
        bbaVar.getClass();
        m1f e = bbaVar.e();
        if (e instanceof xk8) {
            return h6d.f;
        }
        if (us5.a(e, kgb.c)) {
            return h6d.d;
        }
        if (!us5.a(e, kgb.d)) {
            return h6d.c;
        }
        bba a = a(bbaVar.i(0), rx5Var.b);
        m1f e2 = a.e();
        if ((e2 instanceof so8) || us5.a(e2, dba.c)) {
            return h6d.e;
        }
        throw new xx5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
