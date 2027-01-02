// default package

import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ncf implements mcf {
    public final Set a;
    public final pc0 b;
    public final pcf c;

    public ncf(Set set, pc0 pc0Var, pcf pcfVar) {
        this.a = set;
        this.b = pc0Var;
        this.c = pcfVar;
    }

    public final ocf a(String str, g34 g34Var, r9f r9fVar) {
        Set set = this.a;
        if (set.contains(g34Var)) {
            return new ocf(this.b, str, g34Var, r9fVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", g34Var, set));
    }
}
