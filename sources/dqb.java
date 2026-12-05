// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dqb {
    public final int a;
    public final int b;

    public dqb(int i, int i2) {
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
        if (obj == null || dqb.class != obj.getClass()) {
            return false;
        }
        dqb dqbVar = (dqb) obj;
        return this.b == dqbVar.b && this.a == dqbVar.a;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }
}
