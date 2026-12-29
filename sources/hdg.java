// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hdg {
    public final Context a;
    public final String b;
    public final xbg c;
    public final cf1 d;
    public final oig e;

    public hdg(Context context, cf1 cf1Var, oig oigVar) {
        String a;
        boolean isEmpty = DesugarCollections.unmodifiableList(cf1Var.b).isEmpty();
        String str = cf1Var.a;
        if (isEmpty) {
            a = uxg.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(cf1Var.b);
            if (str == null) {
                ej6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                ej6.j("namespaces cannot be null");
                throw null;
            }
            a = i2i.a(new i2i(str, unmodifiableList));
        }
        this.c = new xbg(this);
        this.a = context.getApplicationContext();
        ryh.f(a);
        this.b = a;
        this.d = cf1Var;
        this.e = oigVar;
    }
}
