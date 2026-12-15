// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                return ((bq6) obj).O;
            default:
                return ((bq6) obj).N;
        }
    }

    @Override // to4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                bq6 bq6Var = (bq6) obj;
                bq6Var.O = f;
                bq6Var.invalidate();
                break;
            default:
                bq6 bq6Var2 = (bq6) obj;
                bq6Var2.N = f;
                bq6Var2.invalidate();
                break;
        }
    }
}
