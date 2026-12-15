// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lm7 {
    public final qq4 a;
    public final v37 b;
    public final HashMap c;

    public lm7(Context context, v37 v37Var) {
        qq4 qq4Var = new qq4(context);
        this.c = new HashMap();
        this.a = qq4Var;
        this.b = v37Var;
    }

    public final synchronized kfc a(String str) {
        if (this.c.containsKey(str)) {
            return (kfc) this.c.get(str);
        }
        CctBackendFactory q = this.a.q(str);
        if (q == null) {
            return null;
        }
        v37 v37Var = this.b;
        kfc create = q.create(new xa0((Context) v37Var.b, (zl2) v37Var.c, (zl2) v37Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
