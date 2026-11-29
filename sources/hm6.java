// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hm6 {
    public static gm6 a(Object obj, Object obj2) {
        gm6 gm6Var = (gm6) obj;
        gm6 gm6Var2 = (gm6) obj2;
        if (!gm6Var2.isEmpty()) {
            if (!gm6Var.a) {
                gm6Var = gm6Var.c();
            }
            gm6Var.b();
            if (!gm6Var2.isEmpty()) {
                gm6Var.putAll(gm6Var2);
            }
        }
        return gm6Var;
    }
}
