// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class p7e {
    public final skf a;
    public final Boolean b;
    public final urf c;

    public /* synthetic */ p7e(pxd pxdVar) {
        this.a = (skf) pxdVar.b;
        this.b = (Boolean) pxdVar.c;
        this.c = (urf) pxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p7e)) {
            return false;
        }
        p7e p7eVar = (p7e) obj;
        return x5f.a(this.a, p7eVar.a) && x5f.a(this.b, p7eVar.b) && x5f.a(null, null) && x5f.a(this.c, p7eVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
