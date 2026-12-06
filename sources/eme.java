// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class eme {
    public static mz2 a(mz2 mz2Var, nz2 nz2Var) {
        nz2Var.getClass();
        if (dw5.a(mz2Var.getKey(), nz2Var)) {
            return mz2Var;
        }
        return null;
    }

    public static oz2 b(mz2 mz2Var, nz2 nz2Var) {
        nz2Var.getClass();
        return dw5.a(mz2Var.getKey(), nz2Var) ? c54.a : mz2Var;
    }

    public static oz2 c(mz2 mz2Var, oz2 oz2Var) {
        oz2Var.getClass();
        return oz2Var == c54.a ? mz2Var : (oz2) oz2Var.fold(mz2Var, new so2((byte) 1));
    }
}
