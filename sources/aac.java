// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aac extends ti9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ovc.a;
        d = "1";
        e = "2";
    }

    public aac() {
        this.b = false;
        this.c = false;
    }

    @Override // ti9
    public final boolean b() {
        return this.b;
    }

    @Override // ti9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ti9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aac)) {
            return false;
        }
        aac aacVar = (aac) obj;
        return this.c == aacVar.c && this.b == aacVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public aac(boolean z) {
        this.b = true;
        this.c = z;
    }
}
