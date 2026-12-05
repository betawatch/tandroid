// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class og4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ og4(qg4 qg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = qg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                qg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
