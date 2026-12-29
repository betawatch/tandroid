// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pn7 {
    public final kf4 a;
    public final cl2 b;
    public final HashMap c;

    public pn7(Context context, cl2 cl2Var) {
        kf4 kf4Var = new kf4(context, (byte) 16);
        this.c = new HashMap();
        this.a = kf4Var;
        this.b = cl2Var;
    }

    public final synchronized d4f a(String str) {
        if (this.c.containsKey(str)) {
            return (d4f) this.c.get(str);
        }
        CctBackendFactory I = this.a.I(str);
        if (I == null) {
            return null;
        }
        cl2 cl2Var = this.b;
        d4f create = I.create(new qb0((Context) cl2Var.b, (jl2) cl2Var.c, (jl2) cl2Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
