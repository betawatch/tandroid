// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class f6a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && f6a.class == obj.getClass()) {
                f6a f6aVar = (f6a) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(f6aVar.c)) || Objects.equals(this.c, f6aVar.c);
                if (this.a != f6aVar.a || this.b != f6aVar.b || !z) {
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
