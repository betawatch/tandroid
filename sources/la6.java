// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class la6 {
    public static pu5 a(long j, Object obj) {
        pu5 pu5Var = (pu5) gfc.h(j, obj);
        if (((t3) pu5Var).a) {
            return pu5Var;
        }
        int size = pu5Var.size();
        h19 j2 = ((h19) pu5Var).j(size == 0 ? 10 : size << 1);
        gfc.o(j, obj, j2);
        return j2;
    }
}
