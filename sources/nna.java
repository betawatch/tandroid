// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ int c;

    public /* synthetic */ nna(eqa eqaVar, int i, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.h.scrollBy(0, i);
                break;
            case 1:
                eqaVar.h.scrollBy(0, i);
                break;
            default:
                eqaVar.h.scrollBy(0, i);
                break;
        }
    }
}
