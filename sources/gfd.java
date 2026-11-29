// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gfd {
    public final Context a;
    public final String b;
    public final tdd c;
    public final me1 d;
    public final qkd e;

    public gfd(Context context, me1 me1Var, qkd qkdVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(me1Var.b).isEmpty();
        String str = me1Var.a;
        if (isEmpty) {
            s = myd.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(me1Var.b);
            if (str == null) {
                no5.i("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                no5.i("namespaces cannot be null");
                throw null;
            }
            s = ufb.s(new ufb(str, unmodifiableList));
        }
        this.c = new tdd(this);
        this.a = context.getApplicationContext();
        hze.f(s);
        this.b = s;
        this.d = me1Var;
        this.e = qkdVar;
    }
}
