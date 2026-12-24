// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sw3 implements ia6 {
    public static final sw3 a = new sw3();
    public static final u39 b = new u39("kotlin.Double", t39.c);

    @Override // ia6
    public final void b(u50 u50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        cn1 cn1Var = (cn1) ((n61) u50Var.b).c;
        if (u50Var.a) {
            u50Var.k(String.valueOf(doubleValue));
        } else {
            cn1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new x96("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) rff.b(-1, cn1Var.toString())));
        }
    }

    @Override // ia6
    public final Object c(u8g u8gVar) {
        dy6 dy6Var = (dy6) u8gVar.d;
        String k = dy6Var.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            dy6.m(dy6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            dy6.m(dy6Var, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // ia6
    public final fra d() {
        return b;
    }
}
