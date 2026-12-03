// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pid {
    public final Context a;
    public final String b;
    public final chd c;
    public final le1 d;
    public final bod e;

    public pid(Context context, le1 le1Var, bod bodVar) {
        String f;
        boolean isEmpty = DesugarCollections.unmodifiableList(le1Var.b).isEmpty();
        String str = le1Var.a;
        if (isEmpty) {
            f = c2e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(le1Var.b);
            if (str == null) {
                of6.i("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                of6.i("namespaces cannot be null");
                throw null;
            }
            f = jpb.f(new jpb(str, unmodifiableList));
        }
        this.c = new chd(this);
        this.a = context.getApplicationContext();
        v2f.f(f);
        this.b = f;
        this.d = le1Var;
        this.e = bodVar;
    }
}
