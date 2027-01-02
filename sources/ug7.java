// default package

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ug7 {
    public final nf3 a;
    public final qg2 b;
    public final HashMap c;

    public ug7(Context context, qg2 qg2Var) {
        nf3 nf3Var = new nf3(context, (byte) 24);
        this.c = new HashMap();
        this.a = nf3Var;
        this.b = qg2Var;
    }

    public final synchronized lcf a(String str) {
        if (this.c.containsKey(str)) {
            return (lcf) this.c.get(str);
        }
        CctBackendFactory O = this.a.O(str);
        if (O == null) {
            return null;
        }
        qg2 qg2Var = this.b;
        lcf create = O.create(new kb0((Context) qg2Var.b, (aj2) qg2Var.c, (aj2) qg2Var.d, str));
        this.c.put(str, create);
        return create;
    }
}
