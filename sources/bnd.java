// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bnd {
    public final Context a;
    public final String b;
    public final old c;
    public final ze1 d;
    public final msd e;

    public bnd(Context context, ze1 ze1Var, msd msdVar) {
        String k;
        boolean isEmpty = DesugarCollections.unmodifiableList(ze1Var.b).isEmpty();
        String str = ze1Var.a;
        if (isEmpty) {
            k = o6e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ze1Var.b);
            if (str == null) {
                ji6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                ji6.j("namespaces cannot be null");
                throw null;
            }
            k = hza.k(new hza(str, unmodifiableList));
        }
        this.c = new old(this);
        this.a = context.getApplicationContext();
        n7f.f(k);
        this.b = k;
        this.d = ze1Var;
        this.e = msdVar;
    }
}
