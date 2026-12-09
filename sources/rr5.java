// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rr5 extends vo6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ rr5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // vo6
    public final void a(ozd ozdVar) {
        switch (this.g) {
            case 0:
                ozdVar.i(this);
                break;
            default:
                ozdVar.s(this);
                break;
        }
    }

    @Override // vo6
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
