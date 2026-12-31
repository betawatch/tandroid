// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dfi {
    public static final hca a(hca hcaVar, ojh ojhVar) {
        hcaVar.getClass();
        ojhVar.getClass();
        if (!lv5.a(hcaVar.e(), jca.b)) {
            return hcaVar.isInline() ? a(hcaVar.i(0), ojhVar) : hcaVar;
        }
        dqh.a(hcaVar);
        return hcaVar;
    }

    public static final ncg b(c06 c06Var, hca hcaVar) {
        hcaVar.getClass();
        z8i e = hcaVar.e();
        if (e instanceof eo8) {
            return ncg.f;
        }
        if (lv5.a(e, pgb.c)) {
            return ncg.d;
        }
        if (!lv5.a(e, pgb.d)) {
            return ncg.c;
        }
        hca a = a(hcaVar.i(0), c06Var.b);
        z8i e2 = a.e();
        if ((e2 instanceof vr8) || lv5.a(e2, jca.c)) {
            return ncg.e;
        }
        throw new i06("Value of type '" + a.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
