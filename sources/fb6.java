// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fb6 {
    public static jv5 a(long j, Object obj) {
        jv5 jv5Var = (jv5) dgc.h(j, obj);
        if (((t3) jv5Var).a) {
            return jv5Var;
        }
        int size = jv5Var.size();
        z19 j2 = ((z19) jv5Var).j(size == 0 ? 10 : size << 1);
        dgc.o(j, obj, j2);
        return j2;
    }
}
