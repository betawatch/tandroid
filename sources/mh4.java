// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ mh4(oh4 oh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = oh4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                oh4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
