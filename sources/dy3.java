// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dy3 extends x3f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x3f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = false;
                break;
            case 1:
                ((wq7) obj).x1();
                break;
            case 2:
                ((z49) obj).w = false;
                break;
            default:
                ((x6a) obj).y1 = false;
                break;
        }
    }

    @Override // x3f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = true;
                break;
            case 3:
                ((x6a) obj).y1 = true;
                break;
        }
    }
}
