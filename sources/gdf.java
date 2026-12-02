// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gdf {
    public final String a;
    public final String b;
    public final boolean c;

    public gdf(String str, String str2, boolean z) {
        x1f.f(str);
        this.a = str;
        x1f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdf)) {
            return false;
        }
        gdf gdfVar = (gdf) obj;
        return s0f.a(this.a, gdfVar.a) && s0f.a(this.b, gdfVar.b) && s0f.a(null, null) && this.c == gdfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        x1f.h(null);
        throw null;
    }
}
