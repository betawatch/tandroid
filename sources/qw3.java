// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qw3 implements fa6 {
    public static final qw3 a = new qw3();
    public static final u29 b = new u29("kotlin.Double", t29.c);

    @Override // fa6
    public final void b(u50 u50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        an1 an1Var = (an1) ((l61) u50Var.b).c;
        if (u50Var.a) {
            u50Var.k(String.valueOf(doubleValue));
        } else {
            an1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new u96("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) pef.b(-1, an1Var.toString())));
        }
    }

    @Override // fa6
    public final Object c(l7g l7gVar) {
        rlc rlcVar = (rlc) l7gVar.d;
        String k = rlcVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            rlc.m(rlcVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            rlc.m(rlcVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // fa6
    public final fqa d() {
        return b;
    }
}
