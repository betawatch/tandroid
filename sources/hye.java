// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hye {
    public final xxe a;
    public final Integer b;

    public /* synthetic */ hye(z9b z9bVar) {
        this.a = (xxe) z9bVar.b;
        this.b = (Integer) z9bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hye)) {
            return false;
        }
        hye hyeVar = (hye) obj;
        return txe.a(this.a, hyeVar.a) && txe.a(this.b, hyeVar.b) && txe.a(null, null) && txe.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
