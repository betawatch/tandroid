// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class krb {
    public static final krb e = new krb(false, new hrb(TLObject.FLAG_31, -2147483647), nrb.U, 0.0f);
    public final boolean a;
    public final hrb b;
    public final zqb c;
    public final float d;

    public krb(boolean z, hrb hrbVar, zqb zqbVar, float f) {
        this.a = z;
        this.b = hrbVar;
        this.c = zqbVar;
        this.d = f;
    }

    public final zqb a(boolean z) {
        zqb zqbVar = nrb.U;
        zqb zqbVar2 = this.c;
        return zqbVar2 != zqbVar ? zqbVar2 : this.d == 0.0f ? z ? nrb.V : nrb.W : nrb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || krb.class != obj.getClass()) {
            return false;
        }
        krb krbVar = (krb) obj;
        return this.c.equals(krbVar.c) && this.b.equals(krbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
