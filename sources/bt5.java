// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bt5 extends jq6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ bt5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // jq6
    public final void a(t4e t4eVar) {
        switch (this.g) {
            case 0:
                t4eVar.i(this);
                break;
            default:
                t4eVar.s(this);
                break;
        }
    }

    @Override // jq6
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
