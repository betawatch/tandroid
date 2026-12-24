// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class me6 {
    public static ly5 a(long j, Object obj) {
        ly5 ly5Var = (ly5) fnc.h(j, obj);
        if (((t3) ly5Var).a) {
            return ly5Var;
        }
        int size = ly5Var.size();
        r79 j2 = ((r79) ly5Var).j(size == 0 ? 10 : size << 1);
        fnc.o(j, obj, j2);
        return j2;
    }
}
