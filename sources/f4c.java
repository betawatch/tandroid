// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class f4c extends td9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = spc.a;
        d = "1";
        e = "2";
    }

    public f4c() {
        this.b = false;
        this.c = false;
    }

    @Override // td9
    public final boolean b() {
        return this.b;
    }

    @Override // td9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(td9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f4c)) {
            return false;
        }
        f4c f4cVar = (f4c) obj;
        return this.c == f4cVar.c && this.b == f4cVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public f4c(boolean z) {
        this.b = true;
        this.c = z;
    }
}
