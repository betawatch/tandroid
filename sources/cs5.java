// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cs5 extends nj9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = swc.a;
        d = "1";
        e = "2";
    }

    public cs5() {
        this.b = false;
        this.c = false;
    }

    @Override // nj9
    public final boolean b() {
        return this.b;
    }

    @Override // nj9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(nj9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cs5)) {
            return false;
        }
        cs5 cs5Var = (cs5) obj;
        return this.c == cs5Var.c && this.b == cs5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public cs5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
