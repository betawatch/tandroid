// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class py5 extends lw6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ py5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // lw6
    public final void a(lee leeVar) {
        switch (this.g) {
            case 0:
                leeVar.i(this);
                break;
            default:
                leeVar.s(this);
                break;
        }
    }

    @Override // lw6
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
