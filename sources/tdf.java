// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class tdf {
    public static void a(String str, za6 za6Var, ya6 ya6Var) {
        b(str, za6Var, ya6Var, false);
    }

    public static void b(String str, za6 za6Var, ya6 ya6Var, boolean z) {
        if (z) {
            try {
                ts7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, za6Var, ya6Var, true);
                    return;
                } else {
                    ya6Var.j(e);
                    pj4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                ya6Var.j(e2);
                pj4.g(e2, true);
                return;
            } catch (Throwable th) {
                ya6Var.j(null);
                pj4.g(th, false);
                return;
            }
        }
        udf.a().c(str).addOnSuccessListener(new qa5((Object) za6Var, (byte) 20)).addOnFailureListener(new qa5((Object) ya6Var, (byte) 21));
    }
}
