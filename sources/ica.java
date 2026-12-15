// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ica {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ica.class == obj.getClass()) {
                ica icaVar = (ica) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(icaVar.c)) || Objects.equals(this.c, icaVar.c);
                if (this.a != icaVar.a || this.b != icaVar.b || !z) {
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
