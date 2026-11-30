// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class s6f {
    public static final Object a(ay9 ay9Var, ay9 ay9Var2, kt4 kt4Var) {
        Object iq2Var;
        Object C;
        try {
            pbc.a(2, kt4Var);
            iq2Var = kt4Var.invoke(ay9Var2, ay9Var);
        } catch (Throwable th) {
            iq2Var = new iq2(th, false);
        }
        gy2 gy2Var = gy2.a;
        if (iq2Var == gy2Var || (C = ay9Var.C(iq2Var)) == sjd.b) {
            return gy2Var;
        }
        if (C instanceof iq2) {
            throw ((iq2) C).a;
        }
        return sjd.a(C);
    }
}
