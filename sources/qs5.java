// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qs5 extends up6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ qs5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // up6
    public final void a(n1e n1eVar) {
        switch (this.g) {
            case 0:
                n1eVar.i(this);
                break;
            default:
                n1eVar.s(this);
                break;
        }
    }

    @Override // up6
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
