// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r21 extends mn4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ r21(byte b) {
        this.a = b;
    }

    @Override // mn4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((x21) obj).inOutOffset;
            case 1:
                return ((gn6) obj).O;
            default:
                return ((gn6) obj).N;
        }
    }

    @Override // mn4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((x21) obj).setInOutOffset(f);
                break;
            case 1:
                gn6 gn6Var = (gn6) obj;
                gn6Var.O = f;
                gn6Var.invalidate();
                break;
            default:
                gn6 gn6Var2 = (gn6) obj;
                gn6Var2.N = f;
                gn6Var2.invalidate();
                break;
        }
    }
}
