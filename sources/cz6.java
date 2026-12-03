// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class cz6 {
    public final Bundle a;
    public zz6 b;

    public cz6(zz6 zz6Var, boolean z) {
        if (zz6Var == null) {
            nf6.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = zz6Var;
        bundle.putBundle("selector", zz6Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            zz6 b = zz6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = zz6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cz6) {
            cz6 cz6Var = (cz6) obj;
            a();
            zz6 zz6Var = this.b;
            cz6Var.a();
            if (zz6Var.equals(cz6Var.b) && b() == cz6Var.b()) {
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
