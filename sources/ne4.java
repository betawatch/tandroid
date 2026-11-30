// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ne4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ ne4(pe4 pe4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                pe4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
