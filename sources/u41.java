// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u41 extends rt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ u41(byte b) {
        this.a = b;
    }

    @Override // rt4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a51) obj).inOutOffset;
            case 1:
                return ((uw6) obj).R;
            default:
                return ((uw6) obj).Q;
        }
    }

    @Override // rt4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((a51) obj).setInOutOffset(f);
                break;
            case 1:
                uw6 uw6Var = (uw6) obj;
                uw6Var.R = f;
                uw6Var.invalidate();
                break;
            default:
                uw6 uw6Var2 = (uw6) obj;
                uw6Var2.Q = f;
                uw6Var2.invalidate();
                break;
        }
    }
}
