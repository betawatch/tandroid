// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dbf {
    public final abf a;
    public final Integer b;

    public /* synthetic */ dbf(qkc qkcVar) {
        this.a = (abf) qkcVar.b;
        this.b = (Integer) qkcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dbf)) {
            return false;
        }
        dbf dbfVar = (dbf) obj;
        return txe.a(this.a, dbfVar.a) && txe.a(this.b, dbfVar.b) && txe.a(null, null) && txe.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
