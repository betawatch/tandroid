// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ctb {
    public static final ctb e = new ctb(false, new zsb(TLObject.FLAG_31, -2147483647), ftb.U, 0.0f);
    public final boolean a;
    public final zsb b;
    public final rsb c;
    public final float d;

    public ctb(boolean z, zsb zsbVar, rsb rsbVar, float f) {
        this.a = z;
        this.b = zsbVar;
        this.c = rsbVar;
        this.d = f;
    }

    public final rsb a(boolean z) {
        rsb rsbVar = ftb.U;
        rsb rsbVar2 = this.c;
        return rsbVar2 != rsbVar ? rsbVar2 : this.d == 0.0f ? z ? ftb.V : ftb.W : ftb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ctb.class != obj.getClass()) {
            return false;
        }
        ctb ctbVar = (ctb) obj;
        return this.c.equals(ctbVar.c) && this.b.equals(ctbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
