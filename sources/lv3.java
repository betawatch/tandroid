// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lv3 implements a96 {
    public static final lv3 a = new lv3();
    public static final h29 b = new h29("kotlin.Double", g29.c);

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        em1 em1Var = (em1) ((n51) u40Var.b).c;
        if (u40Var.a) {
            u40Var.k(String.valueOf(doubleValue));
        } else {
            em1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new p86("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) edf.b(-1, em1Var.toString())));
        }
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        sw6 sw6Var = (sw6) i6gVar.d;
        String k = sw6Var.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            sw6.m(sw6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            sw6.m(sw6Var, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // a96
    public final opa d() {
        return b;
    }
}
