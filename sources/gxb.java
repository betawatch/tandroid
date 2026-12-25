// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gxb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ gxb(c30 c30Var) {
        this.a = c30Var.a;
        this.b = c30Var.b;
        this.c = c30Var.c;
    }

    public final r3g a() {
        pq2 pq2Var = new pq2((byte) 24, false);
        Boolean bool = Boolean.FALSE;
        pq2Var.b = bool;
        pq2Var.c = Boolean.valueOf(this.a);
        pq2Var.d = Boolean.valueOf(this.b);
        pq2Var.e = bool;
        pq2Var.f = Boolean.valueOf(this.c);
        return new r3g(pq2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gxb)) {
            return false;
        }
        gxb gxbVar = (gxb) obj;
        return this.a == gxbVar.a && this.b == gxbVar.b && this.c == gxbVar.c && lif.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
