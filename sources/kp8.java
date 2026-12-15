// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kp8 extends us4 {
    public final g2c f;

    public kp8(h2c h2cVar) {
        super(h2cVar);
        this.f = new g2c();
    }

    @Override // us4, h2c
    public final e2c f(int i, e2c e2cVar, boolean z) {
        h2c h2cVar = this.e;
        e2c f = h2cVar.f(i, e2cVar, z);
        if (!h2cVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = e2cVar.a;
        Object obj2 = e2cVar.b;
        int i2 = e2cVar.c;
        long j = e2cVar.d;
        long j2 = e2cVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
