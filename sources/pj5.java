// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pj5 extends c89 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = hic.a;
        d = "1";
        e = "2";
    }

    public pj5() {
        this.b = false;
        this.c = false;
    }

    @Override // c89
    public final boolean b() {
        return this.b;
    }

    @Override // c89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(c89.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pj5)) {
            return false;
        }
        pj5 pj5Var = (pj5) obj;
        return this.c == pj5Var.c && this.b == pj5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public pj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
