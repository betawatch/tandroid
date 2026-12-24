// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rqb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ rqb(r10 r10Var) {
        this.a = r10Var.a;
        this.b = r10Var.b;
        this.c = r10Var.c;
    }

    public final qvf a() {
        ko2 ko2Var = new ko2((byte) 21, false);
        Boolean bool = Boolean.FALSE;
        ko2Var.b = bool;
        ko2Var.c = Boolean.valueOf(this.a);
        ko2Var.d = Boolean.valueOf(this.b);
        ko2Var.e = bool;
        ko2Var.f = Boolean.valueOf(this.c);
        return new qvf(ko2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rqb)) {
            return false;
        }
        rqb rqbVar = (rqb) obj;
        return this.a == rqbVar.a && this.b == rqbVar.b && this.c == rqbVar.c && o9f.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
