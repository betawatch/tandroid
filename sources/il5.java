// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class il5 implements gj7 {
    public final String a;
    public final String b;
    public final List c;

    public il5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && il5.class == obj.getClass()) {
            il5 il5Var = (il5) obj;
            if (TextUtils.equals(this.a, il5Var.a) && TextUtils.equals(this.b, il5Var.b) && this.c.equals(il5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? c50.k(qp8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
