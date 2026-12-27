// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gvd extends ik9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ghe.a;
        d = "1";
        e = "2";
    }

    public gvd() {
        this.b = false;
        this.c = false;
    }

    @Override // ik9
    public final boolean b() {
        return this.b;
    }

    @Override // ik9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ik9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gvd)) {
            return false;
        }
        gvd gvdVar = (gvd) obj;
        return this.c == gvdVar.c && this.b == gvdVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gvd(boolean z) {
        this.b = true;
        this.c = z;
    }
}
