// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bnd implements xo {
    public static final bnd c;
    public final boolean a;
    public final String b;

    static {
        zob zobVar = new zob((byte) 12, false);
        zobVar.b = Boolean.FALSE;
        c = new bnd(zobVar);
    }

    public bnd(zob zobVar) {
        this.a = ((Boolean) zobVar.b).booleanValue();
        this.b = (String) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bnd)) {
            return false;
        }
        bnd bndVar = (bnd) obj;
        return o9f.a(null, null) && this.a == bndVar.a && o9f.a(this.b, bndVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
