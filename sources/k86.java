// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k86 {
    public static os5 a(long j, Object obj) {
        os5 os5Var = (os5) ucc.h(j, obj);
        if (((t3) os5Var).a) {
            return os5Var;
        }
        int size = os5Var.size();
        vy8 j2 = ((vy8) os5Var).j(size == 0 ? 10 : size << 1);
        ucc.o(j, obj, j2);
        return j2;
    }
}
