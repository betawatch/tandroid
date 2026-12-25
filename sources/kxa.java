// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1b b;
    public final /* synthetic */ int c;

    public /* synthetic */ kxa(a1b a1bVar, int i, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                a1bVar.a1(i, a1bVar.c1, a1bVar.k1);
                break;
            case 1:
                a1bVar.t1(i, false);
                break;
            case 2:
                a1bVar.u1(i);
                break;
            case 3:
                a1bVar.b1(i, a1bVar.c1, a1bVar.k1);
                break;
            default:
                a1bVar.u1(i);
                break;
        }
    }
}
