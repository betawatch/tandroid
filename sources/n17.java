// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n17 {
    public final Bundle a;
    public j27 b;

    public n17(j27 j27Var, boolean z) {
        if (j27Var == null) {
            ji6.j("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = j27Var;
        bundle.putBundle("selector", j27Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            j27 b = j27.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = j27.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n17) {
            n17 n17Var = (n17) obj;
            a();
            j27 j27Var = this.b;
            n17Var.a();
            if (j27Var.equals(n17Var.b) && b() == n17Var.b()) {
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
