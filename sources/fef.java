// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class fef {
    public static final lha a(lha lhaVar, iuf iufVar) {
        lhaVar.getClass();
        iufVar.getClass();
        if (!by5.a(lhaVar.e(), nha.b)) {
            return lhaVar.isInline() ? a(lhaVar.i(0), iufVar) : lhaVar;
        }
        coe.a(lhaVar);
        return lhaVar;
    }

    public static final bed b(a36 a36Var, lha lhaVar) {
        lhaVar.getClass();
        n9f e = lhaVar.e();
        if (e instanceof nr8) {
            return bed.f;
        }
        if (by5.a(e, onb.c)) {
            return bed.d;
        }
        if (!by5.a(e, onb.d)) {
            return bed.c;
        }
        lha a = a(lhaVar.i(0), a36Var.b);
        n9f e2 = a.e();
        if ((e2 instanceof hv8) || by5.a(e2, nha.c)) {
            return bed.e;
        }
        throw new g36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
