// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fye extends s79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public fye() {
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
        bundle.putInt(s79.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fye)) {
            return false;
        }
        fye fyeVar = (fye) obj;
        return this.c == fyeVar.c && this.b == fyeVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public fye(boolean z) {
        this.b = true;
        this.c = z;
    }
}
