// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class il5 extends za9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = wkc.a;
        d = "1";
        e = "2";
    }

    public il5() {
        this.b = false;
        this.c = false;
    }

    @Override // za9
    public final boolean b() {
        return this.b;
    }

    @Override // za9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(za9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof il5)) {
            return false;
        }
        il5 il5Var = (il5) obj;
        return this.c == il5Var.c && this.b == il5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public il5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
