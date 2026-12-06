// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uz6 {
    public final Bundle a;
    public r07 b;

    public uz6(r07 r07Var, boolean z) {
        if (r07Var == null) {
            eg6.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = r07Var;
        bundle.putBundle("selector", r07Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            r07 b = r07.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = r07.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uz6) {
            uz6 uz6Var = (uz6) obj;
            a();
            r07 r07Var = this.b;
            uz6Var.a();
            if (r07Var.equals(uz6Var.b) && b() == uz6Var.b()) {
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
