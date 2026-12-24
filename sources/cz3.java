// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cz3 extends zbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zbf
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

    @Override // zbf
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
