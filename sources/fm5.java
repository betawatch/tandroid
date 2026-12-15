// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fm5 extends vb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public fm5() {
        this.b = false;
        this.c = false;
    }

    @Override // vb9
    public final boolean b() {
        return this.b;
    }

    @Override // vb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(vb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fm5)) {
            return false;
        }
        fm5 fm5Var = (fm5) obj;
        return this.c == fm5Var.c && this.b == fm5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public fm5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
