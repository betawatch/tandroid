// default package

import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ak5 implements di7 {
    public final String a;
    public final String b;
    public final List c;

    public ak5(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ak5.class == obj.getClass()) {
            ak5 ak5Var = (ak5) obj;
            if (TextUtils.equals(this.a, ak5Var.a) && TextUtils.equals(this.b, ak5Var.b) && this.c.equals(ak5Var.c)) {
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
        return "HlsTrackMetadataEntry".concat(str != null ? b00.k(tn8.p(" [", str, ", "), this.b, "]") : "");
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
    }
}
