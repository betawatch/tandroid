// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ fg4(hg4 hg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = hg4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        hg4 hg4Var = this.b;
        switch (b) {
            case 0:
                hg4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                hg4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
