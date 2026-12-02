// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class f21 extends tm4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ f21(byte b) {
        this.a = b;
    }

    @Override // tm4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((l21) obj).inOutOffset;
            case 1:
                return ((nm6) obj).O;
            default:
                return ((nm6) obj).N;
        }
    }

    @Override // tm4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((l21) obj).setInOutOffset(f);
                break;
            case 1:
                nm6 nm6Var = (nm6) obj;
                nm6Var.O = f;
                nm6Var.invalidate();
                break;
            default:
                nm6 nm6Var2 = (nm6) obj;
                nm6Var2.N = f;
                nm6Var2.invalidate();
                break;
        }
    }
}
