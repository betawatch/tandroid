// default package

import java.util.Set;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
