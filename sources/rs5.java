// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rs5 extends wp6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ rs5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // wp6
    public final void a(eog eogVar) {
        switch (this.g) {
            case 0:
                eogVar.i(this);
                break;
            default:
                eogVar.s(this);
                break;
        }
    }

    @Override // wp6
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
