// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h3c {
    public static final h3c e = new h3c(false, new e3c(TLObject.FLAG_31, -2147483647), k3c.a0, 0.0f);
    public final boolean a;
    public final e3c b;
    public final w2c c;
    public final float d;

    public h3c(boolean z, e3c e3cVar, w2c w2cVar, float f) {
        this.a = z;
        this.b = e3cVar;
        this.c = w2cVar;
        this.d = f;
    }

    public final w2c a(boolean z) {
        w2c w2cVar = k3c.a0;
        w2c w2cVar2 = this.c;
        return w2cVar2 != w2cVar ? w2cVar2 : this.d == 0.0f ? z ? k3c.b0 : k3c.c0 : k3c.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h3c.class != obj.getClass()) {
            return false;
        }
        h3c h3cVar = (h3c) obj;
        return this.c.equals(h3cVar.c) && this.b.equals(h3cVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
