// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fq3 implements iy5 {
    public static final fq3 a = new fq3();
    public static final to8 b = new to8("kotlin.Double", so8.c);

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        yj1 yj1Var = (yj1) ((o31) c30Var.b).c;
        if (c30Var.a) {
            c30Var.k(String.valueOf(doubleValue));
        } else {
            yj1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new xx5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) ete.b(-1, yj1Var.toString())));
        }
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        u4c u4cVar = (u4c) vnfVar.d;
        String k = u4cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            u4c.m(u4cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            u4c.m(u4cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // iy5
    public final bba d() {
        return b;
    }
}
