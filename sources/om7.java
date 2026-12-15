// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class om7 {
    public final rq4 a;
    public final y37 b;
    public final HashMap c;

    public om7(Context context, y37 y37Var) {
        rq4 rq4Var = new rq4(context);
        this.c = new HashMap();
        this.a = rq4Var;
        this.b = y37Var;
    }

    public final synchronized ofc a(String str) {
        if (this.c.containsKey(str)) {
            return (ofc) this.c.get(str);
        }
        CctBackendFactory s = this.a.s(str);
        if (s == null) {
            return null;
        }
        y37 y37Var = this.b;
        ofc create = s.create(new xa0((Context) y37Var.b, (zl2) y37Var.c, (zl2) y37Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
