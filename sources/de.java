// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ de(byte b, shc shcVar, boolean[] zArr) {
        this.a = b;
        this.b = shcVar;
        this.c = zArr;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                shcVar.a(Boolean.TRUE);
                zArr[0] = true;
                hdVar.dismiss();
                break;
        }
    }
}
