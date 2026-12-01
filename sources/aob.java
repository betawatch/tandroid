// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class aob {
    public static final aob e = new aob(false, new xnb(TLObject.FLAG_31, -2147483647), dob.U, 0.0f);
    public final boolean a;
    public final xnb b;
    public final pnb c;
    public final float d;

    public aob(boolean z, xnb xnbVar, pnb pnbVar, float f) {
        this.a = z;
        this.b = xnbVar;
        this.c = pnbVar;
        this.d = f;
    }

    public final pnb a(boolean z) {
        pnb pnbVar = dob.U;
        pnb pnbVar2 = this.c;
        return pnbVar2 != pnbVar ? pnbVar2 : this.d == 0.0f ? z ? dob.V : dob.W : dob.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aob.class != obj.getClass()) {
            return false;
        }
        aob aobVar = (aob) obj;
        return this.c.equals(aobVar.c) && this.b.equals(aobVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
