// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class sla {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && sla.class == obj.getClass()) {
                sla slaVar = (sla) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(slaVar.c)) || Objects.equals(this.c, slaVar.c);
                if (this.a != slaVar.a || this.b != slaVar.b || !z) {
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
