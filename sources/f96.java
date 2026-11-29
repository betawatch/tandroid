// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f96 {
    public static jt5 a(long j, Object obj) {
        jt5 jt5Var = (jt5) fdc.h(j, obj);
        if (((t3) jt5Var).a) {
            return jt5Var;
        }
        int size = jt5Var.size();
        ez8 j2 = ((ez8) jt5Var).j(size == 0 ? 10 : size << 1);
        fdc.o(j, obj, j2);
        return j2;
    }
}
