// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aub extends a59 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = xec.a;
        d = "1";
        e = "2";
    }

    public aub() {
        this.b = false;
        this.c = false;
    }

    @Override // a59
    public final boolean b() {
        return this.b;
    }

    @Override // a59
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(a59.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aub)) {
            return false;
        }
        aub aubVar = (aub) obj;
        return this.c == aubVar.c && this.b == aubVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public aub(boolean z) {
        this.b = true;
        this.c = z;
    }
}
