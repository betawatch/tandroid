// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tob {
    public static final tob e = new tob(false, new qob(TLObject.FLAG_31, -2147483647), wob.U, 0.0f);
    public final boolean a;
    public final qob b;
    public final iob c;
    public final float d;

    public tob(boolean z, qob qobVar, iob iobVar, float f) {
        this.a = z;
        this.b = qobVar;
        this.c = iobVar;
        this.d = f;
    }

    public final iob a(boolean z) {
        iob iobVar = wob.U;
        iob iobVar2 = this.c;
        return iobVar2 != iobVar ? iobVar2 : this.d == 0.0f ? z ? wob.V : wob.W : wob.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tob.class != obj.getClass()) {
            return false;
        }
        tob tobVar = (tob) obj;
        return this.c.equals(tobVar.c) && this.b.equals(tobVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
