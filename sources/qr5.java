// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qr5 extends uo6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ qr5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // uo6
    public final void a(hzd hzdVar) {
        switch (this.g) {
            case 0:
                hzdVar.i(this);
                break;
            default:
                hzdVar.s(this);
                break;
        }
    }

    @Override // uo6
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
