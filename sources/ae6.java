// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ae6 {
    public static ay5 a(long j, Object obj) {
        ay5 ay5Var = (ay5) nkc.h(j, obj);
        if (((t3) ay5Var).a) {
            return ay5Var;
        }
        int size = ay5Var.size();
        x59 j2 = ((x59) ay5Var).j(size == 0 ? 10 : size << 1);
        nkc.o(j, obj, j2);
        return j2;
    }
}
