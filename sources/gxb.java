// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gxb extends b89 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = gic.a;
        d = "1";
        e = "2";
    }

    public gxb() {
        this.b = false;
        this.c = false;
    }

    @Override // b89
    public final boolean b() {
        return this.b;
    }

    @Override // b89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(b89.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gxb)) {
            return false;
        }
        gxb gxbVar = (gxb) obj;
        return this.c == gxbVar.c && this.b == gxbVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gxb(boolean z) {
        this.b = true;
        this.c = z;
    }
}
