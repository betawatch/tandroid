// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lw6 {
    public static kw6 a(Object obj, Object obj2) {
        kw6 kw6Var = (kw6) obj;
        kw6 kw6Var2 = (kw6) obj2;
        if (!kw6Var2.isEmpty()) {
            if (!kw6Var.a) {
                kw6Var = kw6Var.c();
            }
            kw6Var.b();
            if (!kw6Var2.isEmpty()) {
                kw6Var.putAll(kw6Var2);
            }
        }
        return kw6Var;
    }
}
