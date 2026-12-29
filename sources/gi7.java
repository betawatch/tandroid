// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class gi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gi7(pv2 pv2Var, int i, byte b) {
        this.a = b;
        this.b = pv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pv2 pv2Var = this.b;
        switch (b) {
            case 0:
                pv2Var.accept(Integer.valueOf(i));
                break;
            default:
                pv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
