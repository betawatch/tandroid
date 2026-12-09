// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ny3 extends t6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ny3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t6f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ry3) obj).k3 = false;
                break;
            case 1:
                ((zs7) obj).e2();
                break;
            case 2:
                ((y79) obj).w = false;
                break;
            default:
                ((m9a) obj).y1 = false;
                break;
        }
    }

    @Override // t6f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ry3) obj).k3 = true;
                break;
            case 3:
                ((m9a) obj).y1 = true;
                break;
        }
    }
}
