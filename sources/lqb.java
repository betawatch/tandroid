// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lqb {
    public final int a;
    public final int b;

    public lqb(int i, int i2) {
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
        if (obj == null || lqb.class != obj.getClass()) {
            return false;
        }
        lqb lqbVar = (lqb) obj;
        return this.b == lqbVar.b && this.a == lqbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
