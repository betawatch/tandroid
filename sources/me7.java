// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class me7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ me7(lv2 lv2Var, int i, byte b) {
        this.a = b;
        this.b = lv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                lv2Var.accept(Integer.valueOf(i));
                break;
            default:
                lv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
