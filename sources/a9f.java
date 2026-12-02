// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class a9f {
    public static final mda a(mda mdaVar, kpf kpfVar) {
        mdaVar.getClass();
        kpfVar.getClass();
        if (!uu5.a(mdaVar.e(), oda.b)) {
            return mdaVar.isInline() ? a(mdaVar.i(0), kpfVar) : mdaVar;
        }
        aae.a(mdaVar);
        return mdaVar;
    }

    public static final e9d b(rz5 rz5Var, mda mdaVar) {
        mdaVar.getClass();
        k4f e = mdaVar.e();
        if (e instanceof nn8) {
            return e9d.f;
        }
        if (uu5.a(e, xib.c)) {
            return e9d.d;
        }
        if (!uu5.a(e, xib.d)) {
            return e9d.c;
        }
        mda a = a(mdaVar.i(0), rz5Var.b);
        k4f e2 = a.e();
        if ((e2 instanceof fr8) || uu5.a(e2, oda.c)) {
            return e9d.e;
        }
        throw new xz5("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
