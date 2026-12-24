// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uo5 implements nn7 {
    public final String a;
    public final String b;
    public final List c;

    public uo5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // nn7
    public final is4 a() {
        return null;
    }

    @Override // nn7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uo5.class == obj.getClass()) {
            uo5 uo5Var = (uo5) obj;
            if (TextUtils.equals(this.a, uo5Var.a) && TextUtils.equals(this.b, uo5Var.b) && this.c.equals(uo5Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        return "HlsTrackMetadataEntry".concat(str != null ? o40.l(vu8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // nn7
    public final void b(v07 v07Var) {
    }
}
