// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s21 extends xn4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ s21(byte b) {
        this.a = b;
    }

    @Override // xn4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((y21) obj).inOutOffset;
            case 1:
                return ((sn6) obj).O;
            default:
                return ((sn6) obj).N;
        }
    }

    @Override // xn4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((y21) obj).setInOutOffset(f);
                break;
            case 1:
                sn6 sn6Var = (sn6) obj;
                sn6Var.O = f;
                sn6Var.invalidate();
                break;
            default:
                sn6 sn6Var2 = (sn6) obj;
                sn6Var2.N = f;
                sn6Var2.invalidate();
                break;
        }
    }
}
