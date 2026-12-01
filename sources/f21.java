// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class f21 extends um4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ f21(byte b) {
        this.a = b;
    }

    @Override // um4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((l21) obj).inOutOffset;
            case 1:
                return ((om6) obj).O;
            default:
                return ((om6) obj).N;
        }
    }

    @Override // um4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((l21) obj).setInOutOffset(f);
                break;
            case 1:
                om6 om6Var = (om6) obj;
                om6Var.O = f;
                om6Var.invalidate();
                break;
            default:
                om6 om6Var2 = (om6) obj;
                om6Var2.N = f;
                om6Var2.invalidate();
                break;
        }
    }
}
