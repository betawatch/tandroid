// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dn5 extends dk6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ dn5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // dk6
    public final void a(wsd wsdVar) {
        switch (this.g) {
            case 0:
                wsdVar.i(this);
                break;
            default:
                wsdVar.s(this);
                break;
        }
    }

    @Override // dk6
    public final String f() {
        byte b = this.g;
        String str = this.i;
        String str2 = this.h;
        switch (b) {
            case 0:
                return "destination=" + str2 + ", title=" + str;
            default:
                return "destination=" + str2 + ", title=" + str;
        }
    }
}
