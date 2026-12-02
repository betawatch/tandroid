// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class la6 {
    public static ou5 a(long j, Object obj) {
        ou5 ou5Var = (ou5) ifc.h(j, obj);
        if (((t3) ou5Var).a) {
            return ou5Var;
        }
        int size = ou5Var.size();
        i19 j2 = ((i19) ou5Var).j(size == 0 ? 10 : size << 1);
        ifc.o(j, obj, j2);
        return j2;
    }
}
