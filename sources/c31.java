// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c31 extends to4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c31(byte b) {
        this.a = b;
    }

    @Override // to4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((dq6) obj).O;
            default:
                return ((dq6) obj).N;
        }
    }

    @Override // to4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                dq6 dq6Var = (dq6) obj;
                dq6Var.O = f;
                dq6Var.invalidate();
                break;
            default:
                dq6 dq6Var2 = (dq6) obj;
                dq6Var2.N = f;
                dq6Var2.invalidate();
                break;
        }
    }
}
