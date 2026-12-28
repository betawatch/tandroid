// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class u2i {
    public static final uga a(uga ugaVar, dm5 dm5Var) {
        ugaVar.getClass();
        dm5Var.getClass();
        if (!uy5.a(ugaVar.e(), wga.b)) {
            return ugaVar.isInline() ? a(ugaVar.i(0), dm5Var) : ugaVar;
        }
        idh.a(ugaVar);
        return ugaVar;
    }

    public static final d1g b(m36 m36Var, uga ugaVar) {
        ugaVar.getClass();
        gxh e = ugaVar.e();
        if (e instanceof jr8) {
            return d1g.f;
        }
        if (uy5.a(e, ylb.c)) {
            return d1g.d;
        }
        if (!uy5.a(e, ylb.d)) {
            return d1g.c;
        }
        uga a = a(ugaVar.i(0), m36Var.b);
        gxh e2 = a.e();
        if ((e2 instanceof bv8) || uy5.a(e2, wga.c)) {
            return d1g.e;
        }
        throw new s36("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
