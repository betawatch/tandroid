// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lq3 implements ry5 {
    public static final lq3 a = new lq3();
    public static final to8 b = new to8("kotlin.Double", so8.c);

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        mk1 mk1Var = (mk1) ((n41) x40Var.b).c;
        if (x40Var.a) {
            x40Var.k(String.valueOf(doubleValue));
        } else {
            mk1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new gy5("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) t1i.b(-1, mk1Var.toString())));
        }
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        hm6 hm6Var = (hm6) gtiVar.d;
        String p = hm6Var.p();
        try {
            double parseDouble = Double.parseDouble(p);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            hm6.s(hm6Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            hm6.s(hm6Var, "Failed to parse type 'double' for input '" + p + '\'', 0, 6);
            throw null;
        }
    }

    @Override // ry5
    public final u7a d() {
        return b;
    }
}
