// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lk6 {
    public static h46 a(long j, Object obj) {
        h46 h46Var = (h46) euc.h(j, obj);
        if (((t3) h46Var).a) {
            return h46Var;
        }
        int size = h46Var.size();
        id9 h = ((id9) h46Var).h(size == 0 ? 10 : size << 1);
        euc.o(j, obj, h);
        return h;
    }
}
