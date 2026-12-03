// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
