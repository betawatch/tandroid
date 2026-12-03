// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
