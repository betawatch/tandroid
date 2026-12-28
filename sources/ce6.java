// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ce6 {
    public static oy5 a(long j, Object obj) {
        oy5 oy5Var = (oy5) j5f.h(j, obj);
        if (((t3) oy5Var).a) {
            return oy5Var;
        }
        int size = oy5Var.size();
        h59 h = ((h59) oy5Var).h(size == 0 ? 10 : size << 1);
        j5f.o(j, obj, h);
        return h;
    }
}
