// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qob {
    public final int a;
    public final int b;

    public qob(int i, int i2) {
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
        if (obj == null || qob.class != obj.getClass()) {
            return false;
        }
        qob qobVar = (qob) obj;
        return this.b == qobVar.b && this.a == qobVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
