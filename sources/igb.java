// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class igb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ igb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                break;
            default:
                ohbVar.T();
                break;
        }
    }
}
