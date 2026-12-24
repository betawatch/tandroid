// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kea {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kea.class == obj.getClass()) {
                kea keaVar = (kea) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(keaVar.c)) || Objects.equals(this.c, keaVar.c);
                if (this.a != keaVar.a || this.b != keaVar.b || !z) {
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
