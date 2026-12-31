// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jj7 {
    public final nw3 a;
    public final oh2 b;
    public final HashMap c;

    public jj7(Context context, oh2 oh2Var) {
        nw3 nw3Var = new nw3((Object) context, (byte) 19);
        this.c = new HashMap();
        this.a = nw3Var;
        this.b = oh2Var;
    }

    public final synchronized kcf a(String str) {
        if (this.c.containsKey(str)) {
            return (kcf) this.c.get(str);
        }
        CctBackendFactory L = this.a.L(str);
        if (L == null) {
            return null;
        }
        oh2 oh2Var = this.b;
        kcf create = L.create(new lb0((Context) oh2Var.b, (wj2) oh2Var.c, (wj2) oh2Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
