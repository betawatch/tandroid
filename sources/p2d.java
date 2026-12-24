// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class p2d implements xo {
    public final byte a;

    public p2d(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p2d) || !o9f.a(Integer.valueOf(this.a), Integer.valueOf(((p2d) obj).a)) || !o9f.a(1, 1) || !o9f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return o9f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
