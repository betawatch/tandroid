// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class go5 implements im7 {
    public final String a;
    public final String b;
    public final List c;

    public go5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && go5.class == obj.getClass()) {
            go5 go5Var = (go5) obj;
            if (TextUtils.equals(this.a, go5Var.a) && TextUtils.equals(this.b, go5Var.b) && this.c.equals(go5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? o40.l(ct8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // im7
    public final void b(qz6 qz6Var) {
    }
}
