// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eee {
    public static final eee e = new eee(false, new bee(TLObject.FLAG_31, -2147483647), gee.a0, 0.0f);
    public final boolean a;
    public final bee b;
    public final tde c;
    public final float d;

    public eee(boolean z, bee beeVar, tde tdeVar, float f) {
        this.a = z;
        this.b = beeVar;
        this.c = tdeVar;
        this.d = f;
    }

    public final tde a(boolean z) {
        tde tdeVar = gee.a0;
        tde tdeVar2 = this.c;
        return tdeVar2 != tdeVar ? tdeVar2 : this.d == 0.0f ? z ? gee.b0 : gee.c0 : gee.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eee.class != obj.getClass()) {
            return false;
        }
        eee eeeVar = (eee) obj;
        return this.c.equals(eeeVar.c) && this.b.equals(eeeVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
