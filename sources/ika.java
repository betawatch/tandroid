// default package

import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ika {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ika.class == obj.getClass()) {
                ika ikaVar = (ika) obj;
                boolean z = (TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ikaVar.c)) || Objects.equals(this.c, ikaVar.c);
                if (this.a != ikaVar.a || this.b != ikaVar.b || !z) {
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
