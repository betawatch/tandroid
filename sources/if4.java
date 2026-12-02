// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ if4(kf4 kf4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = kf4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                kf4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
