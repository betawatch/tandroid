// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mx6 {
    public final Bundle a;
    public iy6 b;

    public mx6(iy6 iy6Var, boolean z) {
        if (iy6Var == null) {
            wd6.i("selector must not be null");
            throw null;
        }
        Bundle bundle = new Bundle();
        this.a = bundle;
        this.b = iy6Var;
        bundle.putBundle("selector", iy6Var.a);
        bundle.putBoolean("activeScan", z);
    }

    public final void a() {
        if (this.b == null) {
            iy6 b = iy6.b(this.a.getBundle("selector"));
            this.b = b;
            if (b == null) {
                this.b = iy6.c;
            }
        }
    }

    public final boolean b() {
        return this.a.getBoolean("activeScan");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mx6) {
            mx6 mx6Var = (mx6) obj;
            a();
            iy6 iy6Var = this.b;
            mx6Var.a();
            if (iy6Var.equals(mx6Var.b) && b() == mx6Var.b()) {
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
