// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ix5 extends bv6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ ix5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // bv6
    public final void a(ube ubeVar) {
        switch (this.g) {
            case 0:
                ubeVar.i(this);
                break;
            default:
                ubeVar.s(this);
                break;
        }
    }

    @Override // bv6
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
