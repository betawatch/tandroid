// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class tbf {
    public static final ifa a(ifa ifaVar, yrf yrfVar) {
        ifaVar.getClass();
        yrfVar.getClass();
        if (!yv5.a(ifaVar.e(), kfa.b)) {
            return ifaVar.isInline() ? a(ifaVar.i(0), yrfVar) : ifaVar;
        }
        oce.a(ifaVar);
        return ifaVar;
    }

    public static final rbd b(w06 w06Var, ifa ifaVar) {
        ifaVar.getClass();
        c7f e = ifaVar.e();
        if (e instanceof kp8) {
            return rbd.f;
        }
        if (yv5.a(e, dlb.c)) {
            return rbd.d;
        }
        if (!yv5.a(e, dlb.d)) {
            return rbd.c;
        }
        ifa a = a(ifaVar.i(0), w06Var.b);
        c7f e2 = a.e();
        if ((e2 instanceof et8) || yv5.a(e2, kfa.c)) {
            return rbd.e;
        }
        throw new c16("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
