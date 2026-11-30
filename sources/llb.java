// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class llb {
    public static final llb e = new llb(false, new ilb(TLObject.FLAG_31, -2147483647), olb.U, 0.0f);
    public final boolean a;
    public final ilb b;
    public final alb c;
    public final float d;

    public llb(boolean z, ilb ilbVar, alb albVar, float f) {
        this.a = z;
        this.b = ilbVar;
        this.c = albVar;
        this.d = f;
    }

    public final alb a(boolean z) {
        alb albVar = olb.U;
        alb albVar2 = this.c;
        return albVar2 != albVar ? albVar2 : this.d == 0.0f ? z ? olb.V : olb.W : olb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || llb.class != obj.getClass()) {
            return false;
        }
        llb llbVar = (llb) obj;
        return this.c.equals(llbVar.c) && this.b.equals(llbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
