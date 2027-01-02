// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nw6 {
    public final Bundle a;
    public kx6 b;

    public nw6(kx6 kx6Var, boolean z) {
        if (kx6Var == null) {
            ld6.l("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = kx6Var;
        bundle.putBundle("selector", kx6Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            kx6 b = kx6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = kx6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nw6) {
            nw6 nw6Var = (nw6) obj;
            a();
            kx6 kx6Var = this.b;
            nw6Var.a();
            if (kx6Var.equals(nw6Var.b) && b() == nw6Var.b()) {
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
