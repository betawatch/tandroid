// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
