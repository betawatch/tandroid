// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rhf {
    public final Context a;
    public final String b;
    public final hgf c;
    public final jg1 d;
    public final zmf e;

    public rhf(Context context, jg1 jg1Var, zmf zmfVar) {
        String g;
        boolean isEmpty = DesugarCollections.unmodifiableList(jg1Var.b).isEmpty();
        String str = jg1Var.a;
        if (isEmpty) {
            g = r1g.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(jg1Var.b);
            if (str == null) {
                no6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                no6.j("namespaces cannot be null");
                throw null;
            }
            g = y4b.g(new y4b(str, unmodifiableList));
        }
        this.c = new hgf(this);
        this.a = context.getApplicationContext();
        t2h.f(g);
        this.b = g;
        this.d = jg1Var;
        this.e = zmfVar;
    }
}
