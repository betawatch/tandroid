// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lca.class == obj.getClass()) {
                lca lcaVar = (lca) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(lcaVar.c)) || Objects.equals(this.c, lcaVar.c);
                if (this.a != lcaVar.a || this.b != lcaVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
