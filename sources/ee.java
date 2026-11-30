// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee implements fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ee(byte b, ngc ngcVar, boolean[] zArr) {
        this.a = b;
        this.b = ngcVar;
        this.c = zArr;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(Boolean.valueOf(zArr[0]));
                break;
            default:
                ngcVar.a(Boolean.TRUE);
                zArr[0] = true;
                idVar.dismiss();
                break;
        }
    }
}
