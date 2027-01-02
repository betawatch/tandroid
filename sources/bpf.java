// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bpf {
    public static final bpf d = new bpf(0, 0);
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final int b;
    public final float c;

    static {
        String str = ojf.a;
        e = "0";
        f = "1";
        g = "3";
    }

    public bpf(float f2, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bpf) {
            bpf bpfVar = (bpf) obj;
            if (this.a == bpfVar.a && this.b == bpfVar.b && this.c == bpfVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.c) + ((((jq7.t3 + this.a) * 31) + this.b) * 31);
    }

    public bpf(int i, int i2) {
        this(1.0f, i, i2);
    }
}
