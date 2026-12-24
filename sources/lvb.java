// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lvb {
    public static final lvb e = new lvb(false, new ivb(TLObject.FLAG_31, -2147483647), ovb.U, 0.0f);
    public final boolean a;
    public final ivb b;
    public final avb c;
    public final float d;

    public lvb(boolean z, ivb ivbVar, avb avbVar, float f) {
        this.a = z;
        this.b = ivbVar;
        this.c = avbVar;
        this.d = f;
    }

    public final avb a(boolean z) {
        avb avbVar = ovb.U;
        avb avbVar2 = this.c;
        return avbVar2 != avbVar ? avbVar2 : this.d == 0.0f ? z ? ovb.V : ovb.W : ovb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lvb.class != obj.getClass()) {
            return false;
        }
        lvb lvbVar = (lvb) obj;
        return this.c.equals(lvbVar.c) && this.b.equals(lvbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
