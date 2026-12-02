// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class go {
    public final int a;
    public final yn b;
    public final vn c;
    public final String d;

    public go(yn ynVar, vn vnVar, String str) {
        this.b = ynVar;
        this.c = vnVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{ynVar, vnVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof go)) {
            return false;
        }
        go goVar = (go) obj;
        return s0f.a(this.b, goVar.b) && s0f.a(this.c, goVar.c) && s0f.a(this.d, goVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
