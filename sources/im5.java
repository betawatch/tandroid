// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class im5 extends hb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = t7f.a;
        d = "1";
        e = "2";
    }

    public im5() {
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
        bundle.putInt(hb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof im5)) {
            return false;
        }
        im5 im5Var = (im5) obj;
        return this.c == im5Var.c && this.b == im5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public im5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
