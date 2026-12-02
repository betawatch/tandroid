// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class akb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ akb(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
    }

    public final wnf a() {
        rn2 rn2Var = new rn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        rn2Var.b = bool;
        rn2Var.c = Boolean.valueOf(this.a);
        rn2Var.d = Boolean.valueOf(this.b);
        rn2Var.e = bool;
        rn2Var.f = Boolean.valueOf(this.c);
        return new wnf(rn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof akb)) {
            return false;
        }
        akb akbVar = (akb) obj;
        return this.a == akbVar.a && this.b == akbVar.b && this.c == akbVar.c && q1f.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
