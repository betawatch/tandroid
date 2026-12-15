// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class pef {
    public static final oha a(oha ohaVar, suf sufVar) {
        ohaVar.getClass();
        sufVar.getClass();
        if (!dy5.a(ohaVar.e(), qha.b)) {
            return ohaVar.isInline() ? a(ohaVar.i(0), sufVar) : ohaVar;
        }
        moe.a(ohaVar);
        return ohaVar;
    }

    public static final ked b(c36 c36Var, oha ohaVar) {
        ohaVar.getClass();
        x9f e = ohaVar.e();
        if (e instanceof qr8) {
            return ked.f;
        }
        if (dy5.a(e, vnb.c)) {
            return ked.d;
        }
        if (!dy5.a(e, vnb.d)) {
            return ked.c;
        }
        oha a = a(ohaVar.i(0), c36Var.b);
        x9f e2 = a.e();
        if ((e2 instanceof kv8) || dy5.a(e2, qha.c)) {
            return ked.e;
        }
        throw new i36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
