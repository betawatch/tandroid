// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jmd {
    public final int a;
    public final int b;

    public jmd(int i, int i2) {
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
        if (obj == null || jmd.class != obj.getClass()) {
            return false;
        }
        jmd jmdVar = (jmd) obj;
        return this.b == jmdVar.b && this.a == jmdVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
