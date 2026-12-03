// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gb6 {
    public static kv5 a(long j, Object obj) {
        kv5 kv5Var = (kv5) dgc.h(j, obj);
        if (((t3) kv5Var).a) {
            return kv5Var;
        }
        int size = kv5Var.size();
        z19 j2 = ((z19) kv5Var).j(size == 0 ? 10 : size << 1);
        dgc.o(j, obj, j2);
        return j2;
    }
}
