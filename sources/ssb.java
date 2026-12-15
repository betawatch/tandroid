// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ssb {
    public static final ssb e = new ssb(false, new psb(TLObject.FLAG_31, -2147483647), vsb.U, 0.0f);
    public final boolean a;
    public final psb b;
    public final hsb c;
    public final float d;

    public ssb(boolean z, psb psbVar, hsb hsbVar, float f) {
        this.a = z;
        this.b = psbVar;
        this.c = hsbVar;
        this.d = f;
    }

    public final hsb a(boolean z) {
        hsb hsbVar = vsb.U;
        hsb hsbVar2 = this.c;
        return hsbVar2 != hsbVar ? hsbVar2 : this.d == 0.0f ? z ? vsb.V : vsb.W : vsb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ssb.class != obj.getClass()) {
            return false;
        }
        ssb ssbVar = (ssb) obj;
        return this.c.equals(ssbVar.c) && this.b.equals(ssbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
