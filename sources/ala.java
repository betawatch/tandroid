// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ala {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ala.class == obj.getClass()) {
                ala alaVar = (ala) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(alaVar.c)) || Objects.equals(this.c, alaVar.c);
                if (this.a != alaVar.a || this.b != alaVar.b || !z) {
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
