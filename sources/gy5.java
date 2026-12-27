// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gy5 extends ew6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ gy5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // ew6
    public final void a(wxf wxfVar) {
        switch (this.g) {
            case 0:
                wxfVar.i(this);
                break;
            default:
                wxfVar.s(this);
                break;
        }
    }

    @Override // ew6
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
