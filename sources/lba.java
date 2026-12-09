// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && lba.class == obj.getClass()) {
                lba lbaVar = (lba) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(lbaVar.c)) || Objects.equals(this.c, lbaVar.c);
                if (this.a != lbaVar.a || this.b != lbaVar.b || !z) {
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
