// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ bl4(dl4 dl4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = dl4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        dl4 dl4Var = this.b;
        switch (b) {
            case 0:
                dl4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                dl4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
