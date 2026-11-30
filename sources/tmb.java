// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tmb {
    public static final tmb e = new tmb(false, new qmb(TLObject.FLAG_31, -2147483647), wmb.U, 0.0f);
    public final boolean a;
    public final qmb b;
    public final imb c;
    public final float d;

    public tmb(boolean z, qmb qmbVar, imb imbVar, float f) {
        this.a = z;
        this.b = qmbVar;
        this.c = imbVar;
        this.d = f;
    }

    public final imb a(boolean z) {
        imb imbVar = wmb.U;
        imb imbVar2 = this.c;
        return imbVar2 != imbVar ? imbVar2 : this.d == 0.0f ? z ? wmb.V : wmb.W : wmb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tmb.class != obj.getClass()) {
            return false;
        }
        tmb tmbVar = (tmb) obj;
        return this.c.equals(tmbVar.c) && this.b.equals(tmbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
