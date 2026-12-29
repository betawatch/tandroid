// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd4 b;

    public /* synthetic */ ld4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yd4 yd4Var = this.b;
        switch (b) {
            case 0:
                yd4Var.C();
                break;
            default:
                yd4Var.requestLayout();
                break;
        }
    }
}
