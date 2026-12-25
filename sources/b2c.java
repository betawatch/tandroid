// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b2c {
    public static final b2c e = new b2c(false, new y1c(TLObject.FLAG_31, -2147483647), e2c.a0, 0.0f);
    public final boolean a;
    public final y1c b;
    public final q1c c;
    public final float d;

    public b2c(boolean z, y1c y1cVar, q1c q1cVar, float f) {
        this.a = z;
        this.b = y1cVar;
        this.c = q1cVar;
        this.d = f;
    }

    public final q1c a(boolean z) {
        q1c q1cVar = e2c.a0;
        q1c q1cVar2 = this.c;
        return q1cVar2 != q1cVar ? q1cVar2 : this.d == 0.0f ? z ? e2c.b0 : e2c.c0 : e2c.d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b2c.class != obj.getClass()) {
            return false;
        }
        b2c b2cVar = (b2c) obj;
        return this.c.equals(b2cVar.c) && this.b.equals(b2cVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
