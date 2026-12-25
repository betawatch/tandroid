// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class dm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ dm4(fm4 fm4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = fm4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        fm4 fm4Var = this.b;
        switch (b) {
            case 0:
                fm4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                fm4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
