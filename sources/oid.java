// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oid {
    public final Context a;
    public final String b;
    public final bhd c;
    public final le1 d;
    public final aod e;

    public oid(Context context, le1 le1Var, aod aodVar) {
        String f;
        boolean isEmpty = DesugarCollections.unmodifiableList(le1Var.b).isEmpty();
        String str = le1Var.a;
        if (isEmpty) {
            f = b2e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(le1Var.b);
            if (str == null) {
                nf6.i("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                nf6.i("namespaces cannot be null");
                throw null;
            }
            f = ipb.f(new ipb(str, unmodifiableList));
        }
        this.c = new bhd(this);
        this.a = context.getApplicationContext();
        u2f.f(f);
        this.b = f;
        this.d = le1Var;
        this.e = aodVar;
    }
}
