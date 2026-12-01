// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eoa b;
    public final /* synthetic */ int c;

    public /* synthetic */ hka(eoa eoaVar, int i, byte b) {
        this.a = b;
        this.b = eoaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                eoaVar.U0(i, eoaVar.m1, eoaVar.y1);
                break;
            case 1:
                eoaVar.n1(i, false);
                break;
            case 2:
                eoaVar.o1(i);
                break;
            case 3:
                eoaVar.V0(i, eoaVar.m1, eoaVar.y1);
                break;
            default:
                eoaVar.o1(i);
                break;
        }
    }
}
