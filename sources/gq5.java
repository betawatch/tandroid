// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gq5 extends jn6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ gq5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // jn6
    public final void a(qyd qydVar) {
        switch (this.g) {
            case 0:
                qydVar.i(this);
                break;
            default:
                qydVar.s(this);
                break;
        }
    }

    @Override // jn6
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
