// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ep5 extends fm6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ ep5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // fm6
    public final void a(bwd bwdVar) {
        switch (this.g) {
            case 0:
                bwdVar.i(this);
                break;
            default:
                bwdVar.s(this);
                break;
        }
    }

    @Override // fm6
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
