// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class oca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oca.class == obj.getClass()) {
                oca ocaVar = (oca) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ocaVar.c)) || Objects.equals(this.c, ocaVar.c);
                if (this.a != ocaVar.a || this.b != ocaVar.b || !z) {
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
