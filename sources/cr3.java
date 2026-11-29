// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cr3 implements dz5 {
    public static final cr3 a = new cr3();
    public static final cp8 b = new cp8("kotlin.Double", bp8.c);

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        wk1 wk1Var = (wk1) ((n41) c40Var.b).c;
        if (c40Var.a) {
            c40Var.k(String.valueOf(doubleValue));
        } else {
            wk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new sy5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) rte.b(-1, wk1Var.toString())));
        }
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        e5c e5cVar = (e5c) hofVar.d;
        String k = e5cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            e5c.m(e5cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            e5c.m(e5cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // dz5
    public final hba d() {
        return b;
    }
}
