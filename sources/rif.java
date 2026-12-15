// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rif {
    public final String a;
    public final String b;
    public final boolean c;

    public rif(String str, String str2, boolean z) {
        n7f.f(str);
        this.a = str;
        n7f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rif)) {
            return false;
        }
        rif rifVar = (rif) obj;
        return l6f.a(this.a, rifVar.a) && l6f.a(this.b, rifVar.b) && l6f.a(null, null) && this.c == rifVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        n7f.h(null);
        throw null;
    }
}
