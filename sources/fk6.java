// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fk6 {
    public static a46 a(long j, Object obj) {
        a46 a46Var = (a46) fde.h(j, obj);
        if (((t3) a46Var).a) {
            return a46Var;
        }
        int size = a46Var.size();
        ed9 h = ((ed9) a46Var).h(size == 0 ? 10 : size << 1);
        fde.o(j, obj, h);
        return h;
    }
}
