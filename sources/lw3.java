// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lw3 implements y96 {
    public static final lw3 a = new lw3();
    public static final p29 b = new p29("kotlin.Double", o29.c);

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        vm1 vm1Var = (vm1) ((g61) s50Var.b).c;
        if (s50Var.a) {
            s50Var.k(String.valueOf(doubleValue));
        } else {
            vm1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new n96("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) qxg.b(-1, vm1Var.toString())));
        }
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        s4e s4eVar = (s4e) mqhVar.d;
        String k = s4eVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            s4e.m(s4eVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            s4e.m(s4eVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // y96
    public final ypa d() {
        return b;
    }
}
