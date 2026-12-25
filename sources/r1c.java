// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r1c extends v1c {
    public int d;

    @Override // v1c
    public final int a(e2c e2cVar, x1c x1cVar, q1c q1cVar, int i, boolean z) {
        return Math.max(0, this.a - q1cVar.a(x1cVar, i));
    }

    @Override // v1c
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // v1c
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // v1c
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
