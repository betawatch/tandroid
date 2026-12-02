// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jy6 {
    public final Bundle a;
    public gz6 b;

    public jy6(gz6 gz6Var, boolean z) {
        if (gz6Var == null) {
            te6.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = gz6Var;
        bundle.putBundle("selector", gz6Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            gz6 b = gz6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = gz6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jy6) {
            jy6 jy6Var = (jy6) obj;
            a();
            gz6 gz6Var = this.b;
            jy6Var.a();
            if (gz6Var.equals(jy6Var.b) && b() == jy6Var.b()) {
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
