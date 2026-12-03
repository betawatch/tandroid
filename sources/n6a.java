// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6a b;

    public /* synthetic */ n6a(o6a o6aVar, byte b) {
        this.a = b;
        this.b = o6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o6a o6aVar = this.b;
        switch (b) {
            case 0:
                o6aVar.dismiss();
                break;
            default:
                o6aVar.b();
                break;
        }
    }
}
