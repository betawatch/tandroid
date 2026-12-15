// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t1c extends vb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public t1c() {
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
        bundle.putInt(vb9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t1c)) {
            return false;
        }
        t1c t1cVar = (t1c) obj;
        return this.c == t1cVar.c && this.b == t1cVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public t1c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
