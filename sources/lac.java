// default package

import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lac implements kac {
    public final Set a;
    public final db0 b;
    public final nac c;

    public lac(Set set, db0 db0Var, nac nacVar) {
        this.a = set;
        this.b = db0Var;
        this.c = nacVar;
    }

    public final mac a(String str, v44 v44Var, d8c d8cVar) {
        Set set = this.a;
        if (set.contains(v44Var)) {
            return new mac(this.b, str, v44Var, d8cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", v44Var, set));
    }
}
