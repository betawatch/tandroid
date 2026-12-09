// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gs3 implements x26 {
    public static final gs3 a = new gs3();
    public static final ru8 b = new ru8("kotlin.Double", qu8.c);

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        il1 il1Var = (il1) ((w41) k40Var.b).c;
        if (k40Var.a) {
            k40Var.k(String.valueOf(doubleValue));
        } else {
            il1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new m26("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) yze.b(-1, il1Var.toString())));
        }
    }

    @Override // x26
    public final Object c(duf dufVar) {
        pac pacVar = (pac) dufVar.d;
        String k = pacVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            pac.m(pacVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            pac.m(pacVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // x26
    public final oga d() {
        return b;
    }
}
