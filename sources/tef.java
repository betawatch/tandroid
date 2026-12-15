// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class tef {
    public static final rha a(rha rhaVar, wuf wufVar) {
        rhaVar.getClass();
        wufVar.getClass();
        if (!gy5.a(rhaVar.e(), tha.b)) {
            return rhaVar.isInline() ? a(rhaVar.i(0), wufVar) : rhaVar;
        }
        qoe.a(rhaVar);
        return rhaVar;
    }

    public static final oed b(f36 f36Var, rha rhaVar) {
        rhaVar.getClass();
        baf e = rhaVar.e();
        if (e instanceof tr8) {
            return oed.f;
        }
        if (gy5.a(e, aob.c)) {
            return oed.d;
        }
        if (!gy5.a(e, aob.d)) {
            return oed.c;
        }
        rha a = a(rhaVar.i(0), f36Var.b);
        baf e2 = a.e();
        if ((e2 instanceof nv8) || gy5.a(e2, tha.c)) {
            return oed.e;
        }
        throw new l36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
