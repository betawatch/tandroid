// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class s21 extends on4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ s21(byte b) {
        this.a = b;
    }

    @Override // on4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((y21) obj).inOutOffset;
            case 1:
                return ((in6) obj).O;
            default:
                return ((in6) obj).N;
        }
    }

    @Override // on4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((y21) obj).setInOutOffset(f);
                break;
            case 1:
                in6 in6Var = (in6) obj;
                in6Var.O = f;
                in6Var.invalidate();
                break;
            default:
                in6 in6Var2 = (in6) obj;
                in6Var2.N = f;
                in6Var2.invalidate();
                break;
        }
    }
}
