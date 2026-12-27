// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mw3 implements aa6 {
    public static final mw3 a = new mw3();
    public static final p39 b = new p39("kotlin.Double", o39.c);

    @Override // aa6
    public final void b(s50 s50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        wm1 wm1Var = (wm1) ((h61) s50Var.b).c;
        if (s50Var.a) {
            s50Var.k(String.valueOf(doubleValue));
        } else {
            wm1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new p96("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) ezg.b(-1, wm1Var.toString())));
        }
    }

    @Override // aa6
    public final Object c(bsh bshVar) {
        wx6 wx6Var = (wx6) bshVar.d;
        String k = wx6Var.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            wx6.m(wx6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            wx6.m(wx6Var, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // aa6
    public final xqa d() {
        return b;
    }
}
