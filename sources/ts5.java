// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ts5 extends rq6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ ts5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // rq6
    public final void a(xrg xrgVar) {
        switch (this.g) {
            case 0:
                xrgVar.i(this);
                break;
            default:
                xrgVar.s(this);
                break;
        }
    }

    @Override // rq6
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
