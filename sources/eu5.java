// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eu5 implements at7 {
    public final String a;
    public final String b;
    public final List c;

    public eu5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eu5.class == obj.getClass()) {
            eu5 eu5Var = (eu5) obj;
            if (TextUtils.equals(this.a, eu5Var.a) && TextUtils.equals(this.b, eu5Var.b) && this.c.equals(eu5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? y50.k(k09.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
