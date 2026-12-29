// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr3 b;

    public /* synthetic */ ir3(rr3 rr3Var, byte b) {
        this.a = b;
        this.b = rr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rr3 rr3Var = this.b;
        switch (b) {
            case 0:
                rr3Var.h = true;
                rr3Var.d(null);
                break;
            case 1:
                rr3Var.d(null);
                break;
            case 2:
                rr3Var.d(null);
                break;
            default:
                rr3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
