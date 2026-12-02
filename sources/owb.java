// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class owb extends k79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = mhc.a;
        d = "1";
        e = "2";
    }

    public owb() {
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
        bundle.putInt(k79.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof owb)) {
            return false;
        }
        owb owbVar = (owb) obj;
        return this.c == owbVar.c && this.b == owbVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public owb(boolean z) {
        this.b = true;
        this.c = z;
    }
}
