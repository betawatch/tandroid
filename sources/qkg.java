// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qkg {
    public final Context a;
    public final String b;
    public final gjg c;
    public final he1 d;
    public final ypg e;

    public qkg(Context context, he1 he1Var, ypg ypgVar) {
        String g;
        boolean isEmpty = DesugarCollections.unmodifiableList(he1Var.b).isEmpty();
        String str = he1Var.a;
        if (isEmpty) {
            g = c7h.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(he1Var.b);
            if (str == null) {
                ld6.l("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                ld6.l("namespaces cannot be null");
                throw null;
            }
            g = ubg.g(new ubg(str, unmodifiableList));
        }
        this.c = new gjg(this);
        this.a = context.getApplicationContext();
        c7i.f(g);
        this.b = g;
        this.d = he1Var;
        this.e = ypgVar;
    }
}
