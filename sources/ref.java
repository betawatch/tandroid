// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class ref {
    public static final pha a(pha phaVar, uuf uufVar) {
        phaVar.getClass();
        uufVar.getClass();
        if (!ey5.a(phaVar.e(), rha.b)) {
            return phaVar.isInline() ? a(phaVar.i(0), uufVar) : phaVar;
        }
        ooe.a(phaVar);
        return phaVar;
    }

    public static final med b(d36 d36Var, pha phaVar) {
        phaVar.getClass();
        z9f e = phaVar.e();
        if (e instanceof rr8) {
            return med.f;
        }
        if (ey5.a(e, ynb.c)) {
            return med.d;
        }
        if (!ey5.a(e, ynb.d)) {
            return med.c;
        }
        pha a = a(phaVar.i(0), d36Var.b);
        z9f e2 = a.e();
        if ((e2 instanceof lv8) || ey5.a(e2, rha.c)) {
            return med.e;
        }
        throw new j36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
