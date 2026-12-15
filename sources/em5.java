// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class em5 extends ub9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = nmc.a;
        d = "1";
        e = "2";
    }

    public em5() {
        this.b = false;
        this.c = false;
    }

    @Override // ub9
    public final boolean b() {
        return this.b;
    }

    @Override // ub9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ub9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof em5)) {
            return false;
        }
        em5 em5Var = (em5) obj;
        return this.c == em5Var.c && this.b == em5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public em5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
