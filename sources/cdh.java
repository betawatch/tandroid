// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cdh {
    public final String a;
    public final String b;
    public final boolean c;

    public cdh(String str, String str2, boolean z) {
        t2h.f(str);
        this.a = str;
        t2h.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdh)) {
            return false;
        }
        cdh cdhVar = (cdh) obj;
        return m1h.a(this.a, cdhVar.a) && m1h.a(this.b, cdhVar.b) && m1h.a(null, null) && this.c == cdhVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        t2h.h(null);
        throw null;
    }
}
