// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ek5 extends u99 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = dkc.a;
        d = "1";
        e = "2";
    }

    public ek5() {
        this.b = false;
        this.c = false;
    }

    @Override // u99
    public final boolean b() {
        return this.b;
    }

    @Override // u99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(u99.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ek5)) {
            return false;
        }
        ek5 ek5Var = (ek5) obj;
        return this.c == ek5Var.c && this.b == ek5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public ek5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
