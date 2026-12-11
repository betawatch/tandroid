// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class eba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && eba.class == obj.getClass()) {
                eba ebaVar = (eba) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ebaVar.c)) || Objects.equals(this.c, ebaVar.c);
                if (this.a != ebaVar.a || this.b != ebaVar.b || !z) {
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
