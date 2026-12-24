// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cz3 extends ybf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ybf
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = false;
                break;
            case 1:
                ((su7) obj).f2();
                break;
            case 2:
                ((qa9) obj).w = false;
                break;
            default:
                ((jca) obj).y1 = false;
                break;
        }
    }

    @Override // ybf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = true;
                break;
            case 3:
                ((jca) obj).y1 = true;
                break;
        }
    }
}
