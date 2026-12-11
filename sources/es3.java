// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class es3 implements v26 {
    public static final es3 a = new es3();
    public static final iu8 b = new iu8("kotlin.Double", hu8.c);

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        fl1 fl1Var = (fl1) ((w41) k40Var.b).c;
        if (k40Var.a) {
            k40Var.k(String.valueOf(doubleValue));
        } else {
            fl1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new k26("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) pze.b(-1, fl1Var.toString())));
        }
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        jac jacVar = (jac) vtfVar.d;
        String k = jacVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            jac.m(jacVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            jac.m(jacVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // v26
    public final gga d() {
        return b;
    }
}
