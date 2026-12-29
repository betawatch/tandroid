// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class jpe extends ad9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = lbf.a;
        d = "1";
        e = "2";
    }

    public jpe() {
        this.b = false;
        this.c = false;
    }

    @Override // ad9
    public final boolean b() {
        return this.b;
    }

    @Override // ad9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ad9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jpe)) {
            return false;
        }
        jpe jpeVar = (jpe) obj;
        return this.c == jpeVar.c && this.b == jpeVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public jpe(boolean z) {
        this.b = true;
        this.c = z;
    }
}
