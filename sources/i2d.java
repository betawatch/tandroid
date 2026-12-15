// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i2d implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o2d b;

    public /* synthetic */ i2d(o2d o2dVar, byte b) {
        this.a = b;
        this.b = o2dVar;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        o2d o2dVar = this.b;
        switch (b) {
            case 0:
                o2dVar.c.setScaleX(f);
                o2dVar.c.setScaleY(f);
                break;
            default:
                o2dVar.Q = f2;
                break;
        }
    }
}
