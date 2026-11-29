// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class o6f {
    public static final hba a(hba hbaVar, bnf bnfVar) {
        hbaVar.getClass();
        bnfVar.getClass();
        if (!pt5.a(hbaVar.e(), jba.b)) {
            return hbaVar.isInline() ? a(hbaVar.i(0), bnfVar) : hbaVar;
        }
        d2e.a(hbaVar);
        return hbaVar;
    }

    public static final u6d b(my5 my5Var, hba hbaVar) {
        hbaVar.getClass();
        y1f e = hbaVar.e();
        if (e instanceof hl8) {
            return u6d.f;
        }
        if (pt5.a(e, ugb.c)) {
            return u6d.d;
        }
        if (!pt5.a(e, ugb.d)) {
            return u6d.c;
        }
        hba a = a(hbaVar.i(0), my5Var.b);
        y1f e2 = a.e();
        if ((e2 instanceof bp8) || pt5.a(e2, jba.c)) {
            return u6d.e;
        }
        throw new sy5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
