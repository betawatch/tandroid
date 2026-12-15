// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n2d implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t2d b;

    public /* synthetic */ n2d(t2d t2dVar, byte b) {
        this.a = b;
        this.b = t2dVar;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        t2d t2dVar = this.b;
        switch (b) {
            case 0:
                t2dVar.c.setScaleX(f);
                t2dVar.c.setScaleY(f);
                break;
            default:
                t2dVar.Q = f2;
                break;
        }
    }
}
