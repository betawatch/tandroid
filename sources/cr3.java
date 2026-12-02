// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cr3 implements i06 {
    public static final cr3 a = new cr3();
    public static final gr8 b = new gr8("kotlin.Double", fr8.c);

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        kk1 kk1Var = (kk1) ((z31) m30Var.b).c;
        if (m30Var.a) {
            m30Var.k(String.valueOf(doubleValue));
        } else {
            kk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new xz5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) kwe.b(-1, kk1Var.toString())));
        }
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        i7c i7cVar = (i7c) qqfVar.d;
        String k = i7cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            i7c.m(i7cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            i7c.m(i7cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // i06
    public final mda d() {
        return b;
    }
}
