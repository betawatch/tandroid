// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
