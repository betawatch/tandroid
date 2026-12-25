// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ int c;

    public /* synthetic */ jxa(wza wzaVar, int i, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.h.scrollBy(0, i);
                break;
            case 1:
                wzaVar.h.scrollBy(0, i);
                break;
            default:
                wzaVar.h.scrollBy(0, i);
                break;
        }
    }
}
