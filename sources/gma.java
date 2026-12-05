// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqa b;
    public final /* synthetic */ int c;

    public /* synthetic */ gma(bqa bqaVar, int i, byte b) {
        this.a = b;
        this.b = bqaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                bqaVar.Y0(i, bqaVar.m1, bqaVar.y1);
                break;
            case 1:
                bqaVar.r1(i, false);
                break;
            case 2:
                bqaVar.s1(i);
                break;
            case 3:
                bqaVar.Z0(i, bqaVar.m1, bqaVar.y1);
                break;
            default:
                bqaVar.s1(i);
                break;
        }
    }
}
