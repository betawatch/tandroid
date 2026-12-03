// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ a15(c15 c15Var, boolean z, byte b) {
        this.a = b;
        this.b = c15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        c15 c15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    c15Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    c15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
