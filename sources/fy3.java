// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fy3 extends u5f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u5f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = false;
                break;
            case 1:
                ((lr7) obj).Z1();
                break;
            case 2:
                ((j69) obj).w = false;
                break;
            default:
                ((g8a) obj).y1 = false;
                break;
        }
    }

    @Override // u5f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = true;
                break;
            case 3:
                ((g8a) obj).y1 = true;
                break;
        }
    }
}
