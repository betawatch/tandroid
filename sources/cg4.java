// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ cg4(eg4 eg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = eg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                eg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
