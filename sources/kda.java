// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class kda {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kda.class == obj.getClass()) {
                kda kdaVar = (kda) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(kdaVar.c)) || Objects.equals(this.c, kdaVar.c);
                if (this.a != kdaVar.a || this.b != kdaVar.b || !z) {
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
