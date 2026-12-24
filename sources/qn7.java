// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qn7 {
    public final fn4 a;
    public final b57 b;
    public final HashMap c;

    public qn7(Context context, b57 b57Var) {
        fn4 fn4Var = new fn4(context, (byte) 11);
        this.c = new HashMap();
        this.a = fn4Var;
        this.b = b57Var;
    }

    public final synchronized dic a(String str) {
        if (this.c.containsKey(str)) {
            return (dic) this.c.get(str);
        }
        CctBackendFactory n = this.a.n(str);
        if (n == null) {
            return null;
        }
        b57 b57Var = this.b;
        dic create = n.create(new xa0((Context) b57Var.b, (zl2) b57Var.c, (zl2) b57Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
