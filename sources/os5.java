// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class os5 extends sp6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ os5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // sp6
    public final void a(l1e l1eVar) {
        switch (this.g) {
            case 0:
                l1eVar.i(this);
                break;
            default:
                l1eVar.s(this);
                break;
        }
    }

    @Override // sp6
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
