// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rmb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ rmb(s10 s10Var) {
        this.a = s10Var.a;
        this.b = s10Var.b;
        this.c = s10Var.c;
    }

    public final jqf a() {
        ao2 ao2Var = new ao2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        ao2Var.b = bool;
        ao2Var.c = Boolean.valueOf(this.a);
        ao2Var.d = Boolean.valueOf(this.b);
        ao2Var.e = bool;
        ao2Var.f = Boolean.valueOf(this.c);
        return new jqf(ao2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rmb)) {
            return false;
        }
        rmb rmbVar = (rmb) obj;
        return this.a == rmbVar.a && this.b == rmbVar.b && this.c == rmbVar.c && m4f.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
