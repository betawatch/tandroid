// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class q27 {
    public final Bundle a;
    public m37 b;

    public q27(m37 m37Var, boolean z) {
        if (m37Var == null) {
            vi6.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = m37Var;
        bundle.putBundle("selector", m37Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            m37 b = m37.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = m37.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q27) {
            q27 q27Var = (q27) obj;
            a();
            m37 m37Var = this.b;
            q27Var.a();
            if (m37Var.equals(q27Var.b) && b() == q27Var.b()) {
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
