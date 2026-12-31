// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ghb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ ghb(g20 g20Var) {
        this.a = g20Var.a;
        this.b = g20Var.b;
        this.c = g20Var.c;
    }

    public final tpi a() {
        hm2 hm2Var = new hm2((byte) 27, false);
        Boolean bool = Boolean.FALSE;
        hm2Var.b = bool;
        hm2Var.c = Boolean.valueOf(this.a);
        hm2Var.d = Boolean.valueOf(this.b);
        hm2Var.e = bool;
        hm2Var.f = Boolean.valueOf(this.c);
        return new tpi(hm2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ghb)) {
            return false;
        }
        ghb ghbVar = (ghb) obj;
        return this.a == ghbVar.a && this.b == ghbVar.b && this.c == ghbVar.c && t5i.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
