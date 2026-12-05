// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class faa {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && faa.class == obj.getClass()) {
                faa faaVar = (faa) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(faaVar.c)) || Objects.equals(this.c, faaVar.c);
                if (this.a != faaVar.a || this.b != faaVar.b || !z) {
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
