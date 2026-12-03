// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class qe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qe7(mv2 mv2Var, int i, byte b) {
        this.a = b;
        this.b = mv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mv2 mv2Var = this.b;
        switch (b) {
            case 0:
                mv2Var.accept(Integer.valueOf(i));
                break;
            default:
                mv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
