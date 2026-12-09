// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ucf {
    public static final oga a(oga ogaVar, xsf xsfVar) {
        ogaVar.getClass();
        xsfVar.getClass();
        if (!hx5.a(ogaVar.e(), qga.b)) {
            return ogaVar.isInline() ? a(ogaVar.i(0), xsfVar) : ogaVar;
        }
        mde.a(ogaVar);
        return ogaVar;
    }

    public static final qcd b(g26 g26Var, oga ogaVar) {
        ogaVar.getClass();
        b8f e = ogaVar.e();
        if (e instanceof xq8) {
            return qcd.f;
        }
        if (hx5.a(e, hmb.c)) {
            return qcd.d;
        }
        if (!hx5.a(e, hmb.d)) {
            return qcd.c;
        }
        oga a = a(ogaVar.i(0), g26Var.b);
        b8f e2 = a.e();
        if ((e2 instanceof qu8) || hx5.a(e2, qga.c)) {
            return qcd.e;
        }
        throw new m26("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
