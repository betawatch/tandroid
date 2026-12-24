// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class me6 {
    public static ly5 a(long j, Object obj) {
        ly5 ly5Var = (ly5) fnc.h(j, obj);
        if (((t3) ly5Var).a) {
            return ly5Var;
        }
        int size = ly5Var.size();
        r79 j2 = ((r79) ly5Var).j(size == 0 ? 10 : size << 1);
        fnc.o(j, obj, j2);
        return j2;
    }
}
