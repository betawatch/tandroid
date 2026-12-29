// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class je5 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og5 b;

    public /* synthetic */ je5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        og5 og5Var = this.b;
        y1d y1dVar = (y1d) obj;
        switch (b) {
            case 0:
                if (y1dVar != null) {
                    mk7.w1(og5Var.m1.a).d4(y1dVar, false);
                } else {
                    og5Var.getClass();
                }
                nm.h3(new ce5(og5Var, (byte) 10));
                break;
            default:
                if (y1dVar != null) {
                    mk7.w1(og5Var.m1.a).d4(y1dVar, false);
                    break;
                }
                break;
        }
    }
}
