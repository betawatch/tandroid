// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dqe {
    public static final dqe e = new dqe(false, new aqe(TLObject.FLAG_31, -2147483647), fqe.a0, 0.0f);
    public final boolean a;
    public final aqe b;
    public final spe c;
    public final float d;

    public dqe(boolean z, aqe aqeVar, spe speVar, float f) {
        this.a = z;
        this.b = aqeVar;
        this.c = speVar;
        this.d = f;
    }

    public final spe a(boolean z) {
        spe speVar = fqe.a0;
        spe speVar2 = this.c;
        return speVar2 != speVar ? speVar2 : this.d == 0.0f ? z ? fqe.b0 : fqe.c0 : fqe.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dqe.class != obj.getClass()) {
            return false;
        }
        dqe dqeVar = (dqe) obj;
        return this.c.equals(dqeVar.c) && this.b.equals(dqeVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
