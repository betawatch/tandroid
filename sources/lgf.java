// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lgf {
    public final String a;
    public final String b;
    public final boolean c;

    public lgf(String str, String str2, boolean z) {
        f5f.f(str);
        this.a = str;
        f5f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgf)) {
            return false;
        }
        lgf lgfVar = (lgf) obj;
        return d4f.a(this.a, lgfVar.a) && d4f.a(this.b, lgfVar.b) && d4f.a(null, null) && this.c == lgfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        f5f.h(null);
        throw null;
    }
}
