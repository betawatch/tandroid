// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cld {
    public final Context a;
    public final String b;
    public final pjd c;
    public final we1 d;
    public final nqd e;

    public cld(Context context, we1 we1Var, nqd nqdVar) {
        String j;
        boolean isEmpty = DesugarCollections.unmodifiableList(we1Var.b).isEmpty();
        String str = we1Var.a;
        if (isEmpty) {
            j = p4e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(we1Var.b);
            if (str == null) {
                jh6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                jh6.j("namespaces cannot be null");
                throw null;
            }
            j = yxa.j(new yxa(str, unmodifiableList));
        }
        this.c = new pjd(this);
        this.a = context.getApplicationContext();
        o5f.f(j);
        this.b = j;
        this.d = we1Var;
        this.e = nqdVar;
    }
}
