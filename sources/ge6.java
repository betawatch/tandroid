// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ge6 {
    public static py5 a(long j, Object obj) {
        py5 py5Var = (py5) a9f.h(j, obj);
        if (((t3) py5Var).a) {
            return py5Var;
        }
        int size = py5Var.size();
        z69 h = ((z69) py5Var).h(size == 0 ? 10 : size << 1);
        a9f.o(j, obj, h);
        return h;
    }
}
