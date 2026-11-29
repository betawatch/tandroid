// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rj5 implements wh7 {
    public final String a;
    public final String b;
    public final List c;

    public rj5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rj5.class == obj.getClass()) {
            rj5 rj5Var = (rj5) obj;
            if (TextUtils.equals(this.a, rj5Var.a) && TextUtils.equals(this.b, rj5Var.b) && this.c.equals(rj5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? b10.k(um8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
