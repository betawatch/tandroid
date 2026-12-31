// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class aqe {
    public final int a;
    public final int b;

    public aqe(int i, int i2) {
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
        if (obj == null || aqe.class != obj.getClass()) {
            return false;
        }
        aqe aqeVar = (aqe) obj;
        return this.b == aqeVar.b && this.a == aqeVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
