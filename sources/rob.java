// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rob {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ rob(l20 l20Var) {
        this.a = l20Var.a;
        this.b = l20Var.b;
        this.c = l20Var.c;
    }

    public final iii a() {
        vn2 vn2Var = new vn2((byte) 26, false);
        Boolean bool = Boolean.FALSE;
        vn2Var.b = bool;
        vn2Var.c = Boolean.valueOf(this.a);
        vn2Var.d = Boolean.valueOf(this.b);
        vn2Var.e = bool;
        vn2Var.f = Boolean.valueOf(this.c);
        return new iii(vn2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rob)) {
            return false;
        }
        rob robVar = (rob) obj;
        return this.a == robVar.a && this.b == robVar.b && this.c == robVar.c && kxh.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
