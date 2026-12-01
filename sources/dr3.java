// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dr3 implements j06 {
    public static final dr3 a = new dr3();
    public static final fr8 b = new fr8("kotlin.Double", er8.c);

    @Override // j06
    public final void b(m30 m30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        kk1 kk1Var = (kk1) ((z31) m30Var.b).c;
        if (m30Var.a) {
            m30Var.k(String.valueOf(doubleValue));
        } else {
            kk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new yz5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) jwe.b(-1, kk1Var.toString())));
        }
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        g7c g7cVar = (g7c) pqfVar.d;
        String k = g7cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            g7c.m(g7cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            g7c.m(g7cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // j06
    public final lda d() {
        return b;
    }
}
