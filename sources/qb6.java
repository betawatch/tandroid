// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qb6 {
    public static sv5 a(long j, Object obj) {
        sv5 sv5Var = (sv5) shc.h(j, obj);
        if (((t3) sv5Var).a) {
            return sv5Var;
        }
        int size = sv5Var.size();
        g39 j2 = ((g39) sv5Var).j(size == 0 ? 10 : size << 1);
        shc.o(j, obj, j2);
        return j2;
    }
}
