// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nif {
    public final String a;
    public final String b;
    public final boolean c;

    public nif(String str, String str2, boolean z) {
        j7f.f(str);
        this.a = str;
        j7f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nif)) {
            return false;
        }
        nif nifVar = (nif) obj;
        return h6f.a(this.a, nifVar.a) && h6f.a(this.b, nifVar.b) && h6f.a(null, null) && this.c == nifVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        j7f.h(null);
        throw null;
    }
}
