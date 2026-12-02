// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class hjb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ hjb(u00 u00Var) {
        this.a = u00Var.a;
        this.b = u00Var.b;
        this.c = u00Var.c;
    }

    public final wmf a() {
        dn2 dn2Var = new dn2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        dn2Var.b = bool;
        dn2Var.c = Boolean.valueOf(this.a);
        dn2Var.d = Boolean.valueOf(this.b);
        dn2Var.e = bool;
        dn2Var.f = Boolean.valueOf(this.c);
        return new wmf(dn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hjb)) {
            return false;
        }
        hjb hjbVar = (hjb) obj;
        return this.a == hjbVar.a && this.b == hjbVar.b && this.c == hjbVar.c && s0f.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
