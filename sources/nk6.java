// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nk6 {
    public static k46 a(long j, Object obj) {
        k46 k46Var = (k46) nvc.h(j, obj);
        if (((t3) k46Var).a) {
            return k46Var;
        }
        int size = k46Var.size();
        he9 h = ((he9) k46Var).h(size == 0 ? 10 : size << 1);
        nvc.o(j, obj, h);
        return h;
    }
}
