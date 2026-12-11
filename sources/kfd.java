// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kfd {
    public final gp a;
    public final hb4 b;

    public /* synthetic */ kfd(gp gpVar, hb4 hb4Var) {
        this.a = gpVar;
        this.b = hb4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kfd)) {
            return false;
        }
        kfd kfdVar = (kfd) obj;
        return d4f.a(this.a, kfdVar.a) && d4f.a(this.b, kfdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        it4 it4Var = new it4(this);
        it4Var.d(this.a, "key");
        it4Var.d(this.b, "feature");
        return it4Var.toString();
    }
}
