// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lme extends hb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = t7f.a;
        d = "1";
        e = "2";
    }

    public lme() {
        this.b = false;
        this.c = false;
    }

    @Override // hb9
    public final boolean b() {
        return this.b;
    }

    @Override // hb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(hb9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lme)) {
            return false;
        }
        lme lmeVar = (lme) obj;
        return this.c == lmeVar.c && this.b == lmeVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public lme(boolean z) {
        this.b = true;
        this.c = z;
    }
}
