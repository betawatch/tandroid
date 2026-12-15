// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cz3 extends w8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w8f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = false;
                break;
            case 1:
                ((pt7) obj).f2();
                break;
            case 2:
                ((w89) obj).w = false;
                break;
            default:
                ((paa) obj).y1 = false;
                break;
        }
    }

    @Override // w8f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = true;
                break;
            case 3:
                ((paa) obj).y1 = true;
                break;
        }
    }
}
