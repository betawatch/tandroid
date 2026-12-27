// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class obh {
    public static final xqa a(xqa xqaVar, wph wphVar) {
        xqaVar.getClass();
        wphVar.getClass();
        if (!i46.a(xqaVar.e(), zqa.b)) {
            return xqaVar.isInline() ? a(xqaVar.i(0), wphVar) : xqaVar;
        }
        ulg.a(xqaVar);
        return xqaVar;
    }

    public static final taf b(j96 j96Var, xqa xqaVar) {
        xqaVar.getClass();
        q6h e = xqaVar.e();
        if (e instanceof tz8) {
            return taf.f;
        }
        if (i46.a(e, mxb.c)) {
            return taf.d;
        }
        if (!i46.a(e, mxb.d)) {
            return taf.c;
        }
        xqa a = a(xqaVar.i(0), j96Var.b);
        q6h e2 = a.e();
        if ((e2 instanceof o39) || i46.a(e2, zqa.c)) {
            return taf.e;
        }
        throw new p96("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
