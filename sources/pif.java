// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pif {
    public final String a;
    public final String b;
    public final boolean c;

    public pif(String str, String str2, boolean z) {
        l7f.f(str);
        this.a = str;
        l7f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pif)) {
            return false;
        }
        pif pifVar = (pif) obj;
        return j6f.a(this.a, pifVar.a) && j6f.a(this.b, pifVar.b) && j6f.a(null, null) && this.c == pifVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        l7f.h(null);
        throw null;
    }
}
