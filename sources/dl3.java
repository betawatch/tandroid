// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dl3 {
    public final eh9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public dl3(eh9 eh9Var, int i, int i2) {
        vjf.a(eh9Var, "Null dependency anInterface.");
        this.a = eh9Var;
        this.b = i;
        this.c = i2;
    }

    public static dl3 a(eh9 eh9Var) {
        return new dl3(eh9Var, 1, 0);
    }

    public static dl3 b(Class cls) {
        return new dl3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dl3)) {
            return false;
        }
        dl3 dl3Var = (dl3) obj;
        return this.a.equals(dl3Var.a) && this.b == dl3Var.b && this.c == dl3Var.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        sb.append(b == 1 ? "required" : b == 0 ? "optional" : "set");
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str = "direct";
        } else if (b2 == 1) {
            str = "provider";
        } else {
            if (b2 != 2) {
                rs7.h(bxb.i(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return y50.k(sb, str, "}");
    }

    public dl3(int i, int i2, Class cls) {
        this(eh9.a(cls), i, i2);
    }
}
