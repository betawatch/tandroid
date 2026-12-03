// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sob {
    public static final sob e = new sob(false, new pob(TLObject.FLAG_31, -2147483647), vob.U, 0.0f);
    public final boolean a;
    public final pob b;
    public final hob c;
    public final float d;

    public sob(boolean z, pob pobVar, hob hobVar, float f) {
        this.a = z;
        this.b = pobVar;
        this.c = hobVar;
        this.d = f;
    }

    public final hob a(boolean z) {
        hob hobVar = vob.U;
        hob hobVar2 = this.c;
        return hobVar2 != hobVar ? hobVar2 : this.d == 0.0f ? z ? vob.V : vob.W : vob.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sob.class != obj.getClass()) {
            return false;
        }
        sob sobVar = (sob) obj;
        return this.c.equals(sobVar.c) && this.b.equals(sobVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
