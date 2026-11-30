// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dcf {
    public final String a;
    public final String b;
    public final boolean c;

    public dcf(String str, String str2, boolean z) {
        r0f.f(str);
        this.a = str;
        r0f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dcf)) {
            return false;
        }
        dcf dcfVar = (dcf) obj;
        return nze.a(this.a, dcfVar.a) && nze.a(this.b, dcfVar.b) && nze.a(null, null) && this.c == dcfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        r0f.h(null);
        throw null;
    }
}
