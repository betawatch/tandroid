// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v1c extends xb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = smc.a;
        d = "1";
        e = "2";
    }

    public v1c() {
        this.b = false;
        this.c = false;
    }

    @Override // xb9
    public final boolean b() {
        return this.b;
    }

    @Override // xb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(xb9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v1c)) {
            return false;
        }
        v1c v1cVar = (v1c) obj;
        return this.c == v1cVar.c && this.b == v1cVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public v1c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
