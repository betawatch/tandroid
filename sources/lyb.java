// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lyb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ lyb(c30 c30Var) {
        this.a = c30Var.a;
        this.b = c30Var.b;
        this.c = c30Var.c;
    }

    public final a5g a() {
        rq2 rq2Var = new rq2((byte) 24, false);
        Boolean bool = Boolean.FALSE;
        rq2Var.b = bool;
        rq2Var.c = Boolean.valueOf(this.a);
        rq2Var.d = Boolean.valueOf(this.b);
        rq2Var.e = bool;
        rq2Var.f = Boolean.valueOf(this.c);
        return new a5g(rq2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lyb)) {
            return false;
        }
        lyb lybVar = (lyb) obj;
        return this.a == lybVar.a && this.b == lybVar.b && this.c == lybVar.c && tjf.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
