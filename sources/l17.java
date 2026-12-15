// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class l17 {
    public final Bundle a;
    public h27 b;

    public l17(h27 h27Var, boolean z) {
        if (h27Var == null) {
            hi6.j("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = h27Var;
        bundle.putBundle("selector", h27Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            h27 b = h27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = h27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l17) {
            l17 l17Var = (l17) obj;
            a();
            h27 h27Var = this.b;
            l17Var.a();
            if (h27Var.equals(l17Var.b) && b() == l17Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a();
        return this.b.hashCode() ^ (b() ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryRequest{ selector=");
        a();
        sb.append(this.b);
        sb.append(", activeScan=");
        sb.append(b());
        sb.append(", isValid=");
        a();
        this.b.a();
        sb.append(!r2.b.contains(null));
        sb.append(" }");
        return sb.toString();
    }
}
