// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cc0 extends bp7 {
    public final ap7 a;
    public final zo7 b;

    public cc0(ap7 ap7Var, zo7 zo7Var) {
        this.a = ap7Var;
        this.b = zo7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bp7) {
            bp7 bp7Var = (bp7) obj;
            ap7 ap7Var = this.a;
            if (ap7Var != null ? ap7Var.equals(((cc0) bp7Var).a) : ((cc0) bp7Var).a == null) {
                zo7 zo7Var = this.b;
                cc0 cc0Var = (cc0) bp7Var;
                if (zo7Var != null ? zo7Var.equals(cc0Var.b) : cc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ap7 ap7Var = this.a;
        int hashCode = ((ap7Var == null ? 0 : ap7Var.hashCode()) ^ 1000003) * 1000003;
        zo7 zo7Var = this.b;
        return hashCode ^ (zo7Var != null ? zo7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
