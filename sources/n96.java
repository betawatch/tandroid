// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n96 {
    public static rt5 a(long j, Object obj) {
        rt5 rt5Var = (rt5) bec.h(j, obj);
        if (((t3) rt5Var).a) {
            return rt5Var;
        }
        int size = rt5Var.size();
        e09 j2 = ((e09) rt5Var).j(size == 0 ? 10 : size << 1);
        bec.o(j, obj, j2);
        return j2;
    }
}
