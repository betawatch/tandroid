// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ de(byte b, gfc gfcVar, boolean[] zArr) {
        this.a = b;
        this.b = gfcVar;
        this.c = zArr;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                gfcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                break;
        }
    }
}
