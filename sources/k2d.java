// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k2d implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2d b;

    public /* synthetic */ k2d(q2d q2dVar, byte b) {
        this.a = b;
        this.b = q2dVar;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        q2d q2dVar = this.b;
        switch (b) {
            case 0:
                q2dVar.c.setScaleX(f);
                q2dVar.c.setScaleY(f);
                break;
            default:
                q2dVar.Q = f2;
                break;
        }
    }
}
