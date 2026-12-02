// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jx3 extends a3f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a3f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = false;
                break;
            case 1:
                ((hq7) obj).v1();
                break;
            case 2:
                ((j49) obj).w = false;
                break;
            default:
                ((i6a) obj).y1 = false;
                break;
        }
    }

    @Override // a3f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = true;
                break;
            case 3:
                ((i6a) obj).y1 = true;
                break;
        }
    }
}
