// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hk6 {
    public static c46 a(long j, Object obj) {
        c46 c46Var = (c46) ree.h(j, obj);
        if (((t3) c46Var).a) {
            return c46Var;
        }
        int size = c46Var.size();
        ee9 h = ((ee9) c46Var).h(size == 0 ? 10 : size << 1);
        ree.o(j, obj, h);
        return h;
    }
}
