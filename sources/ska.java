// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ska {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ska.class == obj.getClass()) {
                ska skaVar = (ska) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(skaVar.c)) || Objects.equals(this.c, skaVar.c);
                if (this.a != skaVar.a || this.b != skaVar.b || !z) {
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
