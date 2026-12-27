// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ey5 extends cw6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ ey5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // cw6
    public final void a(iwf iwfVar) {
        switch (this.g) {
            case 0:
                iwfVar.i(this);
                break;
            default:
                iwfVar.s(this);
                break;
        }
    }

    @Override // cw6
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
