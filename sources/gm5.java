// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gm5 implements pk7 {
    public final String a;
    public final String b;
    public final List c;

    public gm5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // pk7
    public final or4 a() {
        return null;
    }

    @Override // pk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gm5.class == obj.getClass()) {
            gm5 gm5Var = (gm5) obj;
            if (TextUtils.equals(this.a, gm5Var.a) && TextUtils.equals(this.b, gm5Var.b) && this.c.equals(gm5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? f10.k(er8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // pk7
    public final void b(zx6 zx6Var) {
    }
}
