// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mmd {
    public static final mmd e = new mmd(false, new jmd(TLObject.FLAG_31, -2147483647), pmd.a0, 0.0f);
    public final boolean a;
    public final jmd b;
    public final bmd c;
    public final float d;

    public mmd(boolean z, jmd jmdVar, bmd bmdVar, float f) {
        this.a = z;
        this.b = jmdVar;
        this.c = bmdVar;
        this.d = f;
    }

    public final bmd a(boolean z) {
        bmd bmdVar = pmd.a0;
        bmd bmdVar2 = this.c;
        return bmdVar2 != bmdVar ? bmdVar2 : this.d == 0.0f ? z ? pmd.b0 : pmd.c0 : pmd.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mmd.class != obj.getClass()) {
            return false;
        }
        mmd mmdVar = (mmd) obj;
        return this.c.equals(mmdVar.c) && this.b.equals(mmdVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
