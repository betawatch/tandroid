// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mp5 extends an6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ mp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // an6
    public final void a(mzg mzgVar) {
        switch (this.g) {
            case 0:
                mzgVar.i(this);
                break;
            default:
                mzgVar.s(this);
                break;
        }
    }

    @Override // an6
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
