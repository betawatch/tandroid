// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ he4(je4 je4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                je4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
