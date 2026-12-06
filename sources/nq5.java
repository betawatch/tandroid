// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nq5 extends pn6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ nq5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // pn6
    public final void a(vyd vydVar) {
        switch (this.g) {
            case 0:
                vydVar.i(this);
                break;
            default:
                vydVar.s(this);
                break;
        }
    }

    @Override // pn6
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
