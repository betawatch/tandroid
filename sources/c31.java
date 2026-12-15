// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c31 extends qo4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c31(byte b) {
        this.a = b;
    }

    @Override // qo4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((yp6) obj).O;
            default:
                return ((yp6) obj).N;
        }
    }

    @Override // qo4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((i31) obj).setInOutOffset(f);
                break;
            case 1:
                yp6 yp6Var = (yp6) obj;
                yp6Var.O = f;
                yp6Var.invalidate();
                break;
            default:
                yp6 yp6Var2 = (yp6) obj;
                yp6Var2.N = f;
                yp6Var2.invalidate();
                break;
        }
    }
}
