// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class oh5 extends h59 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ifc.a;
        d = "1";
        e = "2";
    }

    public oh5() {
        this.b = false;
        this.c = false;
    }

    @Override // h59
    public final boolean b() {
        return this.b;
    }

    @Override // h59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(h59.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oh5)) {
            return false;
        }
        oh5 oh5Var = (oh5) obj;
        return this.c == oh5Var.c && this.b == oh5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public oh5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
