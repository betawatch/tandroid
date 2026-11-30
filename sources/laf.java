// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class laf {
    public final String a;
    public final String b;
    public final boolean c;

    public laf(String str, String str2, boolean z) {
        vye.f(str);
        this.a = str;
        vye.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof laf)) {
            return false;
        }
        laf lafVar = (laf) obj;
        return txe.a(this.a, lafVar.a) && txe.a(this.b, lafVar.b) && txe.a(null, null) && this.c == lafVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        vye.h(null);
        throw null;
    }
}
