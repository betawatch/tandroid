// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class la6 {
    public static ou5 a(long j, Object obj) {
        ou5 ou5Var = (ou5) ifc.h(j, obj);
        if (((t3) ou5Var).a) {
            return ou5Var;
        }
        int size = ou5Var.size();
        i19 j2 = ((i19) ou5Var).j(size == 0 ? 10 : size << 1);
        ifc.o(j, obj, j2);
        return j2;
    }
}
