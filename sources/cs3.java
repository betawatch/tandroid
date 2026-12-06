// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cs3 implements s16 {
    public static final cs3 a = new cs3();
    public static final lt8 b = new lt8("kotlin.Double", kt8.c);

    @Override // s16
    public final void b(f40 f40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        dl1 dl1Var = (dl1) ((r41) f40Var.b).c;
        if (f40Var.a) {
            f40Var.k(String.valueOf(doubleValue));
        } else {
            dl1Var.c(String.valueOf(doubleValue));
        }
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            throw new h16("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) cze.b(-1, dl1Var.toString())));
        }
    }

    @Override // s16
    public final Object c(ktf ktfVar) {
        v9c v9cVar = (v9c) ktfVar.d;
        String k = v9cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            v9c.m(v9cVar, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            v9c.m(v9cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override // s16
    public final tfa d() {
        return b;
    }
}
