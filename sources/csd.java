// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class csd {
    public final ip a;
    public final lf4 b;

    public /* synthetic */ csd(ip ipVar, lf4 lf4Var) {
        this.a = ipVar;
        this.b = lf4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof csd)) {
            return false;
        }
        csd csdVar = (csd) obj;
        return ghf.a(this.a, csdVar.a) && ghf.a(this.b, csdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        lu4 lu4Var = new lu4(this);
        lu4Var.f(this.a, "key");
        lu4Var.f(this.b, "feature");
        return lu4Var.toString();
    }
}
