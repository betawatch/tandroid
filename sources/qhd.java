// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qhd {
    public final Context a;
    public final String b;
    public final dgd c;
    public final zd1 d;
    public final bnd e;

    public qhd(Context context, zd1 zd1Var, bnd bndVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(zd1Var.b).isEmpty();
        String str = zd1Var.a;
        if (isEmpty) {
            s = c1e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(zd1Var.b);
            if (str == null) {
                te6.i("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                te6.i("namespaces cannot be null");
                throw null;
            }
            s = xhb.s(new xhb(str, unmodifiableList));
        }
        this.c = new dgd(this);
        this.a = context.getApplicationContext();
        x1f.f(s);
        this.b = s;
        this.d = zd1Var;
        this.e = bndVar;
    }
}
