// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dld {
    public static final dld e = new dld(false, new ald(TLObject.FLAG_31, -2147483647), gld.a0, 0.0f);
    public final boolean a;
    public final ald b;
    public final skd c;
    public final float d;

    public dld(boolean z, ald aldVar, skd skdVar, float f) {
        this.a = z;
        this.b = aldVar;
        this.c = skdVar;
        this.d = f;
    }

    public final skd a(boolean z) {
        skd skdVar = gld.a0;
        skd skdVar2 = this.c;
        return skdVar2 != skdVar ? skdVar2 : this.d == 0.0f ? z ? gld.b0 : gld.c0 : gld.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dld.class != obj.getClass()) {
            return false;
        }
        dld dldVar = (dld) obj;
        return this.c.equals(dldVar.c) && this.b.equals(dldVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
