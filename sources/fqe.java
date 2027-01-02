// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fqe {
    public final int a;
    public final int b;

    public fqe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fqe.class != obj.getClass()) {
            return false;
        }
        fqe fqeVar = (fqe) obj;
        return this.b == fqeVar.b && this.a == fqeVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
