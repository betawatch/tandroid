// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r3g {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ r3g(pq2 pq2Var) {
        this.a = (Boolean) pq2Var.b;
        this.b = (Boolean) pq2Var.c;
        this.c = (Boolean) pq2Var.d;
        this.d = (Boolean) pq2Var.e;
        this.e = (Boolean) pq2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r3g)) {
            return false;
        }
        r3g r3gVar = (r3g) obj;
        return lif.a(this.a, r3gVar.a) && lif.a(this.b, r3gVar.b) && lif.a(this.c, r3gVar.c) && lif.a(this.d, r3gVar.d) && lif.a(this.e, r3gVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
