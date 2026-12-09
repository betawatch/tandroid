// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ad6 {
    public static bx5 a(long j, Object obj) {
        bx5 bx5Var = (bx5) tic.h(j, obj);
        if (((t3) bx5Var).a) {
            return bx5Var;
        }
        int size = bx5Var.size();
        a59 j2 = ((a59) bx5Var).j(size == 0 ? 10 : size << 1);
        tic.o(j, obj, j2);
        return j2;
    }
}
