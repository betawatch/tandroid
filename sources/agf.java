// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class agf {
    public final String a;
    public final String b;
    public final boolean c;

    public agf(String str, String str2, boolean z) {
        r4f.f(str);
        this.a = str;
        r4f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agf)) {
            return false;
        }
        agf agfVar = (agf) obj;
        return o3f.a(this.a, agfVar.a) && o3f.a(this.b, agfVar.b) && o3f.a(null, null) && this.c == agfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        r4f.h(null);
        throw null;
    }
}
