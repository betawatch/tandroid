// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class grb {
    public static final grb e = new grb(false, new drb(TLObject.FLAG_31, -2147483647), jrb.U, 0.0f);
    public final boolean a;
    public final drb b;
    public final vqb c;
    public final float d;

    public grb(boolean z, drb drbVar, vqb vqbVar, float f) {
        this.a = z;
        this.b = drbVar;
        this.c = vqbVar;
        this.d = f;
    }

    public final vqb a(boolean z) {
        vqb vqbVar = jrb.U;
        vqb vqbVar2 = this.c;
        return vqbVar2 != vqbVar ? vqbVar2 : this.d == 0.0f ? z ? jrb.V : jrb.W : jrb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || grb.class != obj.getClass()) {
            return false;
        }
        grb grbVar = (grb) obj;
        return this.c.equals(grbVar.c) && this.b.equals(grbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
