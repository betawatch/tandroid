// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dy3 extends y3f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y3f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = false;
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

    @Override // y3f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = true;
                break;
            case 3:
                ((y6a) obj).y1 = true;
                break;
        }
    }
}
