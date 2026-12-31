// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gj5 extends s79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public gj5() {
        this.b = false;
        this.c = false;
    }

    @Override // s79
    public final boolean b() {
        return this.b;
    }

    @Override // s79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(s79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gj5)) {
            return false;
        }
        gj5 gj5Var = (gj5) obj;
        return this.c == gj5Var.c && this.b == gj5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public gj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
