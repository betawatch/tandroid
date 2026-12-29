// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ahe {
    public static final ahe e = new ahe(false, new xge(TLObject.FLAG_31, -2147483647), che.a0, 0.0f);
    public final boolean a;
    public final xge b;
    public final pge c;
    public final float d;

    public ahe(boolean z, xge xgeVar, pge pgeVar, float f) {
        this.a = z;
        this.b = xgeVar;
        this.c = pgeVar;
        this.d = f;
    }

    public final pge a(boolean z) {
        pge pgeVar = che.a0;
        pge pgeVar2 = this.c;
        return pgeVar2 != pgeVar ? pgeVar2 : this.d == 0.0f ? z ? che.b0 : che.c0 : che.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ahe.class != obj.getClass()) {
            return false;
        }
        ahe aheVar = (ahe) obj;
        return this.c.equals(aheVar.c) && this.b.equals(aheVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
