// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c31 extends do4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c31(byte b) {
        this.a = b;
    }

    @Override // do4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((fp6) obj).O;
            default:
                return ((fp6) obj).N;
        }
    }

    @Override // do4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                fp6 fp6Var = (fp6) obj;
                fp6Var.O = f;
                fp6Var.invalidate();
                break;
            default:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.N = f;
                fp6Var2.invalidate();
                break;
        }
    }
}
