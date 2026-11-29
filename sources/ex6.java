// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ex6 {
    public final Bundle a;
    public ay6 b;

    public ex6(ay6 ay6Var, boolean z) {
        if (ay6Var == null) {
            no5.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = ay6Var;
        bundle.putBundle("selector", ay6Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            ay6 b = ay6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = ay6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex6) {
            ex6 ex6Var = (ex6) obj;
            a();
            ay6 ay6Var = this.b;
            ex6Var.a();
            if (ay6Var.equals(ex6Var.b) && b() == ex6Var.b()) {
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
