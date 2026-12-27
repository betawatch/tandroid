// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class lah {
    public static final ypa a(ypa ypaVar, hoh hohVar) {
        ypaVar.getClass();
        hohVar.getClass();
        if (!g46.a(ypaVar.e(), aqa.b)) {
            return ypaVar.isInline() ? a(ypaVar.i(0), hohVar) : ypaVar;
        }
        kkg.a(ypaVar);
        return ypaVar;
    }

    public static final e9f b(h96 h96Var, ypa ypaVar) {
        ypaVar.getClass();
        e5h e = ypaVar.e();
        if (e instanceof ty8) {
            return e9f.f;
        }
        if (g46.a(e, owb.c)) {
            return e9f.d;
        }
        if (!g46.a(e, owb.d)) {
            return e9f.c;
        }
        ypa a = a(ypaVar.i(0), h96Var.b);
        e5h e2 = a.e();
        if ((e2 instanceof o29) || g46.a(e2, aqa.c)) {
            return e9f.e;
        }
        throw new n96("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
