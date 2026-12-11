// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tzb extends qa9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = nkc.a;
        d = "1";
        e = "2";
    }

    public tzb() {
        this.b = false;
        this.c = false;
    }

    @Override // qa9
    public final boolean b() {
        return this.b;
    }

    @Override // qa9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(qa9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tzb)) {
            return false;
        }
        tzb tzbVar = (tzb) obj;
        return this.c == tzbVar.c && this.b == tzbVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public tzb(boolean z) {
        this.b = true;
        this.c = z;
    }
}
