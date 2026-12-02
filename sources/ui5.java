// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ui5 extends k79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = mhc.a;
        d = "1";
        e = "2";
    }

    public ui5() {
        this.b = false;
        this.c = false;
    }

    @Override // k79
    public final boolean b() {
        return this.b;
    }

    @Override // k79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(k79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ui5)) {
            return false;
        }
        ui5 ui5Var = (ui5) obj;
        return this.c == ui5Var.c && this.b == ui5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public ui5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
