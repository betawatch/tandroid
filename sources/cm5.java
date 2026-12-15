// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cm5 extends rb9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = gmc.a;
        d = "1";
        e = "2";
    }

    public cm5() {
        this.b = false;
        this.c = false;
    }

    @Override // rb9
    public final boolean b() {
        return this.b;
    }

    @Override // rb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(rb9.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cm5)) {
            return false;
        }
        cm5 cm5Var = (cm5) obj;
        return this.c == cm5Var.c && this.b == cm5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public cm5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
