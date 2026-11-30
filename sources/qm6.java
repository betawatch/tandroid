// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qm6 {
    public static pm6 a(Object obj, Object obj2) {
        pm6 pm6Var = (pm6) obj;
        pm6 pm6Var2 = (pm6) obj2;
        if (!pm6Var2.isEmpty()) {
            if (!pm6Var.a) {
                pm6Var = pm6Var.c();
            }
            pm6Var.b();
            if (!pm6Var2.isEmpty()) {
                pm6Var.putAll(pm6Var2);
            }
        }
        return pm6Var;
    }
}
