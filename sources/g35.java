// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class g35 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zec b;

    public /* synthetic */ g35(zec zecVar, byte b) {
        this.a = b;
        this.b = zecVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                zecVar.a((z35) obj, (String) obj2);
                break;
            default:
                zecVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
