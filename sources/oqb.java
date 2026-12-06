// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oqb {
    public static final oqb e = new oqb(false, new lqb(TLObject.FLAG_31, -2147483647), rqb.U, 0.0f);
    public final boolean a;
    public final lqb b;
    public final dqb c;
    public final float d;

    public oqb(boolean z, lqb lqbVar, dqb dqbVar, float f) {
        this.a = z;
        this.b = lqbVar;
        this.c = dqbVar;
        this.d = f;
    }

    public final dqb a(boolean z) {
        dqb dqbVar = rqb.U;
        dqb dqbVar2 = this.c;
        return dqbVar2 != dqbVar ? dqbVar2 : this.d == 0.0f ? z ? rqb.V : rqb.W : rqb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oqb.class != obj.getClass()) {
            return false;
        }
        oqb oqbVar = (oqb) obj;
        return this.c.equals(oqbVar.c) && this.b.equals(oqbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
