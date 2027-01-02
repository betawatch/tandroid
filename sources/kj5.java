// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kj5 implements rg7 {
    public final String a;
    public final String b;
    public final List c;

    public kj5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // rg7
    public final wo4 a() {
        return null;
    }

    @Override // rg7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kj5.class == obj.getClass()) {
            kj5 kj5Var = (kj5) obj;
            if (TextUtils.equals(this.a, kj5Var.a) && TextUtils.equals(this.b, kj5Var.b) && this.c.equals(kj5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? b50.k(qm8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // rg7
    public final void b(vu6 vu6Var) {
    }
}
