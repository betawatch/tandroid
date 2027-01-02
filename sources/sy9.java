// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sy9 {
    public static final sy9 c = new sy9(0, 0);
    public final long a;
    public final long b;

    public sy9(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sy9.class == obj.getClass()) {
            sy9 sy9Var = (sy9) obj;
            if (this.a == sy9Var.a && this.b == sy9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[timeUs=");
        sb.append(this.a);
        sb.append(", position=");
        return tm6.s(sb, this.b, "]");
    }
}
