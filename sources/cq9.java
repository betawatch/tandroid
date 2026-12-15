// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr9 b;
    public final /* synthetic */ kg9 c;

    public /* synthetic */ cq9(gr9 gr9Var, kg9 kg9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = kg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg9 kg9Var = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.setItemAnimator(kg9Var);
                break;
            case 1:
                gr9Var.setItemAnimator(kg9Var);
                break;
            default:
                gr9Var.setItemAnimator(kg9Var);
                break;
        }
    }
}
