// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qyd {
    public final Context a;
    public final String b;
    public final gxd c;
    public final og1 d;
    public final y3e e;

    public qyd(Context context, og1 og1Var, y3e y3eVar) {
        String h;
        boolean isEmpty = DesugarCollections.unmodifiableList(og1Var.b).isEmpty();
        String str = og1Var.a;
        if (isEmpty) {
            h = qie.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(og1Var.b);
            if (str == null) {
                to6.k("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                to6.k("namespaces cannot be null");
                throw null;
            }
            h = f5b.h(new f5b(str, unmodifiableList));
        }
        this.c = new gxd(this);
        this.a = context.getApplicationContext();
        rjf.f(h);
        this.b = h;
        this.d = og1Var;
        this.e = y3eVar;
    }
}
