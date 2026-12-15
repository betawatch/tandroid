// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ns5 extends rp6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ ns5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // rp6
    public final void a(j1e j1eVar) {
        switch (this.g) {
            case 0:
                j1eVar.i(this);
                break;
            default:
                j1eVar.s(this);
                break;
        }
    }

    @Override // rp6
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
