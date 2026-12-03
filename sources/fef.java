// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fef {
    public final String a;
    public final String b;
    public final boolean c;

    public fef(String str, String str2, boolean z) {
        u2f.f(str);
        this.a = str;
        u2f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fef)) {
            return false;
        }
        fef fefVar = (fef) obj;
        return p1f.a(this.a, fefVar.a) && p1f.a(this.b, fefVar.b) && p1f.a(null, null) && this.c == fefVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        u2f.h(null);
        throw null;
    }
}
