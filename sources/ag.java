// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ag(byte b, cxc cxcVar, boolean[] zArr) {
        this.a = b;
        this.b = cxcVar;
        this.c = zArr;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                cxcVar.a(Boolean.TRUE);
                zArr[0] = true;
                efVar.dismiss();
                break;
        }
    }
}
