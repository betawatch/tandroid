// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class t2f {
    public static i23 a(i23 i23Var, j23 j23Var) {
        j23Var.getClass();
        if (q46.a(i23Var.getKey(), j23Var)) {
            return i23Var;
        }
        return null;
    }

    public static k23 b(i23 i23Var, j23 j23Var) {
        j23Var.getClass();
        return q46.a(i23Var.getKey(), j23Var) ? v94.a : i23Var;
    }

    public static k23 c(i23 i23Var, k23 k23Var) {
        k23Var.getClass();
        return k23Var == v94.a ? i23Var : (k23) k23Var.fold(i23Var, new qr2((byte) 1));
    }
}
