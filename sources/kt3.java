// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kt3 implements d46 {
    public static final kt3 a = new kt3();
    public static final cv8 b = new cv8("kotlin.Double", bv8.c);

    @Override // d46
    public final void b(d50 d50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        ll1 ll1Var = (ll1) ((e51) d50Var.b).c;
        if (d50Var.a) {
            d50Var.k(String.valueOf(doubleValue));
        } else {
            ll1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new s36("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) uph.b(-1, ll1Var.toString())));
        }
    }

    @Override // d46
    public final Object c(iii iiiVar) {
        gxe gxeVar = (gxe) iiiVar.d;
        String l = gxeVar.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            gxe.n(gxeVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            gxe.n(gxeVar, "Failed to parse type 'double' for input '" + l + '\'', 0, 6);
            throw null;
        }
    }

    @Override // d46
    public final uga d() {
        return b;
    }
}
