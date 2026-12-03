// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ak7 {
    public final dm4 a;
    public final n17 b;
    public final HashMap c;

    public ak7(Context context, n17 n17Var) {
        dm4 dm4Var = new dm4(context, (byte) 11);
        this.c = new HashMap();
        this.a = dm4Var;
        this.b = n17Var;
    }

    public final synchronized bbc a(String str) {
        if (this.c.containsKey(str)) {
            return (bbc) this.c.get(str);
        }
        CctBackendFactory l = this.a.l(str);
        if (l == null) {
            return null;
        }
        n17 n17Var = this.b;
        bbc create = l.create(new la0((Context) n17Var.b, (el2) n17Var.c, (el2) n17Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
