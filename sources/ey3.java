// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ey3 extends x3f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ey3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x3f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = false;
                break;
            case 1:
                ((xq7) obj).x1();
                break;
            case 2:
                ((a59) obj).w = false;
                break;
            default:
                ((y6a) obj).y1 = false;
                break;
        }
    }

    @Override // x3f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = true;
                break;
            case 3:
                ((y6a) obj).y1 = true;
                break;
        }
    }
}
