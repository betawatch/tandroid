// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ud7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ud7(su2 su2Var, int i, byte b) {
        this.a = b;
        this.b = su2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        su2 su2Var = this.b;
        switch (b) {
            case 0:
                su2Var.accept(Integer.valueOf(i));
                break;
            default:
                su2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
