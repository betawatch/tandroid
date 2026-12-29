// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm1 b;

    public /* synthetic */ lm1(pm1 pm1Var, byte b) {
        this.a = b;
        this.b = pm1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pm1 pm1Var = this.b;
        switch (b) {
            case 0:
                mm1 mm1Var = pm1Var.o0;
                if (mm1Var != null) {
                    mm1Var.A0(pm1Var);
                    break;
                }
                break;
            default:
                pm1Var.requestLayout();
                break;
        }
    }
}
