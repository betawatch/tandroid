// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ama {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ama.class == obj.getClass()) {
                ama amaVar = (ama) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(amaVar.c)) || Objects.equals(this.c, amaVar.c);
                if (this.a != amaVar.a || this.b != amaVar.b || !z) {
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
