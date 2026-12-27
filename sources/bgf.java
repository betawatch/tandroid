// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bgf implements wp {
    public static final bgf c;
    public final boolean a;
    public final String b;

    static {
        l8b l8bVar = new l8b((byte) 14, false);
        l8bVar.b = Boolean.FALSE;
        c = new bgf(l8bVar);
    }

    public bgf(l8b l8bVar) {
        this.a = ((Boolean) l8bVar.b).booleanValue();
        this.b = (String) l8bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bgf)) {
            return false;
        }
        bgf bgfVar = (bgf) obj;
        return a3h.a(null, null) && this.a == bgfVar.a && a3h.a(this.b, bgfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
