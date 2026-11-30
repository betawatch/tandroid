// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class iq3 implements lz5 {
    public static final iq3 a = new iq3();
    public static final bq8 b = new bq8("kotlin.Double", aq8.c);

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        yj1 yj1Var = (yj1) ((o31) c30Var.b).c;
        if (c30Var.a) {
            c30Var.k(String.valueOf(doubleValue));
        } else {
            yj1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new az5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) cve.b(-1, yj1Var.toString())));
        }
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        b6c b6cVar = (b6c) npfVar.d;
        String k = b6cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            b6c.m(b6cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            b6c.m(b6cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // lz5
    public final hca d() {
        return b;
    }
}
