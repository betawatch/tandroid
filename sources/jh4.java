// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ jh4(lh4 lh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = lh4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                lh4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
