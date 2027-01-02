// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hf3 {
    public final y19 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public hf3(y19 y19Var, int i, int i2) {
        g7i.a(y19Var, "Null dependency anInterface.");
        this.a = y19Var;
        this.b = i;
        this.c = i2;
    }

    public static hf3 a(y19 y19Var) {
        return new hf3(y19Var, 1, 0);
    }

    public static hf3 b(Class cls) {
        return new hf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hf3)) {
            return false;
        }
        hf3 hf3Var = (hf3) obj;
        return this.a.equals(hf3Var.a) && this.b == hf3Var.b && this.c == hf3Var.c;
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
                ig7.j(dja.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return b50.k(sb, str, "}");
    }

    public hf3(int i, int i2, Class cls) {
        this(y19.a(cls), i, i2);
    }
}
