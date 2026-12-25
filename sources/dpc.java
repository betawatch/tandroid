// default package

import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dpc implements cpc {
    public final Set a;
    public final nd0 b;
    public final fpc c;

    public dpc(Set set, nd0 nd0Var, fpc fpcVar) {
        this.a = set;
        this.b = nd0Var;
        this.c = fpcVar;
    }

    public final epc a(String str, pa4 pa4Var, pmc pmcVar) {
        Set set = this.a;
        if (set.contains(pa4Var)) {
            return new epc(this.b, str, pa4Var, pmcVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", pa4Var, set));
    }
}
