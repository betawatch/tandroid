// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qj5 extends c89 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = hic.a;
        d = "1";
        e = "2";
    }

    public qj5() {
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
        if (!(obj instanceof qj5)) {
            return false;
        }
        qj5 qj5Var = (qj5) obj;
        return this.c == qj5Var.c && this.b == qj5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public qj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
