// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ej6 {
    public static d36 a(long j, Object obj) {
        d36 d36Var = (d36) ftc.h(j, obj);
        if (((t3) d36Var).a) {
            return d36Var;
        }
        int size = d36Var.size();
        pc9 j2 = ((pc9) d36Var).j(size == 0 ? 10 : size << 1);
        ftc.o(j, obj, j2);
        return j2;
    }
}
