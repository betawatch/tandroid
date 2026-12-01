// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ jf4(lf4 lf4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = lf4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                lf4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
