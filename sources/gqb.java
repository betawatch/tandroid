// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gqb {
    public static final gqb e = new gqb(false, new dqb(TLObject.FLAG_31, -2147483647), jqb.U, 0.0f);
    public final boolean a;
    public final dqb b;
    public final vpb c;
    public final float d;

    public gqb(boolean z, dqb dqbVar, vpb vpbVar, float f) {
        this.a = z;
        this.b = dqbVar;
        this.c = vpbVar;
        this.d = f;
    }

    public final vpb a(boolean z) {
        vpb vpbVar = jqb.U;
        vpb vpbVar2 = this.c;
        return vpbVar2 != vpbVar ? vpbVar2 : this.d == 0.0f ? z ? jqb.V : jqb.W : jqb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gqb.class != obj.getClass()) {
            return false;
        }
        gqb gqbVar = (gqb) obj;
        return this.c.equals(gqbVar.c) && this.b.equals(gqbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
