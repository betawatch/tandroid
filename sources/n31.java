// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n31 extends np4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n31(byte b) {
        this.a = b;
    }

    @Override // np4
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((t31) obj).inOutOffset;
            case 1:
                return ((ar6) obj).R;
            default:
                return ((ar6) obj).Q;
        }
    }

    @Override // np4
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((t31) obj).setInOutOffset(f);
                break;
            case 1:
                ar6 ar6Var = (ar6) obj;
                ar6Var.R = f;
                ar6Var.invalidate();
                break;
            default:
                ar6 ar6Var2 = (ar6) obj;
                ar6Var2.Q = f;
                ar6Var2.invalidate();
                break;
        }
    }
}
