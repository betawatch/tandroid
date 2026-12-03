// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class eb6 {
    public static iv5 a(long j, Object obj) {
        iv5 iv5Var = (iv5) cgc.h(j, obj);
        if (((t3) iv5Var).a) {
            return iv5Var;
        }
        int size = iv5Var.size();
        y19 j2 = ((y19) iv5Var).j(size == 0 ? 10 : size << 1);
        cgc.o(j, obj, j2);
        return j2;
    }
}
